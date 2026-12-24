package com.laundryroom.menu;

import com.laundryroom.registry.ModBlocks;
import com.laundryroom.registry.ModItems;
import com.laundryroom.registry.ModMenuTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class VendingMachineMenu extends AbstractContainerMenu {
	public static final int BUY_ONE_BUTTON_ID = 0;
	public static final int BUY_FIVE_BUTTON_ID = 1;
	public static final int XP_COST_PER_BOTTLE = 1;

	private final ContainerLevelAccess access;
	private final SimpleContainer dispenserTray = new SimpleContainer(1);

	public VendingMachineMenu(int containerId, Inventory playerInventory) {
		this(containerId, playerInventory, ContainerLevelAccess.NULL);
	}

	public VendingMachineMenu(int containerId, Inventory playerInventory, ContainerLevelAccess access) {
		super(ModMenuTypes.VENDING_MACHINE, containerId);
		this.access = access;

		// Slot 0: Dispenser tray output
		this.addSlot(new Slot(this.dispenserTray, 0, 134, 35) {
			@Override
			public boolean mayPlace(ItemStack stack) {
				return false;
			}
		});

		// Player inventory (3x9)
		for (int row = 0; row < 3; row++) {
			for (int col = 0; col < 9; col++) {
				this.addSlot(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
			}
		}

		// Player hotbar (1x9)
		for (int col = 0; col < 9; col++) {
			this.addSlot(new Slot(playerInventory, col, 8 + col * 18, 142));
		}
	}

	@Override
	public boolean clickMenuButton(Player player, int id) {
		int amount = switch (id) {
			case BUY_ONE_BUTTON_ID -> 1;
			case BUY_FIVE_BUTTON_ID -> 5;
			default -> 0;
		};
		if (amount <= 0) {
			return false;
		}

		int xpCost = amount * XP_COST_PER_BOTTLE;
		if (!player.getAbilities().instabuild && player.experienceLevel < xpCost) {
			return false;
		}

		ItemStack current = this.dispenserTray.getItem(0);
		if (!current.isEmpty() && (!current.is(ModItems.DETERGENT) || current.getCount() + amount > current.getMaxStackSize())) {
			return false;
		}

		if (!player.getAbilities().instabuild) {
			player.giveExperienceLevels(-xpCost);
		}

		if (current.isEmpty()) {
			this.dispenserTray.setItem(0, new ItemStack(ModItems.DETERGENT, amount));
		} else {
			current.grow(amount);
			this.dispenserTray.setChanged();
		}

		this.access.execute((level, pos) -> {
			level.playSound(null, pos, SoundEvents.DISPENSER_DISPENSE, SoundSource.BLOCKS, 0.8F, 1.1F);
			level.playSound(null, pos, SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.BLOCKS, 0.6F, 1.2F);
		});

		return true;
	}

	@Override
	public boolean stillValid(Player player) {
		return stillValid(this.access, player, ModBlocks.VENDING_MACHINE);
	}

	@Override
	public void removed(Player player) {
		super.removed(player);
		this.access.execute((level, pos) -> this.clearContainer(player, this.dispenserTray));
	}

	@Override
	public ItemStack quickMoveStack(Player player, int index) {
		ItemStack result = ItemStack.EMPTY;
		Slot slot = this.slots.get(index);
		if (slot != null && slot.hasItem()) {
			ItemStack slotStack = slot.getItem();
			result = slotStack.copy();
			if (index == 0) {
				if (!this.moveItemStackTo(slotStack, 1, 37, true)) {
					return ItemStack.EMPTY;
				}
			} else if (index < 28) {
				if (!this.moveItemStackTo(slotStack, 28, 37, false)) {
					return ItemStack.EMPTY;
				}
			} else if (index < 37) {
				if (!this.moveItemStackTo(slotStack, 1, 28, false)) {
					return ItemStack.EMPTY;
				}
			}

			if (slotStack.isEmpty()) {
				slot.setByPlayer(ItemStack.EMPTY);
			} else {
				slot.setChanged();
			}

			if (slotStack.getCount() == result.getCount()) {
				return ItemStack.EMPTY;
			}

			slot.onTake(player, slotStack);
		}
		return result;
	}
}
