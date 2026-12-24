package com.laundryroom.client.render;

import com.laundryroom.block.entity.LaundryCartBlockEntity;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.core.Direction;

public class LaundryCartRenderState extends BlockEntityRenderState {
	public Direction facing = Direction.NORTH;
	public final ItemStackRenderState[] cartItems = createArray();

	private static ItemStackRenderState[] createArray() {
		ItemStackRenderState[] arr = new ItemStackRenderState[LaundryCartBlockEntity.SLOT_COUNT];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = new ItemStackRenderState();
		}
		return arr;
	}
}
