package dev.cakeplus.registry;

import dev.cakeplus.CakePlus;
import dev.cakeplus.block.BiteCakeBlock;
import dev.cakeplus.block.TowerTopBlock;
import dev.cakeplus.block.CreeperCakeBlock;
import dev.cakeplus.block.FlavoredCakeBlock;
import java.util.function.Supplier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
        DeferredRegister.create(ForgeRegistries.BLOCKS, CakePlus.MOD_ID);
    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(ForgeRegistries.ITEMS, CakePlus.MOD_ID);

    public static final RegistryObject<TowerTopBlock> TOWER_TOP = BLOCKS.register(
        "tower_top", () -> new TowerTopBlock(Block.Properties.copy(Blocks.CAKE).noLootTable())
    );

    public static final RegistryObject<Block> CREEPER_CAKE = registerBlock(
        "creeper_cake",
        () -> new CreeperCakeBlock(cakeProperties())
    );

    public static final RegistryObject<BiteCakeBlock> CAKE_TOWER = registerCake("cake_tower", 6, 0, 26, true);
    public static final RegistryObject<FlavoredCakeBlock> CHOCOLATE_CAKE = registerFlavor("chocolate_cake", 0);
    public static final RegistryObject<FlavoredCakeBlock> STRAWBERRY_CAKE = registerFlavor("strawberry_cake", 0);

    public static final RegistryObject<FlavoredCakeBlock> CHOCOLATE_CAKE_1_B = registerFlavor("chocolate_cake_1_b", 1);
    public static final RegistryObject<FlavoredCakeBlock> CHOCOLATE_CAKE_2_B = registerFlavor("chocolate_cake_2_b", 2);
    public static final RegistryObject<FlavoredCakeBlock> CHOCOLATE_CAKE_3_B = registerFlavor("chocolate_cake_3_b", 3);
    public static final RegistryObject<FlavoredCakeBlock> CHOCOLATE_CAKE_4_B = registerFlavor("chocolate_cake_4_b", 4);
    public static final RegistryObject<FlavoredCakeBlock> CHOCOLATE_CAKE_5_B = registerFlavor("chocolate_cake_5_b", 5);
    public static final RegistryObject<FlavoredCakeBlock> CHOCOLATE_CAKE_6_B = registerFlavor("chocolate_cake_6_b", 6);

    public static final RegistryObject<FlavoredCakeBlock> STRAWBERRY_CAKE_1_B = registerFlavor("strawberry_cake_1_b", 1);
    public static final RegistryObject<FlavoredCakeBlock> STRAWBERRY_CAKE_2_B = registerFlavor("strawberry_cake_2_b", 2);
    public static final RegistryObject<FlavoredCakeBlock> STRAWBERRY_CAKE_3_B = registerFlavor("strawberry_cake_3_b", 3);
    public static final RegistryObject<FlavoredCakeBlock> STRAWBERRY_CAKE_4_B = registerFlavor("strawberry_cake_4_b", 4);
    public static final RegistryObject<FlavoredCakeBlock> STRAWBERRY_CAKE_5_B = registerFlavor("strawberry_cake_5_b", 5);
    public static final RegistryObject<FlavoredCakeBlock> STRAWBERRY_CAKE_6_B = registerFlavor("strawberry_cake_6_b", 6);

    public static final RegistryObject<BiteCakeBlock> CAKE_TOWER_1_B = registerCake("cake_tower_1_b", 6, 0, 21, true);
    public static final RegistryObject<BiteCakeBlock> CAKE_TOWER_2_B = registerCake("cake_tower_2_b", 6, 0, 15, true);
    public static final RegistryObject<BiteCakeBlock> CAKE_TOWER_3_B = registerCake("cake_tower_3_b", 6, 0, 8, true);

    private ModBlocks() {}

    public static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            connectStages(CAKE_TOWER, CAKE_TOWER_1_B, CAKE_TOWER_2_B, CAKE_TOWER_3_B);
        });
    }

    private static RegistryObject<FlavoredCakeBlock> registerFlavor(String name, int bites) {
        return registerBlock(name, () -> new FlavoredCakeBlock(Block.Properties.copy(Blocks.CAKE), bites));
    }

    private static RegistryObject<BiteCakeBlock> registerCake(String name, int nutrition, int bites, int height, boolean tall) {
        return registerBlock(name, () -> new BiteCakeBlock(cakeProperties(), nutrition, bites, height, tall));
    }

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> factory) {
        RegistryObject<T> block = BLOCKS.register(name, factory);
        ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        return block;
    }

    private static Block.Properties cakeProperties() {
        return Block.Properties.copy(Blocks.CAKE).strength(3.0F);
    }

    @SafeVarargs
    private static void connectStages(RegistryObject<BiteCakeBlock>... stages) {
        for (int index = 0; index < stages.length - 1; index++) {
            BiteCakeBlock current = stages[index].get();
            BiteCakeBlock next = stages[index + 1].get();
            current.setNextStage(next);
        }
    }
}
