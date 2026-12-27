package dev.cakeplus.block;

import dev.cakeplus.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public final class BiteCakeBlock extends CakeBlock {
    private final int nutrition;
    private final int towerHeight;
    private final VoxelShape baseShape;
    private BiteCakeBlock nextStage;

    public BiteCakeBlock(Properties properties, int nutrition, int bites, int height, boolean tall) {
        super(properties, bites, height, tall);
        this.nutrition = nutrition;
        towerHeight = height;
        VoxelShape bottom = Block.box(1, 0, 1, 15, 8, 15);
        VoxelShape middle = Block.box(2, 8, 2, 14, 15, 14);
        VoxelShape shoulder = Block.box(3, 15, 3, 13, 16, 13);
        baseShape = height == 8 ? bottom : height == 15 ? Shapes.or(bottom, middle)
            : Shapes.or(bottom, middle, shoulder);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockPos above = context.getClickedPos().above();
        if (towerHeight > 16 && (context.getLevel().isOutsideBuildHeight(above)
            || !context.getLevel().isEmptyBlock(above))) {
            return null;
        }
        return super.getStateForPlacement(context);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return baseShape;
    }

    @Override
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState old, boolean moving) {
        if (level.isClientSide || old.is(this)) return;
        BlockPos above = pos.above();
        BlockState top = level.getBlockState(above);
        if (towerHeight > 16 && (top.isAir() || top.is(ModBlocks.TOWER_TOP.get()))) {
            level.setBlockAndUpdate(above, ModBlocks.TOWER_TOP.get().defaultBlockState()
                .setValue(TowerTopBlock.FULL, towerHeight == 26));
        } else if (top.is(ModBlocks.TOWER_TOP.get())) {
            level.removeBlock(above, false);
        }
    }

    public void setNextStage(BiteCakeBlock nextStage) {
        this.nextStage = nextStage;
    }

    @Override
    public InteractionResult use(
        BlockState state,
        Level level,
        BlockPos pos,
        Player player,
        InteractionHand hand,
        BlockHitResult hit
    ) {
        if (!player.canEat(false)) {
            return InteractionResult.PASS;
        }

        if (!level.isClientSide) {
            player.getFoodData().setFoodLevel(Math.min(20, player.getFoodData().getFoodLevel() + nutrition));

            if (nextStage == null) {
                level.removeBlock(pos, false);
            } else {
                BlockState nextState = nextStage.defaultBlockState().setValue(FACING, state.getValue(FACING));
                level.setBlock(pos, nextState, Block.UPDATE_ALL);
            }
        }

        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
