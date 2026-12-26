package com.laundryroom.client.render;

import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.core.Direction;

public class FoldingTableRenderState extends BlockEntityRenderState {
	public Direction facing = Direction.NORTH;
	public boolean isLarge = false;
	public final ItemStackRenderState[] tableItems = new ItemStackRenderState[] {
		new ItemStackRenderState(),
		new ItemStackRenderState(),
		new ItemStackRenderState(),
		new ItemStackRenderState()
	};
}
