package com.laundryroom.menu;

import com.laundryroom.registry.ModMenuTypes;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class FoldingTableMenu extends AbstractContainerMenu {
	private final Container container;
	private final int slotCount;

	public static FoldingTableMenu createSmall(int containerId, Inventory playerInventory) {
		return createSmall(containerId, playerInventory, new SimpleContainer(2));
	}

	public static FoldingTableMenu createSmall(int containerId, Inventory playerInventory, Container container) {
		return new FoldingTableMenu(ModMenuTypes.SMALL_FOLDING_TABLE, containerId, playerInventory, container, 2);
	}

	public static FoldingTableMenu createLarge(int containerId, Inventory playerInventory) {
		return createLarge(containerId, playerInventory, new SimpleContainer(4));
	}

	public static FoldingTableMenu createLarge(int containerId, Inventory playerInventory, Container container) {
		return new FoldingTableMenu(ModMenuTypes.LARGE_FOLDING_TABLE, containerId, playerInventory, container, 4);
	}

	private FoldingTableMenu(
		MenuType<?> menuType,
		int containerId,
		Inventory playerInventory,
		Container container,
		int slotCount
	) {
		super(menuType, containerId);
		checkContainerSize(container, slotCount);
		this.container = container;
		this.slotCount = slotCount;

		int startX = slotCount == 2 ? 71 : 53;
		for (int i = 0; i < slotCount; i++) {
			this.addSlot(new Slot(container, i, startX + i * 18, 35) {
				@Override
				public int getMaxStackSize() {
					return 1;
				}
			});
		}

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

	public int getSlotCount() {
		return slotCount;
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

			if (index < slotCount) {
				if (!this.moveItemStackTo(slotStack, slotCount, slotCount + 36, true)) {
					return ItemStack.EMPTY;
				}
			} else if (!this.moveItemStackTo(slotStack, 0, slotCount, false)) {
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
