package dev.cakeplus;

import dev.cakeplus.registry.ModBlocks;
import dev.cakeplus.registry.ModItems;
import dev.cakeplus.registry.ModPaintings;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(CakePlus.MOD_ID)
public final class CakePlus {
    public static final String MOD_ID = "cakeplus";

    public CakePlus() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModBlocks.BLOCKS.register(modEventBus);
        ModBlocks.ITEMS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModItems.CREATIVE_TABS.register(modEventBus);
        ModPaintings.PAINTINGS.register(modEventBus);
        modEventBus.addListener(ModBlocks::onCommonSetup);
    }
}
