package com.laundryroom.menu;

import com.laundryroom.block.entity.WasherMachineBlockEntity;
import com.laundryroom.registry.ModItems;
import com.laundryroom.registry.ModMenuTypes;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class WasherMachineMenu extends AbstractContainerMenu {
	private final Container container;
	private final ContainerData data;

	public WasherMachineMenu(int containerId, Inventory playerInventory) {
		this(
			containerId,
			playerInventory,
			new SimpleContainer(WasherMachineBlockEntity.SLOT_COUNT),
			new SimpleContainerData(4)
		);
	}

	public WasherMachineMenu(int containerId, Inventory playerInventory, Container container, ContainerData data) {
		super(ModMenuTypes.WASHER_MACHINE, containerId);
		checkContainerSize(container, WasherMachineBlockEntity.SLOT_COUNT);
		checkContainerDataCount(data, 4);
		this.container = container;
		this.data = data;

		// Slots 0..3: 2x2 Armor input grid
		for (int row = 0; row < 2; row++) {
			for (int col = 0; col < 2; col++) {
				int slotIdx = WasherMachineBlockEntity.INPUT_SLOT_START + row * 2 + col;
				this.addSlot(new Slot(container, slotIdx, 25 + col * 18, 24 + row * 18) {
					@Override
					public boolean mayPlace(ItemStack stack) {
						return WasherMachineBlockEntity.isWashableArmor(stack);
					}

					@Override
					public int getMaxStackSize() {
						return 1;
					}
				});
			}
		}

		// Slot 4: Water bucket input
		this.addSlot(new Slot(container, WasherMachineBlockEntity.WATER_INPUT_SLOT, 67, 20) {
			@Override
			public boolean mayPlace(ItemStack stack) {
				return stack.is(Items.WATER_BUCKET);
			}

			@Override
			public int getMaxStackSize() {
				return 1;
			}
		});

		// Slot 5: Empty bucket output (stacks up to 16)
		this.addSlot(new Slot(container, WasherMachineBlockEntity.WATER_OUTPUT_SLOT, 93, 20) {
			@Override
			public boolean mayPlace(ItemStack stack) {
				return false;
			}
		});

		// Slot 6: Special Detergent input
		this.addSlot(new Slot(container, WasherMachineBlockEntity.DETERGENT_SLOT, 80, 46) {
			@Override
			public boolean mayPlace(ItemStack stack) {
				return stack.is(ModItems.DETERGENT);
			}
		});

		// Slots 7..10: 2x2 Cleaned armor output grid
		for (int row = 0; row < 2; row++) {
			for (int col = 0; col < 2; col++) {
				int slotIdx = WasherMachineBlockEntity.OUTPUT_SLOT_START + row * 2 + col;
				this.addSlot(new Slot(container, slotIdx, 118 + col * 18, 24 + row * 18) {
					@Override
					public boolean mayPlace(ItemStack stack) {
						return false;
					}
				});
			}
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

		this.addDataSlots(data);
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

			int invStart = WasherMachineBlockEntity.SLOT_COUNT;
			int invEnd = invStart + 36;

			if (index >= WasherMachineBlockEntity.OUTPUT_SLOT_START
				&& index < WasherMachineBlockEntity.OUTPUT_SLOT_START + WasherMachineBlockEntity.OUTPUT_SLOT_COUNT) {
				if (!this.moveItemStackTo(slotStack, invStart, invEnd, true)) {
					return ItemStack.EMPTY;
				}
				slot.onQuickCraft(slotStack, result);
			} else if (index < WasherMachineBlockEntity.SLOT_COUNT) {
				if (!this.moveItemStackTo(slotStack, invStart, invEnd, false)) {
					return ItemStack.EMPTY;
				}
			} else {
				if (WasherMachineBlockEntity.isWashableArmor(slotStack)) {
					if (!this.moveItemStackTo(
						slotStack,
						WasherMachineBlockEntity.INPUT_SLOT_START,
						WasherMachineBlockEntity.INPUT_SLOT_START + WasherMachineBlockEntity.INPUT_SLOT_COUNT,
						false
					)) {
						return ItemStack.EMPTY;
					}
				} else if (slotStack.is(Items.WATER_BUCKET)) {
					if (!this.moveItemStackTo(slotStack, WasherMachineBlockEntity.WATER_INPUT_SLOT, WasherMachineBlockEntity.WATER_INPUT_SLOT + 1, false)) {
						return ItemStack.EMPTY;
					}
				} else if (slotStack.is(ModItems.DETERGENT)) {
					if (!this.moveItemStackTo(slotStack, WasherMachineBlockEntity.DETERGENT_SLOT, WasherMachineBlockEntity.DETERGENT_SLOT + 1, false)) {
						return ItemStack.EMPTY;
					}
				} else if (index < invStart + 27) {
					if (!this.moveItemStackTo(slotStack, invStart + 27, invEnd, false)) {
						return ItemStack.EMPTY;
					}
				} else if (index < invEnd) {
					if (!this.moveItemStackTo(slotStack, invStart, invStart + 27, false)) {
						return ItemStack.EMPTY;
					}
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

	public int getWater() {
		return data.get(0);
	}

	public int getDetergent() {
		return data.get(1);
	}

	public int getWashProgress() {
		return data.get(2);
	}

	public int getCycleTicks() {
		return Math.max(1, data.get(3));
	}
}
