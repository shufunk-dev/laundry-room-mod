package com.laundryroom.block;

import com.laundryroom.entity.SeatEntity;
import com.laundryroom.item.FoldingItemHelper;
import com.laundryroom.registry.ModBlocks;
import com.laundryroom.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.List;

public class FoldingChairBlock extends Block {
	public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;
	public static final BooleanProperty OPEN = BooleanProperty.create("open");
	public static final IntegerProperty PILE_COUNT = IntegerProperty.create("count", 1, 4);

	private static final VoxelShape SEAT_SHAPE = Block.box(3.0, 0.0, 3.0, 13.0, 7.5, 13.0);
	private static final VoxelShape OPEN_NORTH = Shapes.or(SEAT_SHAPE, Block.box(3.0, 7.5, 11.5, 13.0, 15.0, 13.0));
	private static final VoxelShape OPEN_SOUTH = Shapes.or(SEAT_SHAPE, Block.box(3.0, 7.5, 3.0, 13.0, 15.0, 4.5));
	private static final VoxelShape OPEN_WEST  = Shapes.or(SEAT_SHAPE, Block.box(11.5, 7.5, 3.0, 13.0, 15.0, 13.0));
	private static final VoxelShape OPEN_EAST  = Shapes.or(SEAT_SHAPE, Block.box(3.0, 7.5, 3.0, 4.5, 15.0, 13.0));
	private static final VoxelShape[] PILE_SHAPES = new VoxelShape[] {
		Block.box(2.0, 0.0, 2.0, 14.0, 2.5, 14.0),
		Block.box(2.0, 0.0, 2.0, 14.0, 5.0, 14.0),
		Block.box(2.0, 0.0, 2.0, 14.0, 7.5, 14.0),
		Block.box(2.0, 0.0, 2.0, 14.0, 10.0, 14.0)
	};

	public FoldingChairBlock(Properties properties) {
		super(properties);
		this.registerDefaultState(
			this.stateDefinition.any()
				.setValue(FACING, Direction.NORTH)
				.setValue(OPEN, false)
				.setValue(PILE_COUNT, 1)
		);
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(FACING, OPEN, PILE_COUNT);
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		if (state.getValue(OPEN)) {
			return switch (state.getValue(FACING)) {
				case SOUTH -> OPEN_SOUTH;
				case WEST -> OPEN_WEST;
				case EAST -> OPEN_EAST;
				default -> OPEN_NORTH;
			};
		}
		return PILE_SHAPES[state.getValue(PILE_COUNT) - 1];
	}

	@Override
	protected BlockState rotate(BlockState state, Rotation rotation) {
		return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
	}

	@Override
	protected BlockState mirror(BlockState state, Mirror mirror) {
		return state.rotate(mirror.getRotation(state.getValue(FACING)));
	}

	@Override
	protected InteractionResult useItemOn(
		ItemStack stack,
		BlockState state,
		Level level,
		BlockPos pos,
		Player player,
		InteractionHand hand,
		BlockHitResult hitResult
	) {
		if (!state.getValue(OPEN)
			&& stack.is(ModBlocks.FOLDING_CHAIR.asItem())
			&& !FoldingItemHelper.isOpen(stack)
			&& !FoldingItemHelper.isLookingUp(player)
			&& state.getValue(PILE_COUNT) < 4) {
			if (!level.isClientSide()) {
				level.setBlock(pos, state.setValue(PILE_COUNT, state.getValue(PILE_COUNT) + 1), Block.UPDATE_ALL);
				if (!player.getAbilities().instabuild) {
					stack.shrink(1);
				}
				level.playSound(null, pos, SoundEvents.METAL_PLACE, SoundSource.BLOCKS, 0.8F, 1.1F);
			}
			return InteractionResult.SUCCESS;
		}
		return super.useItemOn(stack, state, level, pos, player, hand, hitResult);
	}

	@Override
	protected InteractionResult useWithoutItem(
		BlockState state,
		Level level,
		BlockPos pos,
		Player player,
		BlockHitResult hitResult
	) {
		if (level.isClientSide()) {
			return InteractionResult.SUCCESS;
		}

		if (!state.getValue(OPEN)) {
			// Pick up 1 chair from the folded pile
			int count = state.getValue(PILE_COUNT);
			if (count <= 1) {
				level.removeBlock(pos, false);
			} else {
				level.setBlock(pos, state.setValue(PILE_COUNT, count - 1), Block.UPDATE_ALL);
			}
			FoldingItemHelper.giveFoldedItem(player, ModBlocks.FOLDING_CHAIR.asItem());
			level.playSound(null, pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 0.6F, 1.2F);
			return InteractionResult.SUCCESS;
		}

		// Open chair: look at backrest (upper half) to pick up, or look at seat (lower half) to sit
		double localY = hitResult.getLocation().y - pos.getY();
		if (localY > 0.52) {
			level.removeBlock(pos, false);
			FoldingItemHelper.giveFoldedItem(player, ModBlocks.FOLDING_CHAIR.asItem());
			level.playSound(null, pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 0.6F, 1.2F);
			return InteractionResult.SUCCESS;
		}

		// Sit on the chair
		List<SeatEntity> existing = level.getEntitiesOfClass(SeatEntity.class, new AABB(pos));
		for (SeatEntity old : existing) {
			if (old.getPassengers().isEmpty()) {
				old.discard();
			} else {
				return InteractionResult.SUCCESS;
			}
		}
		SeatEntity seat = new SeatEntity(ModEntities.SEAT, level);
		seat.setPos(pos.getX() + 0.5, pos.getY() + 0.42, pos.getZ() + 0.5);
		seat.setYRot(state.getValue(FACING).toYRot());
		level.addFreshEntity(seat);
		player.startRiding(seat, true, true);
		return InteractionResult.SUCCESS;
	}
}
