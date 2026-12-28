package dev.cakeplus.client;

import dev.cakeplus.CakePlus;
import dev.cakeplus.registry.ModBlocks;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@EventBusSubscriber(modid = CakePlus.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class CakePlusClient {
    private CakePlusClient() {}

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> ModBlocks.BLOCKS.getEntries().forEach(
            block -> ItemBlockRenderTypes.setRenderLayer(block.get(), RenderType.cutout())
        ));
    }
}
