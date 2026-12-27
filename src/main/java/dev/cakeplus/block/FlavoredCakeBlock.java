package dev.cakeplus.block;

import net.minecraft.world.level.block.CakeBlock;

public final class FlavoredCakeBlock extends CakeBlock {
    public FlavoredCakeBlock(Properties properties, int bites) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(BITES, bites));
    }
}
