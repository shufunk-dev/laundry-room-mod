package com.laundryroom.block;

import com.laundryroom.block.entity.RadioBlockEntity;
import com.laundryroom.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class RadioBlock extends BaseEntityBlock {
	public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;
	public static final BooleanProperty POWERED = BlockStateProperties.POWERED;

	private static final VoxelShape SHAPE_NS = Block.box(2.0, 0.0, 4.0, 14.0, 9.0, 12.0);
	private static final VoxelShape SHAPE_EW = Block.box(4.0, 0.0, 2.0, 12.0, 9.0, 14.0);
	private static final VoxelShape SHAPE_SMART = Block.box(5.0, 0.0, 5.0, 11.0, 8.0, 11.0);

	private final boolean smartSpeaker;

	public RadioBlock(Properties properties, boolean smartSpeaker) {
		super(properties);
		this.smartSpeaker = smartSpeaker;
		this.registerDefaultState(
			this.stateDefinition.any()
				.setValue(FACING, Direction.NORTH)
				.setValue(POWERED, false)
		);
	}

	public boolean isSmartSpeaker() {
		return smartSpeaker;
	}

	@Override
	protected RenderShape getRenderShape(BlockState state) {
		return RenderShape.MODEL;
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		if (smartSpeaker) {
			return SHAPE_SMART;
		}
		Direction facing = state.getValue(FACING);
		return (facing == Direction.EAST || facing == Direction.WEST) ? SHAPE_EW : SHAPE_NS;
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(FACING, POWERED);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		return this.defaultBlockState()
			.setValue(FACING, context.getHorizontalDirection().getOpposite())
			.setValue(POWERED, false);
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
		return new RadioBlockEntity(pos, state);
	}

	@Override
	@Nullable
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
		Level level,
		BlockState state,
		BlockEntityType<T> blockEntityType
	) {
		if (level.isClientSide()) {
			return null;
		}
		return createTickerHelper(blockEntityType, ModBlockEntities.RADIO, RadioBlockEntity::serverTick);
	}

	@Override
	public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
		if (!state.getValue(POWERED)) {
			return;
		}
		if (random.nextInt(3) == 0) {
			level.addParticle(
				ParticleTypes.NOTE,
				pos.getX() + 0.5 + (random.nextDouble() - 0.5) * 0.3,
				pos.getY() + 0.65,
				pos.getZ() + 0.5 + (random.nextDouble() - 0.5) * 0.3,
				random.nextInt(24) / 24.0,
				0.0,
				0.0
			);
		}
	}

	@Override
	protected InteractionResult useWithoutItem(
		BlockState state,
		Level level,
		BlockPos pos,
		Player player,
		BlockHitResult hitResult
	) {
		if (!level.isClientSide() && level.getBlockEntity(pos) instanceof RadioBlockEntity radio) {
			if (player.isShiftKeyDown() && state.getValue(POWERED)) {
				radio.skipTrack(player);
			} else {
				radio.togglePower(player);
			}
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
		if (!level.isClientSide() && level.getBlockEntity(pos) instanceof RadioBlockEntity radio) {
			radio.stopCurrentSound();
		}
		return super.playerWillDestroy(level, pos, state, player);
	}
}
