package com.laundryroom.block.entity;

import com.laundryroom.block.RadioBlock;
import com.laundryroom.registry.ModBlockEntities;
import com.laundryroom.registry.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundStopSoundPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class RadioBlockEntity extends BlockEntity {
	private final List<ModSounds.RadioTrack> songBag = new ArrayList<>();
	private final List<ModSounds.RadioTrack> commercialBag = new ArrayList<>();
	private final List<ModSounds.RadioTrack> stationIdBag = new ArrayList<>();
	private final Random rng = new Random();

	private String lastSongBase = "";
	private String lastCommercialBase = "";
	private String lastStationIdBase = "";

	private int songsLeftBeforeBreak = 0;
	private boolean pendingCommercialAfterId = false;

	private Identifier currentSoundId = null;
	private int ticksRemaining = 0;

	public RadioBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlockEntities.RADIO, pos, state);
	}

	private boolean isSmartSpeaker() {
		return getBlockState().getBlock() instanceof RadioBlock r && r.isSmartSpeaker();
	}

	private List<ModSounds.RadioTrack> getSongs() {
		return isSmartSpeaker() ? ModSounds.SMART_SONGS : ModSounds.RADIO_SONGS;
	}

	private List<ModSounds.RadioTrack> getCommercials() {
		return isSmartSpeaker() ? ModSounds.SMART_COMMERCIALS : ModSounds.RADIO_COMMERCIALS;
	}

	private List<ModSounds.RadioTrack> getStationIds() {
		return isSmartSpeaker() ? ModSounds.SMART_STATION_IDS : List.of(ModSounds.STATION_ID_TRACK);
	}

	private ModSounds.RadioTrack drawFromBag(
		List<ModSounds.RadioTrack> bag,
		List<ModSounds.RadioTrack> source,
		String lastBase
	) {
		if (bag.isEmpty()) {
			bag.addAll(source);
			Collections.shuffle(bag, rng);
		}
		int pickIdx = 0;
		if (bag.size() > 1 && bag.get(0).baseName().equals(lastBase)) {
			for (int i = 1; i < bag.size(); i++) {
				if (!bag.get(i).baseName().equals(lastBase)) {
					pickIdx = i;
					break;
				}
			}
		}
		return bag.remove(pickIdx);
	}

	private ModSounds.RadioTrack nextSong() {
		ModSounds.RadioTrack track = drawFromBag(songBag, getSongs(), lastSongBase);
		lastSongBase = track.baseName();
		return track;
	}

	private ModSounds.RadioTrack nextCommercial() {
		ModSounds.RadioTrack track = drawFromBag(commercialBag, getCommercials(), lastCommercialBase);
		lastCommercialBase = track.baseName();
		return track;
	}

	private ModSounds.RadioTrack nextStationId() {
		ModSounds.RadioTrack track = drawFromBag(stationIdBag, getStationIds(), lastStationIdBase);
		lastStationIdBase = track.baseName();
		return track;
	}

	public void togglePower(Player player) {
		if (level == null || level.isClientSide()) {
			return;
		}
		BlockState state = getBlockState();
		boolean nowPowered = !state.getValue(RadioBlock.POWERED);
		level.setBlock(worldPosition, state.setValue(RadioBlock.POWERED, nowPowered), Block.UPDATE_ALL);
		level.playSound(
			null,
			worldPosition,
			SoundEvents.UI_BUTTON_CLICK.value(),
			SoundSource.BLOCKS,
			0.7F,
			nowPowered ? 1.2F : 0.8F
		);

		if (nowPowered) {
			songBag.clear();
			commercialBag.clear();
			stationIdBag.clear();
			songsLeftBeforeBreak = 1 + rng.nextInt(2); // 1-2 songs after initial Station ID
			pendingCommercialAfterId = false;
			playTrack(nextStationId(), player);
		} else {
			stopCurrentSound();
			currentSoundId = null;
			ticksRemaining = 0;
			player.sendOverlayMessage(Component.translatable("message.laundryroom.radio_off"));
		}
		setChanged();
	}

	public void skipTrack(Player player) {
		if (level == null || level.isClientSide()) {
			return;
		}
		stopCurrentSound();
		playNextInSchedule(player);
		setChanged();
	}

	private void playNextInSchedule(Player notifier) {
		if (level == null || level.isClientSide()) {
			return;
		}

		if (pendingCommercialAfterId) {
			pendingCommercialAfterId = false;
			songsLeftBeforeBreak = 1 + rng.nextInt(2);
			playTrack(nextCommercial(), notifier);
			return;
		}

		if (songsLeftBeforeBreak > 0) {
			songsLeftBeforeBreak--;
			playTrack(nextSong(), notifier);
			return;
		}

		// Break after 1-2 songs: Station ID, Commercial, or Station ID -> Commercial
		int roll = rng.nextInt(10);
		if (roll < 3) {
			// Station ID followed by 1 Commercial
			pendingCommercialAfterId = true;
			playTrack(nextStationId(), notifier);
		} else if (roll < 6) {
			// Station ID only
			songsLeftBeforeBreak = 1 + rng.nextInt(2);
			playTrack(nextStationId(), notifier);
		} else {
			// Commercial only
			songsLeftBeforeBreak = 1 + rng.nextInt(2);
			playTrack(nextCommercial(), notifier);
		}
	}

	private void playTrack(ModSounds.RadioTrack track, Player notifier) {
		currentSoundId = track.sound().location();
		ticksRemaining = track.durationTicks();
		level.playSound(null, worldPosition, track.sound(), SoundSource.RECORDS, 1.0F, 1.0F);
		if (notifier != null) {
			notifier.sendOverlayMessage(
				Component.translatable("message.laundryroom.radio_playing", Component.translatable(track.translationKey()))
			);
		}
	}

	public void stopCurrentSound() {
		if (level instanceof ServerLevel serverLevel && currentSoundId != null) {
			ClientboundStopSoundPacket packet = new ClientboundStopSoundPacket(currentSoundId, SoundSource.RECORDS);
			for (ServerPlayer player : serverLevel.players()) {
				if (player.distanceToSqr(worldPosition.getX() + 0.5, worldPosition.getY() + 0.5, worldPosition.getZ() + 0.5) < 64.0 * 64.0) {
					player.connection.send(packet);
				}
			}
		}
	}

	public static void serverTick(Level level, BlockPos pos, BlockState state, RadioBlockEntity radio) {
		if (!state.getValue(RadioBlock.POWERED)) {
			return;
		}
		if (radio.ticksRemaining > 0) {
			radio.ticksRemaining--;
		}
		if (radio.ticksRemaining <= 0) {
			radio.playNextInSchedule(null);
			radio.setChanged();
		}
	}

	@Override
	protected void loadAdditional(ValueInput input) {
		super.loadAdditional(input);
		ticksRemaining = input.getIntOr("TicksRemaining", 0);
	}

	@Override
	protected void saveAdditional(ValueOutput output) {
		super.saveAdditional(output);
		output.putInt("TicksRemaining", ticksRemaining);
	}
}
