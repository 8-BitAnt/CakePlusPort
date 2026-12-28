package dev.cakeplus.block;

import dev.cakeplus.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class TowerTopBlock extends Block {
    static final BooleanProperty FULL = BooleanProperty.create("full");
    private static final VoxelShape LOWER = box(3, 0, 3, 13, 5, 13);
    private static final VoxelShape BOTH = Shapes.or(LOWER, box(4, 5, 4, 12, 10, 12));

    public TowerTopBlock(Properties properties) {
        super(properties);
    }

    @Override
    public String getDescriptionId() {
        return ModBlocks.CAKE_TOWER.get().getDescriptionId();
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        BlockState base = level.getBlockState(pos.below());
        return base.getBlock() instanceof BiteCakeBlock
            ? base.getBlock().getCloneItemStack(level, pos.below(), base)
            : new ItemStack(ModBlocks.CAKE_TOWER.get());
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FULL);
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.INVISIBLE;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return state.getValue(FULL) ? BOTH : LOWER;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
                                               BlockHitResult hit) {
        BlockPos base = pos.below();
        BlockState cake = level.getBlockState(base);
        return cake.getBlock() instanceof BiteCakeBlock
            ? cake.useWithoutItem(level, player, hit.withPosition(base)) : InteractionResult.PASS;
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighbor,
                                     LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        return direction == Direction.DOWN && !(neighbor.getBlock() instanceof BiteCakeBlock)
            ? Blocks.AIR.defaultBlockState() : state;
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (!level.isClientSide && level.getBlockState(pos.below()).getBlock() instanceof BiteCakeBlock) {
            level.destroyBlock(pos.below(), !player.isCreative(), player);
        }
        return super.playerWillDestroy(level, pos, state, player);
    }
}
