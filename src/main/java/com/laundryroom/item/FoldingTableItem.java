package com.laundryroom.item;

import com.laundryroom.block.LargeFoldingTableBlock;
import com.laundryroom.block.SmallFoldingTableBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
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

public class FoldingTableItem extends BlockItem {
	private final boolean isLarge;

	public FoldingTableItem(Block block, Properties properties, boolean isLarge) {
		super(block, properties);
		this.isLarge = isLarge;
	}

	@Override
	public Component getName(ItemStack stack) {
		if (FoldingItemHelper.isOpen(stack)) {
			return Component.translatable(
				isLarge ? "item.laundryroom.large_folding_table.open" : "item.laundryroom.small_folding_table.open"
			);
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

		// Stack onto existing folded table pile
		if (!open && clickedState.is(this.getBlock())) {
			boolean clickedOpen = isLarge
				? clickedState.getValue(LargeFoldingTableBlock.OPEN)
				: clickedState.getValue(SmallFoldingTableBlock.OPEN);
			int count = isLarge
				? clickedState.getValue(LargeFoldingTableBlock.PILE_COUNT)
				: clickedState.getValue(SmallFoldingTableBlock.PILE_COUNT);

			if (!clickedOpen && count < 4) {
				if (!level.isClientSide()) {
					BlockState updated = isLarge
						? clickedState.setValue(LargeFoldingTableBlock.PILE_COUNT, count + 1)
						: clickedState.setValue(SmallFoldingTableBlock.PILE_COUNT, count + 1);
					level.setBlock(clickedPos, updated, Block.UPDATE_ALL);
					if (player == null || !player.getAbilities().instabuild) {
						stack.shrink(1);
					}
					level.playSound(null, clickedPos, SoundEvents.METAL_PLACE, SoundSource.BLOCKS, 0.8F, 1.1F);
				}
				return InteractionResult.SUCCESS;
			}
		}

		BlockPlaceContext placeContext = new BlockPlaceContext(context);
		if (!placeContext.canPlace() || player == null) {
			return InteractionResult.FAIL;
		}

		BlockPos placePos = placeContext.getClickedPos();
		Direction facing = player.getDirection().getOpposite();

		if (!isLarge) {
			BlockState newState = this.getBlock().defaultBlockState()
				.setValue(SmallFoldingTableBlock.OPEN, open)
				.setValue(SmallFoldingTableBlock.PILE_COUNT, 1)
				.setValue(SmallFoldingTableBlock.FACING, facing);
			if (!level.isClientSide()) {
				level.setBlock(placePos, newState, Block.UPDATE_ALL);
				if (!player.getAbilities().instabuild) {
					stack.shrink(1);
				}
				level.playSound(null, placePos, SoundEvents.METAL_PLACE, SoundSource.BLOCKS, 0.8F, 1.0F);
			}
			return InteractionResult.SUCCESS;
		}

		// Large folding table
		if (!open) {
			BlockState foldedState = this.getBlock().defaultBlockState()
				.setValue(LargeFoldingTableBlock.OPEN, false)
				.setValue(LargeFoldingTableBlock.PILE_COUNT, 1)
				.setValue(LargeFoldingTableBlock.PART, LargeFoldingTableBlock.TablePart.SINGLE)
				.setValue(LargeFoldingTableBlock.FACING, facing);
			if (!level.isClientSide()) {
				level.setBlock(placePos, foldedState, Block.UPDATE_ALL);
				if (!player.getAbilities().instabuild) {
					stack.shrink(1);
				}
				level.playSound(null, placePos, SoundEvents.METAL_PLACE, SoundSource.BLOCKS, 0.8F, 1.0F);
			}
			return InteractionResult.SUCCESS;
		}

		// Open Large Table requires 2 adjacent blocks (LEFT + RIGHT)
		BlockPos rightPos = placePos.relative(facing.getClockWise());
		if (!level.getBlockState(rightPos).canBeReplaced()) {
			return InteractionResult.FAIL;
		}

		if (!level.isClientSide()) {
			BlockState leftState = this.getBlock().defaultBlockState()
				.setValue(LargeFoldingTableBlock.OPEN, true)
				.setValue(LargeFoldingTableBlock.PILE_COUNT, 1)
				.setValue(LargeFoldingTableBlock.PART, LargeFoldingTableBlock.TablePart.LEFT)
				.setValue(LargeFoldingTableBlock.FACING, facing);
			BlockState rightState = leftState.setValue(LargeFoldingTableBlock.PART, LargeFoldingTableBlock.TablePart.RIGHT);

			level.setBlock(placePos, leftState, Block.UPDATE_ALL);
			level.setBlock(rightPos, rightState, Block.UPDATE_ALL);
			if (!player.getAbilities().instabuild) {
				stack.shrink(1);
			}
			level.playSound(null, placePos, SoundEvents.METAL_PLACE, SoundSource.BLOCKS, 0.8F, 1.0F);
		}
		return InteractionResult.SUCCESS;
	}
}
