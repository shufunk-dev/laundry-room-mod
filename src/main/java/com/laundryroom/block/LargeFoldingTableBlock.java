package com.laundryroom.block;

import com.laundryroom.block.entity.FoldingTableBlockEntity;
import com.laundryroom.item.FoldingItemHelper;
import com.laundryroom.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class LargeFoldingTableBlock extends BaseEntityBlock {
	public enum TablePart implements StringRepresentable {
		SINGLE("single"),
		LEFT("left"),
		RIGHT("right");

		private final String name;

		TablePart(String name) {
			this.name = name;
		}

		@Override
		public String getSerializedName() {
			return this.name;
		}
	}

	public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;
	public static final BooleanProperty OPEN = BooleanProperty.create("open");
	public static final IntegerProperty PILE_COUNT = IntegerProperty.create("count", 1, 4);
	public static final EnumProperty<TablePart> PART = EnumProperty.create("part", TablePart.class);

	private static final VoxelShape OPEN_SHAPE = Block.box(0.0, 0.0, 0.0, 16.0, 13.0, 16.0);
	private static final VoxelShape[] PILE_SHAPES = new VoxelShape[] {
		Block.box(1.0, 0.0, 1.0, 15.0, 2.5, 15.0),
		Block.box(1.0, 0.0, 1.0, 15.0, 5.0, 15.0),
		Block.box(1.0, 0.0, 1.0, 15.0, 7.5, 15.0),
		Block.box(1.0, 0.0, 1.0, 15.0, 10.0, 15.0)
	};

	public LargeFoldingTableBlock(Properties properties) {
		super(properties);
		this.registerDefaultState(
			this.stateDefinition.any()
				.setValue(FACING, Direction.NORTH)
				.setValue(OPEN, false)
				.setValue(PILE_COUNT, 1)
				.setValue(PART, TablePart.SINGLE)
		);
	}

	@Override
	protected RenderShape getRenderShape(BlockState state) {
		return RenderShape.MODEL;
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		if (state.getValue(OPEN)) {
			return OPEN_SHAPE;
		}
		return PILE_SHAPES[state.getValue(PILE_COUNT) - 1];
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(FACING, OPEN, PILE_COUNT, PART);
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
	@Nullable
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return (state.getValue(OPEN) && state.getValue(PART) == TablePart.LEFT)
			? new FoldingTableBlockEntity(pos, state)
			: null;
	}

	private static BlockPos getPartnerPos(BlockPos pos, BlockState state) {
		Direction facing = state.getValue(FACING);
		return state.getValue(PART) == TablePart.LEFT
			? pos.relative(facing.getClockWise())
			: pos.relative(facing.getCounterClockWise());
	}

	private static BlockPos getMasterPos(BlockPos pos, BlockState state) {
		return state.getValue(PART) == TablePart.RIGHT
			? pos.relative(state.getValue(FACING).getCounterClockWise())
			: pos;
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
			&& stack.is(ModBlocks.LARGE_FOLDING_TABLE.asItem())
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
			int count = state.getValue(PILE_COUNT);
			if (count <= 1) {
				level.removeBlock(pos, false);
			} else {
				level.setBlock(pos, state.setValue(PILE_COUNT, count - 1), Block.UPDATE_ALL);
			}
			FoldingItemHelper.giveFoldedItem(player, ModBlocks.LARGE_FOLDING_TABLE.asItem());
			level.playSound(null, pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 0.6F, 1.2F);
			return InteractionResult.SUCCESS;
		}

		BlockPos masterPos = getMasterPos(pos, state);
		if (player.isShiftKeyDown()) {
			if (level.getBlockEntity(masterPos) instanceof FoldingTableBlockEntity table) {
				player.openMenu(table);
			}
			return InteractionResult.SUCCESS;
		}

		// Pick up the 2x1 table from any side, dropping any items on it
		if (level.getBlockEntity(masterPos) instanceof FoldingTableBlockEntity table) {
			Containers.dropContents(level, masterPos, table);
		}
		BlockPos partnerPos = getPartnerPos(pos, state);
		level.removeBlock(pos, false);
		if (level.getBlockState(partnerPos).is(this)) {
			level.removeBlock(partnerPos, false);
		}
		FoldingItemHelper.giveFoldedItem(player, ModBlocks.LARGE_FOLDING_TABLE.asItem());
		level.playSound(null, pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 0.6F, 1.2F);
		return InteractionResult.SUCCESS;
	}

	@Override
	protected void affectNeighborsAfterRemoval(BlockState state, ServerLevel level, BlockPos pos, boolean movedByPiston) {
		Containers.updateNeighboursAfterDestroy(state, level, pos);
		super.affectNeighborsAfterRemoval(state, level, pos, movedByPiston);
	}

	@Override
	public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
		if (!level.isClientSide() && state.getValue(OPEN)) {
			BlockPos masterPos = getMasterPos(pos, state);
			if (level.getBlockEntity(masterPos) instanceof FoldingTableBlockEntity table) {
				Containers.dropContents(level, masterPos, table);
			}
			BlockPos partnerPos = getPartnerPos(pos, state);
			if (level.getBlockState(partnerPos).is(this)) {
				level.removeBlock(partnerPos, false);
			}
		}
		return super.playerWillDestroy(level, pos, state, player);
	}
}
