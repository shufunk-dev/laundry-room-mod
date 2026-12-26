package com.laundryroom.client.render;

import com.laundryroom.block.LargeFoldingTableBlock;
import com.laundryroom.block.SmallFoldingTableBlock;
import com.laundryroom.block.entity.FoldingTableBlockEntity;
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

public class FoldingTableRenderer implements BlockEntityRenderer<FoldingTableBlockEntity, FoldingTableRenderState> {
	private final ItemModelResolver itemModelResolver;

	public FoldingTableRenderer(BlockEntityRendererProvider.Context context) {
		this.itemModelResolver = context.itemModelResolver();
	}

	@Override
	public FoldingTableRenderState createRenderState() {
		return new FoldingTableRenderState();
	}

	@Override
	public void extractRenderState(
		FoldingTableBlockEntity blockEntity,
		FoldingTableRenderState renderState,
		float partialTick,
		Vec3 cameraPos,
		@Nullable ModelFeatureRenderer.CrumblingOverlay crumblingOverlay
	) {
		BlockEntityRenderer.super.extractRenderState(blockEntity, renderState, partialTick, cameraPos, crumblingOverlay);
		renderState.isLarge = blockEntity.isLarge();
		renderState.facing = renderState.isLarge
			? blockEntity.getBlockState().getValue(LargeFoldingTableBlock.FACING)
			: blockEntity.getBlockState().getValue(SmallFoldingTableBlock.FACING);

		Level level = blockEntity.getLevel();
		int posSeed = (int) blockEntity.getBlockPos().asLong();
		int count = blockEntity.getActiveSlotCount();
		for (int i = 0; i < count; i++) {
			ItemStack stack = blockEntity.getItem(i);
			this.itemModelResolver.updateForTopItem(
				renderState.tableItems[i],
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
		FoldingTableRenderState renderState,
		PoseStack poseStack,
		SubmitNodeCollector submitNodeCollector,
		CameraRenderState cameraRenderState
	) {
		poseStack.pushPose();
		poseStack.translate(0.5F, 0.84F, 0.5F);

		float facingAngle = switch (renderState.facing) {
			case SOUTH -> 180.0F;
			case WEST -> 90.0F;
			case EAST -> 270.0F;
			default -> 0.0F;
		};
		poseStack.rotateDegrees(Axis.YP, facingAngle);

		int count = renderState.isLarge ? 4 : 2;
		for (int i = 0; i < count; i++) {
			if (renderState.tableItems[i].isEmpty()) {
				continue;
			}

			float xOffset;
			if (!renderState.isLarge) {
				xOffset = (i == 0) ? -0.22F : 0.22F;
			} else {
				// Spread 4 items across the 2-block-wide rectangle (LEFT at 0, RIGHT at +1 along clockwise X)
				xOffset = switch (i) {
					case 0 -> -0.22F;
					case 1 -> 0.24F;
					case 2 -> 0.76F;
					default -> 1.22F;
				};
			}

			poseStack.pushPose();
			poseStack.translate(xOffset, 0.0F, 0.0F);
			poseStack.rotateDegrees(Axis.XP, 90.0F);
			poseStack.scale(0.35F, 0.35F, 0.35F);

			renderState.tableItems[i].submit(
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
