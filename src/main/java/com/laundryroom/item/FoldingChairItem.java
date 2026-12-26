package com.laundryroom.item;

import com.laundryroom.block.FoldingChairBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class FoldingChairItem extends BlockItem {
	public FoldingChairItem(Block block, Properties properties) {
		super(block, properties);
	}

	@Override
	public Component getName(ItemStack stack) {
		if (FoldingItemHelper.isOpen(stack)) {
			return Component.translatable("item.laundryroom.folding_chair.open");
		}
		return super.getName(stack);
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand) {
		ItemStack stack = player.getItemInHand(hand);
		if (FoldingItemHelper.isLookingUp(player)) {
			FoldingItemHelper.toggleOpenInHand(level, player, hand, stack);
			return InteractionResult.SUCCESS;
		}
		return super.use(level, player, hand);
	}

	@Override
	public InteractionResult useOn(UseOnContext context) {
		Player player = context.getPlayer();
		ItemStack stack = context.getItemInHand();
		Level level = context.getLevel();

		if (player != null && FoldingItemHelper.isLookingUp(player)) {
			FoldingItemHelper.toggleOpenInHand(level, player, context.getHand(), stack);
			return InteractionResult.SUCCESS;
		}

		boolean open = FoldingItemHelper.isOpen(stack);
		BlockPos clickedPos = context.getClickedPos();
		BlockState clickedState = level.getBlockState(clickedPos);

		// Stack onto existing folded pile if holding a folded chair
		if (!open && clickedState.is(this.getBlock())
			&& !clickedState.getValue(FoldingChairBlock.OPEN)
			&& clickedState.getValue(FoldingChairBlock.PILE_COUNT) < 4) {
			if (!level.isClientSide()) {
				level.setBlock(
					clickedPos,
					clickedState.setValue(FoldingChairBlock.PILE_COUNT, clickedState.getValue(FoldingChairBlock.PILE_COUNT) + 1),
					Block.UPDATE_ALL
				);
				if (player == null || !player.getAbilities().instabuild) {
					stack.shrink(1);
				}
				level.playSound(null, clickedPos, SoundEvents.METAL_PLACE, SoundSource.BLOCKS, 0.8F, 1.1F);
			}
			return InteractionResult.SUCCESS;
		}

		BlockPlaceContext placeContext = new BlockPlaceContext(context);
		if (!placeContext.canPlace()) {
			return InteractionResult.FAIL;
		}

		BlockPos placePos = placeContext.getClickedPos();
		if (player == null) {
			return InteractionResult.FAIL;
		}

		BlockState newState = this.getBlock().defaultBlockState()
			.setValue(FoldingChairBlock.OPEN, open)
			.setValue(FoldingChairBlock.PILE_COUNT, 1)
			.setValue(
				FoldingChairBlock.FACING,
				open ? player.getDirection().getOpposite() : player.getDirection()
			);

		if (!level.isClientSide()) {
			level.setBlock(placePos, newState, Block.UPDATE_ALL);
			if (!player.getAbilities().instabuild) {
				stack.shrink(1);
			}
			level.playSound(null, placePos, SoundEvents.METAL_PLACE, SoundSource.BLOCKS, 0.8F, 1.0F);
		}
		return InteractionResult.SUCCESS;
	}
}
