package com.laundryroom.client.render;

import com.laundryroom.block.WasherMachineBlock;
import com.laundryroom.block.entity.WasherMachineBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class WasherMachineRenderer implements BlockEntityRenderer<WasherMachineBlockEntity, WasherMachineRenderState> {
	private final ItemModelResolver itemModelResolver;

	public WasherMachineRenderer(BlockEntityRendererProvider.Context context) {
		this.itemModelResolver = context.itemModelResolver();
	}

	@Override
	public WasherMachineRenderState createRenderState() {
		return new WasherMachineRenderState();
	}

	@Override
	public void extractRenderState(
		WasherMachineBlockEntity blockEntity,
		WasherMachineRenderState renderState,
		float partialTick,
		Vec3 cameraPos,
		@Nullable ModelFeatureRenderer.CrumblingOverlay crumblingOverlay
	) {
		BlockEntityRenderer.super.extractRenderState(blockEntity, renderState, partialTick, cameraPos, crumblingOverlay);

		renderState.facing = blockEntity.getBlockState().getValue(WasherMachineBlock.FACING);
		renderState.running = blockEntity.getBlockState().getValue(WasherMachineBlock.RUNNING);

		Level level = blockEntity.getLevel();
		renderState.spinTime = level != null ? (level.getGameTime() + partialTick) : partialTick;

		int posSeed = (int) blockEntity.getBlockPos().asLong();
		for (int i = 0; i < WasherMachineBlockEntity.INPUT_SLOT_COUNT; i++) {
			ItemStack stack = blockEntity.getItem(WasherMachineBlockEntity.INPUT_SLOT_START + i);
			if (stack.isEmpty()) {
				stack = blockEntity.getItem(WasherMachineBlockEntity.OUTPUT_SLOT_START + i);
			}
			this.itemModelResolver.updateForTopItem(
				renderState.armorItems[i],
				stack,
				ItemDisplayContext.FIXED,
				level,
				null,
				posSeed + i
			);
		}
	}

	@Override
	public void submit(
		WasherMachineRenderState renderState,
		PoseStack poseStack,
		SubmitNodeCollector submitNodeCollector,
		CameraRenderState cameraRenderState
	) {
		poseStack.pushPose();
		// Center on the circular drum window
		poseStack.translate(0.5F, 0.43F, 0.5F);

		float facingAngle = switch (renderState.facing) {
			case SOUTH -> 180.0F;
			case WEST -> 90.0F;
			case EAST -> 270.0F;
			default -> 0.0F;
		};
		poseStack.rotateDegrees(Axis.YP, facingAngle);

		// Position inside the drum cavity just behind the front glass
		poseStack.translate(0.0F, 0.0F, -0.18F);

		float baseSpin = renderState.running ? (renderState.spinTime * 16.0F) % 360.0F : 0.0F;

		for (int i = 0; i < WasherMachineBlockEntity.INPUT_SLOT_COUNT; i++) {
			if (renderState.armorItems[i].isEmpty()) {
				continue;
			}

			poseStack.pushPose();
			float angleRad = (float) Math.toRadians(baseSpin + i * 90.0F);
			float radius = 0.12F;
			float ox = (float) Math.cos(angleRad) * radius;
			float oy = (float) Math.sin(angleRad) * radius;
			float oz = (i % 2 == 0 ? 0.02F : -0.02F);

			poseStack.translate(ox, oy, oz);

			if (renderState.running) {
				poseStack.rotateDegrees(Axis.ZP, baseSpin * 1.5F + i * 45.0F);
				poseStack.rotateDegrees(Axis.YP, baseSpin * 2.0F);
			}

			poseStack.scale(0.24F, 0.24F, 0.24F);
			renderState.armorItems[i].submit(
				poseStack,
				submitNodeCollector,
				renderState.lightCoords,
				OverlayTexture.NO_OVERLAY,
				0
			);
			poseStack.popPose();
		}

		poseStack.popPose();
	}
}
