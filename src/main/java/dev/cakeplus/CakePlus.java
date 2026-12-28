package dev.cakeplus;

import dev.cakeplus.registry.ModBlocks;
import dev.cakeplus.registry.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(CakePlus.MOD_ID)
public final class CakePlus {
    public static final String MOD_ID = "cakeplus";

    public CakePlus(IEventBus modEventBus) {
        ModBlocks.BLOCKS.register(modEventBus);
        ModBlocks.ITEMS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModItems.CREATIVE_TABS.register(modEventBus);
        modEventBus.addListener(ModBlocks::onCommonSetup);
    }
}
