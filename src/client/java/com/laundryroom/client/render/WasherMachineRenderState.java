package com.laundryroom.client.render;

import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.core.Direction;

public class WasherMachineRenderState extends BlockEntityRenderState {
	public Direction facing = Direction.NORTH;
	public boolean running = false;
	public float spinTime = 0.0F;
	public final ItemStackRenderState[] armorItems = new ItemStackRenderState[] {
		new ItemStackRenderState(),
		new ItemStackRenderState(),
		new ItemStackRenderState(),
		new ItemStackRenderState()
	};
}
