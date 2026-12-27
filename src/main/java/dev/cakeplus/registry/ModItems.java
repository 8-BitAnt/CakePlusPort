package dev.cakeplus.registry;

import dev.cakeplus.CakePlus;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(ForgeRegistries.ITEMS, CakePlus.MOD_ID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
        DeferredRegister.create(net.minecraft.core.registries.Registries.CREATIVE_MODE_TAB, CakePlus.MOD_ID);

    public static final RegistryObject<Item> CHOCOLATE_FROSTING = registerItem("chocolate_frosting");
    public static final RegistryObject<Item> STRAWBERRY_FROSTING = registerItem("strawberry_frosting");
    public static final RegistryObject<Item> VANILLA_FROSTING = registerItem("vanilla_frosting");

    public static final RegistryObject<CreativeModeTab> CAKE_PLUS_TAB = CREATIVE_TABS.register(
        "cake_plus",
        () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.cakeplus.cake_plus"))
            .icon(() -> new ItemStack(Blocks.CAKE))
            .displayItems((parameters, output) -> {
                output.accept(ModBlocks.CREEPER_CAKE.get());
                output.accept(ModBlocks.CAKE_TOWER.get());
                output.accept(ModBlocks.CHOCOLATE_CAKE.get());
                output.accept(ModBlocks.STRAWBERRY_CAKE.get());
                output.accept(CHOCOLATE_FROSTING.get());
                output.accept(STRAWBERRY_FROSTING.get());
                output.accept(VANILLA_FROSTING.get());
            })
            .build()
    );

    private ModItems() {}

    private static RegistryObject<Item> registerItem(String name) {
        return ITEMS.register(name, () -> new Item(new Item.Properties()));
    }
}
