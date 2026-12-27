package dev.cakeplus.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public final class BiteCakeBlock extends CakeBlock {
    private final int nutrition;
    private BiteCakeBlock nextStage;

    public BiteCakeBlock(Properties properties, int nutrition, int bites, int height, boolean tall) {
        super(properties, bites, height, tall);
        this.nutrition = nutrition;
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
        if (player.getFoodData().getFoodLevel() >= 20) {
            return InteractionResult.PASS;
        }

        if (!level.isClientSide) {
            int foodLevel = player.getFoodData().getFoodLevel();
            player.getFoodData().eat(nutrition, 0.1F);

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
