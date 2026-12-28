package dev.cakeplus.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class CakeBlock extends Block {
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;

    private final int bites;
    private final double height;
    private final boolean tall;

    public CakeBlock(Properties properties) {
        this(properties, 0, 8, false);
    }

    public CakeBlock(Properties properties, int bites, int height, boolean tall) {
        super(properties);
        this.bites = bites;
        this.height = height / 16.0;
        this.tall = tall;
        registerDefaultState(defaultBlockState().setValue(FACING, Direction.NORTH));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        if (tall) {
            return Shapes.box(1.0 / 16.0, 0.0, 1.0 / 16.0, 15.0 / 16.0, height, 15.0 / 16.0);
        }

        double biteEdge = (1.0 + bites * 2.0) / 16.0;
        return switch (state.getValue(FACING)) {
            case NORTH -> Shapes.box(1.0 / 16.0, 0.0, biteEdge, 15.0 / 16.0, height, 15.0 / 16.0);
            case SOUTH -> Shapes.box(1.0 / 16.0, 0.0, 1.0 / 16.0, 15.0 / 16.0, height, 15.0 / 16.0 - bites * 2.0 / 16.0);
            case EAST -> Shapes.box(1.0 / 16.0, 0.0, 1.0 / 16.0, 15.0 / 16.0 - bites * 2.0 / 16.0, height, 15.0 / 16.0);
            case WEST -> Shapes.box(biteEdge, 0.0, 1.0 / 16.0, 15.0 / 16.0, height, 15.0 / 16.0);
            default -> Shapes.block();
        };
    }
}
