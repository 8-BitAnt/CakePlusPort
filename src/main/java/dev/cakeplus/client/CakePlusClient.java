package dev.cakeplus.client;

import dev.cakeplus.CakePlus;
import dev.cakeplus.registry.ModBlocks;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = CakePlus.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class CakePlusClient {
    private CakePlusClient() {}

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> ModBlocks.BLOCKS.getEntries().forEach(
            block -> ItemBlockRenderTypes.setRenderLayer(block.get(), RenderType.cutout())
        ));
    }
}
