package com.laundryroom.block.entity;

import com.laundryroom.block.WasherMachineBlock;
import com.laundryroom.menu.WasherMachineMenu;
import com.laundryroom.registry.ModBlockEntities;
import com.laundryroom.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.Nullable;

public class WasherMachineBlockEntity extends BlockEntity implements MenuProvider, Container {
	public static final int INPUT_SLOT_START = 0;
	public static final int INPUT_SLOT_COUNT = 4;
	public static final int WATER_INPUT_SLOT = 4;
	public static final int WATER_OUTPUT_SLOT = 5;
	public static final int DETERGENT_SLOT = 6;
	public static final int OUTPUT_SLOT_START = 7;
	public static final int OUTPUT_SLOT_COUNT = 4;
	public static final int SLOT_COUNT = 11;

	public static final int MAX_WATER = 4000;
	public static final int WATER_PER_BUCKET = 1000;
	public static final int WATER_PER_WASH = 250;

	public static final int MAX_DETERGENT = 1000;
	public static final int DETERGENT_PER_BOTTLE = 100;
	public static final int DURABILITY_PER_DETERGENT = 2;

	public static final int CYCLE_TICKS = 60;
	public static final int MAX_REPAIR_PER_CYCLE = 100;

	private final NonNullList<ItemStack> items = NonNullList.withSize(SLOT_COUNT, ItemStack.EMPTY);
	private int water = 0;
	private int detergent = 0;
	private int washProgress = 0;

	private final ContainerData dataAccess = new ContainerData() {
		@Override
		public int get(int index) {
			return switch (index) {
				case 0 -> water;
				case 1 -> detergent;
				case 2 -> washProgress;
				case 3 -> CYCLE_TICKS;
				default -> 0;
			};
		}

		@Override
		public void set(int index, int value) {
			switch (index) {
				case 0 -> water = value;
				case 1 -> detergent = value;
				case 2 -> washProgress = value;
			}
		}

		@Override
		public int getCount() {
			return 4;
		}
	};

	public WasherMachineBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlockEntities.WASHER_MACHINE, pos, state);
	}

	public static boolean isWashableArmor(ItemStack stack) {
		if (stack.isEmpty() || !stack.isDamageableItem()) {
			return false;
		}
		Equippable equippable = stack.get(DataComponents.EQUIPPABLE);
		return equippable != null && equippable.slot().isArmor();
	}

	public boolean tryAddBucketOfWater() {
		if (water > MAX_WATER - WATER_PER_BUCKET) {
			return false;
		}
		water = Math.min(MAX_WATER, water + WATER_PER_BUCKET);
		setChanged();
		return true;
	}

	public boolean tryAddOneDetergentBottle() {
		if (detergent > MAX_DETERGENT - DETERGENT_PER_BOTTLE) {
			return false;
		}
		detergent = Math.min(MAX_DETERGENT, detergent + DETERGENT_PER_BOTTLE);
		setChanged();
		return true;
	}

	private void tryConsumeWaterBucketFromSlot() {
		ItemStack waterIn = items.get(WATER_INPUT_SLOT);
		ItemStack bucketOut = items.get(WATER_OUTPUT_SLOT);
		boolean outHasRoom = bucketOut.isEmpty()
			|| (bucketOut.is(Items.BUCKET) && bucketOut.getCount() < bucketOut.getMaxStackSize());

		if (waterIn.is(Items.WATER_BUCKET) && outHasRoom && tryAddBucketOfWater()) {
			items.set(WATER_INPUT_SLOT, ItemStack.EMPTY);
			if (bucketOut.isEmpty()) {
				items.set(WATER_OUTPUT_SLOT, new ItemStack(Items.BUCKET, 1));
			} else {
				bucketOut.grow(1);
			}
			if (level != null && !level.isClientSide()) {
				level.playSound(null, worldPosition, SoundEvents.BUCKET_EMPTY, SoundSource.BLOCKS, 0.8F, 1.0F);
			}
		}
	}

	private void tryConsumeDetergentFromSlot() {
		ItemStack soapStack = items.get(DETERGENT_SLOT);
		boolean consumed = false;
		while (!soapStack.isEmpty() && soapStack.is(ModItems.DETERGENT) && tryAddOneDetergentBottle()) {
			soapStack.shrink(1);
			consumed = true;
		}
		if (soapStack.isEmpty()) {
			items.set(DETERGENT_SLOT, ItemStack.EMPTY);
		}
		if (consumed && level != null && !level.isClientSide()) {
			level.playSound(null, worldPosition, SoundEvents.BREWING_STAND_BREW, SoundSource.BLOCKS, 0.6F, 1.2F);
		}
	}

	private boolean hasAnyDamagedInput() {
		for (int i = 0; i < INPUT_SLOT_COUNT; i++) {
			ItemStack input = items.get(INPUT_SLOT_START + i);
			if (isWashableArmor(input) && input.getDamageValue() > 0 && items.get(OUTPUT_SLOT_START + i).isEmpty()) {
				return true;
			}
		}
		return false;
	}

	private boolean canRunCycle() {
		return water >= WATER_PER_WASH && detergent > 0 && hasAnyDamagedInput();
	}

	private void syncToClient() {
		if (level != null && !level.isClientSide()) {
			level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
		}
	}

	public static void serverTick(Level level, BlockPos pos, BlockState state, WasherMachineBlockEntity washer) {
		boolean dirty = false;
		boolean sync = false;

		// Move any already-clean input armor into its matching output slot when free
		for (int i = 0; i < INPUT_SLOT_COUNT; i++) {
			ItemStack input = washer.items.get(INPUT_SLOT_START + i);
			if (isWashableArmor(input) && input.getDamageValue() == 0 && washer.items.get(OUTPUT_SLOT_START + i).isEmpty()) {
				washer.items.set(OUTPUT_SLOT_START + i, input.copy());
				washer.items.set(INPUT_SLOT_START + i, ItemStack.EMPTY);
				dirty = true;
				sync = true;
			}
		}

		if (washer.canRunCycle()) {
			washer.washProgress++;
			if (washer.washProgress >= CYCLE_TICKS) {
				washer.washProgress = 0;
				boolean anyRepaired = false;
				boolean anyFinished = false;

				for (int i = 0; i < INPUT_SLOT_COUNT; i++) {
					ItemStack input = washer.items.get(INPUT_SLOT_START + i);
					if (!isWashableArmor(input) || input.getDamageValue() <= 0 || !washer.items.get(OUTPUT_SLOT_START + i).isEmpty()) {
						continue;
					}
					if (washer.detergent <= 0) {
						washer.tryConsumeDetergentFromSlot();
						if (washer.detergent <= 0) {
							break;
						}
					}

					int damage = input.getDamageValue();
					int maxByDetergent = washer.detergent * DURABILITY_PER_DETERGENT;
					int repaired = Math.min(damage, Math.min(MAX_REPAIR_PER_CYCLE, maxByDetergent));

					if (repaired > 0) {
						int detergentCost = (repaired + DURABILITY_PER_DETERGENT - 1) / DURABILITY_PER_DETERGENT;
						washer.detergent = Math.max(0, washer.detergent - detergentCost);
						input.setDamageValue(damage - repaired);
						anyRepaired = true;

						washer.tryConsumeDetergentFromSlot();

						if (input.getDamageValue() <= 0) {
							washer.items.set(OUTPUT_SLOT_START + i, input.copy());
							washer.items.set(INPUT_SLOT_START + i, ItemStack.EMPTY);
							anyFinished = true;
						}
					}
				}

				if (anyRepaired) {
					washer.water = Math.max(0, washer.water - WATER_PER_WASH);
					washer.tryConsumeWaterBucketFromSlot();
					sync = true;
					if (anyFinished) {
						level.playSound(null, pos, SoundEvents.PLAYER_SPLASH, SoundSource.BLOCKS, 0.8F, 1.1F);
						level.playSound(null, pos, SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.BLOCKS, 0.6F, 1.3F);
					} else {
						level.playSound(null, pos, SoundEvents.PLAYER_SPLASH, SoundSource.BLOCKS, 0.55F, 1.0F);
					}
				}
			}
			dirty = true;
		} else if (washer.washProgress != 0) {
			washer.washProgress = 0;
			dirty = true;
		}

		boolean shouldBeRunning = washer.washProgress > 0;
		if (state.getValue(WasherMachineBlock.RUNNING) != shouldBeRunning) {
			level.setBlock(pos, state.setValue(WasherMachineBlock.RUNNING, shouldBeRunning), Block.UPDATE_ALL);
		}

		if (dirty) {
			washer.setChanged();
		}
		if (sync) {
			washer.syncToClient();
		}
	}

	@Override
	public Component getDisplayName() {
		return Component.translatable("container.laundryroom.washer_machine");
	}

	@Override
	@Nullable
	public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
		return new WasherMachineMenu(containerId, playerInventory, this, dataAccess);
	}

	@Override
	protected void loadAdditional(ValueInput input) {
		super.loadAdditional(input);
		items.clear();
		ContainerHelper.loadAllItems(input, items);
		water = input.getIntOr("Water", 0);
		detergent = input.getIntOr("Detergent", 0);
		washProgress = input.getIntOr("WashProgress", 0);
	}

	@Override
	protected void saveAdditional(ValueOutput output) {
		super.saveAdditional(output);
		ContainerHelper.saveAllItems(output, items);
		output.putInt("Water", water);
		output.putInt("Detergent", detergent);
		output.putInt("WashProgress", washProgress);
	}

	@Override
	public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
		return saveWithoutMetadata(registries);
	}

	@Override
	@Nullable
	public Packet<ClientGamePacketListener> getUpdatePacket() {
		return ClientboundBlockEntityDataPacket.create(this);
	}

	@Override
	public int getContainerSize() {
		return SLOT_COUNT;
	}

	@Override
	public boolean isEmpty() {
		for (ItemStack stack : items) {
			if (!stack.isEmpty()) {
				return false;
			}
		}
		return true;
	}

	@Override
	public ItemStack getItem(int slot) {
		return items.get(slot);
	}

	private static boolean isArmorSlot(int slot) {
		return (slot >= INPUT_SLOT_START && slot < INPUT_SLOT_START + INPUT_SLOT_COUNT)
			|| (slot >= OUTPUT_SLOT_START && slot < OUTPUT_SLOT_START + OUTPUT_SLOT_COUNT);
	}

	@Override
	public ItemStack removeItem(int slot, int amount) {
		ItemStack removed = ContainerHelper.removeItem(items, slot, amount);
		if (!removed.isEmpty()) {
			if (slot < INPUT_SLOT_COUNT) {
				washProgress = 0;
			} else if (slot == WATER_OUTPUT_SLOT) {
				tryConsumeWaterBucketFromSlot();
			}
			if (isArmorSlot(slot)) {
				syncToClient();
			}
			setChanged();
		}
		return removed;
	}

	@Override
	public ItemStack removeItemNoUpdate(int slot) {
		ItemStack taken = ContainerHelper.takeItem(items, slot);
		if (!taken.isEmpty() && isArmorSlot(slot)) {
			syncToClient();
		}
		return taken;
	}

	@Override
	public void setItem(int slot, ItemStack stack) {
		items.set(slot, stack);
		if (!stack.isEmpty() && stack.getCount() > getMaxStackSize()) {
			stack.setCount(getMaxStackSize());
		}
		if (slot == WATER_INPUT_SLOT || slot == WATER_OUTPUT_SLOT) {
			tryConsumeWaterBucketFromSlot();
		} else if (slot == DETERGENT_SLOT) {
			tryConsumeDetergentFromSlot();
		} else if (slot < INPUT_SLOT_COUNT) {
			washProgress = 0;
		}
		if (isArmorSlot(slot)) {
			syncToClient();
		}
		setChanged();
	}

	@Override
	public boolean stillValid(Player player) {
		return Container.stillValidBlockEntity(this, player);
	}

	@Override
	public void clearContent() {
		items.clear();
		washProgress = 0;
	}
}
