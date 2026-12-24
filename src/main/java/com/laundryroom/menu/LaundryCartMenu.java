package com.laundryroom.menu;

import com.laundryroom.block.entity.LaundryCartBlockEntity;
import com.laundryroom.registry.ModMenuTypes;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class LaundryCartMenu extends AbstractContainerMenu {
	private final Container container;

	public LaundryCartMenu(int containerId, Inventory playerInventory) {
		this(containerId, playerInventory, new SimpleContainer(LaundryCartBlockEntity.SLOT_COUNT));
	}

	public LaundryCartMenu(int containerId, Inventory playerInventory, Container container) {
		super(ModMenuTypes.LAUNDRY_CART, containerId);
		checkContainerSize(container, LaundryCartBlockEntity.SLOT_COUNT);
		this.container = container;

		// 4x4 cart grid (slots 0..15)
		for (int row = 0; row < 4; row++) {
			for (int col = 0; col < 4; col++) {
				this.addSlot(new Slot(container, row * 4 + col, 53 + col * 18, 18 + row * 18));
			}
		}

		// Player inventory (3x9)
		for (int row = 0; row < 3; row++) {
			for (int col = 0; col < 9; col++) {
				this.addSlot(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, 102 + row * 18));
			}
		}

		// Player hotbar (1x9)
		for (int col = 0; col < 9; col++) {
			this.addSlot(new Slot(playerInventory, col, 8 + col * 18, 160));
		}
	}

	@Override
	public boolean stillValid(Player player) {
		return container.stillValid(player);
	}

	@Override
	public ItemStack quickMoveStack(Player player, int index) {
		ItemStack result = ItemStack.EMPTY;
		Slot slot = this.slots.get(index);
		if (slot != null && slot.hasItem()) {
			ItemStack slotStack = slot.getItem();
			result = slotStack.copy();
			int cartSize = LaundryCartBlockEntity.SLOT_COUNT;

			if (index < cartSize) {
				if (!this.moveItemStackTo(slotStack, cartSize, cartSize + 36, true)) {
					return ItemStack.EMPTY;
				}
			} else if (!this.moveItemStackTo(slotStack, 0, cartSize, false)) {
				return ItemStack.EMPTY;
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
