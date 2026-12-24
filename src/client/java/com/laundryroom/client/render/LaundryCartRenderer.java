package com.laundryroom.client.render;

import com.laundryroom.block.LaundryCartBlock;
import com.laundryroom.block.entity.LaundryCartBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class LaundryCartRenderer implements BlockEntityRenderer<LaundryCartBlockEntity, LaundryCartRenderState> {
	private final ItemModelResolver itemModelResolver;

	public LaundryCartRenderer(BlockEntityRendererProvider.Context context) {
		this.itemModelResolver = context.itemModelResolver();
	}

	@Override
	public LaundryCartRenderState createRenderState() {
		return new LaundryCartRenderState();
	}

	@Override
	public void extractRenderState(
		LaundryCartBlockEntity blockEntity,
		LaundryCartRenderState renderState,
		float partialTick,
		Vec3 cameraPos,
		@Nullable ModelFeatureRenderer.CrumblingOverlay crumblingOverlay
	) {
		BlockEntityRenderer.super.extractRenderState(blockEntity, renderState, partialTick, cameraPos, crumblingOverlay);
		renderState.facing = blockEntity.getBlockState().getValue(LaundryCartBlock.FACING);

		Level level = blockEntity.getLevel();
		int posSeed = (int) blockEntity.getBlockPos().asLong();
		for (int i = 0; i < LaundryCartBlockEntity.SLOT_COUNT; i++) {
			ItemStack stack = blockEntity.getItem(i);
			this.itemModelResolver.updateForTopItem(
				renderState.cartItems[i],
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
		LaundryCartRenderState renderState,
		PoseStack poseStack,
		SubmitNodeCollector submitNodeCollector,
		CameraRenderState cameraRenderState
	) {
		poseStack.pushPose();
		poseStack.translate(0.5F, 0.25F, 0.5F);

		float facingAngle = switch (renderState.facing) {
			case SOUTH -> 180.0F;
			case WEST -> 90.0F;
			case EAST -> 270.0F;
			default -> 0.0F;
		};
		poseStack.rotateDegrees(Axis.YP, facingAngle);

		// Pile up to 16 items in 4x4 layers inside the cart basket
		int visibleIndex = 0;
		for (int i = 0; i < LaundryCartBlockEntity.SLOT_COUNT; i++) {
			if (renderState.cartItems[i].isEmpty()) {
				continue;
			}

			int layer = visibleIndex / 4; // 0..3
			int cell = visibleIndex % 4;  // 0..3
			float gridX = (cell % 2 == 0 ? -0.13F : 0.13F) + ((i % 3) - 1) * 0.03F;
			float gridZ = (cell < 2 ? -0.13F : 0.13F) + (((i / 2) % 3) - 1) * 0.03F;
			float heightY = layer * 0.11F + (cell * 0.015F);

			poseStack.pushPose();
			poseStack.translate(gridX, heightY, gridZ);
			// Lay items loosely folded/piled in the basket
			poseStack.rotateDegrees(Axis.XP, 75.0F + (i % 4) * 6.0F);
			poseStack.rotateDegrees(Axis.ZP, (i * 37) % 360);
			poseStack.scale(0.32F, 0.32F, 0.32F);

			renderState.cartItems[i].submit(
				poseStack,
				submitNodeCollector,
				renderState.lightCoords,
				OverlayTexture.NO_OVERLAY,
				0
			);
			poseStack.popPose();

			visibleIndex++;
		}

		poseStack.popPose();
	}
}
