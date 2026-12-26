package com.laundryroom.item;

import com.laundryroom.registry.ModDataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public final class FoldingItemHelper {
	private FoldingItemHelper() {
	}

	public static boolean isOpen(ItemStack stack) {
		return Boolean.TRUE.equals(stack.get(ModDataComponents.FOLDING_OPEN));
	}

	public static void setOpen(ItemStack stack, boolean open) {
		if (open) {
			stack.set(ModDataComponents.FOLDING_OPEN, true);
		} else {
			stack.remove(ModDataComponents.FOLDING_OPEN);
		}
	}

	public static boolean isLookingUp(Player player) {
		return player.getXRot() < -45.0F;
	}

	public static void toggleOpenInHand(Level level, Player player, InteractionHand hand, ItemStack stack) {
		boolean nowOpen = !isOpen(stack);
		if (stack.getCount() > 1 && nowOpen) {
			ItemStack single = stack.copyWithCount(1);
			setOpen(single, true);
			stack.shrink(1);
			if (!player.getInventory().add(single)) {
				Containers.dropItemStack(level, player.getX(), player.getY(), player.getZ(), single);
			}
		} else {
			setOpen(stack, nowOpen);
		}

		if (!level.isClientSide()) {
			level.playSound(
				null,
				player.blockPosition(),
				nowOpen ? SoundEvents.IRON_TRAPDOOR_OPEN : SoundEvents.IRON_TRAPDOOR_CLOSE,
				SoundSource.PLAYERS,
				0.7F,
				1.2F
			);
			player.sendOverlayMessage(
				Component.translatable(nowOpen ? "message.laundryroom.unfolded" : "message.laundryroom.folded")
			);
		}
	}

	public static void giveFoldedItem(Player player, Item item) {
		ItemStack folded = new ItemStack(item, 1);
		if (!player.getInventory().add(folded)) {
			Containers.dropItemStack(player.level(), player.getX(), player.getY(), player.getZ(), folded);
		}
	}
}
