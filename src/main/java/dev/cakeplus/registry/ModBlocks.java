package dev.cakeplus.registry;

import dev.cakeplus.CakePlus;
import dev.cakeplus.block.BiteCakeBlock;
import dev.cakeplus.block.CreeperCakeBlock;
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

    public static final RegistryObject<Block> CREEPER_CAKE = registerBlock(
        "creeper_cake",
        () -> new CreeperCakeBlock(cakeProperties())
    );

    public static final RegistryObject<BiteCakeBlock> CAKE_TOWER = registerCake("cake_tower", 6, 0, 26, true);
    public static final RegistryObject<BiteCakeBlock> CHOCOLATE_CAKE = registerCake("chocolate_cake", 2, 0, 8, false);
    public static final RegistryObject<BiteCakeBlock> STRAWBERRY_CAKE = registerCake("strawberry_cake", 2, 0, 8, false);

    public static final RegistryObject<BiteCakeBlock> CHOCOLATE_CAKE_1_B = registerCake("chocolate_cake_1_b", 2, 1, 8, false);
    public static final RegistryObject<BiteCakeBlock> CHOCOLATE_CAKE_2_B = registerCake("chocolate_cake_2_b", 2, 2, 8, false);
    public static final RegistryObject<BiteCakeBlock> CHOCOLATE_CAKE_3_B = registerCake("chocolate_cake_3_b", 2, 3, 8, false);
    public static final RegistryObject<BiteCakeBlock> CHOCOLATE_CAKE_4_B = registerCake("chocolate_cake_4_b", 2, 4, 8, false);
    public static final RegistryObject<BiteCakeBlock> CHOCOLATE_CAKE_5_B = registerCake("chocolate_cake_5_b", 2, 5, 8, false);
    public static final RegistryObject<BiteCakeBlock> CHOCOLATE_CAKE_6_B = registerCake("chocolate_cake_6_b", 2, 6, 8, false);

    public static final RegistryObject<BiteCakeBlock> STRAWBERRY_CAKE_1_B = registerCake("strawberry_cake_1_b", 2, 1, 8, false);
    public static final RegistryObject<BiteCakeBlock> STRAWBERRY_CAKE_2_B = registerCake("strawberry_cake_2_b", 2, 2, 8, false);
    public static final RegistryObject<BiteCakeBlock> STRAWBERRY_CAKE_3_B = registerCake("strawberry_cake_3_b", 2, 3, 8, false);
    public static final RegistryObject<BiteCakeBlock> STRAWBERRY_CAKE_4_B = registerCake("strawberry_cake_4_b", 2, 4, 8, false);
    public static final RegistryObject<BiteCakeBlock> STRAWBERRY_CAKE_5_B = registerCake("strawberry_cake_5_b", 2, 5, 8, false);
    public static final RegistryObject<BiteCakeBlock> STRAWBERRY_CAKE_6_B = registerCake("strawberry_cake_6_b", 2, 6, 8, false);

    public static final RegistryObject<BiteCakeBlock> CAKE_TOWER_1_B = registerCake("cake_tower_1_b", 6, 0, 21, true);
    public static final RegistryObject<BiteCakeBlock> CAKE_TOWER_2_B = registerCake("cake_tower_2_b", 6, 0, 15, true);
    public static final RegistryObject<BiteCakeBlock> CAKE_TOWER_3_B = registerCake("cake_tower_3_b", 6, 0, 8, true);

    private ModBlocks() {}

    public static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            connectStages(
                CHOCOLATE_CAKE,
                CHOCOLATE_CAKE_1_B,
                CHOCOLATE_CAKE_2_B,
                CHOCOLATE_CAKE_3_B,
                CHOCOLATE_CAKE_4_B,
                CHOCOLATE_CAKE_5_B,
                CHOCOLATE_CAKE_6_B
            );
            connectStages(
                STRAWBERRY_CAKE,
                STRAWBERRY_CAKE_1_B,
                STRAWBERRY_CAKE_2_B,
                STRAWBERRY_CAKE_3_B,
                STRAWBERRY_CAKE_4_B,
                STRAWBERRY_CAKE_5_B,
                STRAWBERRY_CAKE_6_B
            );
            connectStages(CAKE_TOWER, CAKE_TOWER_1_B, CAKE_TOWER_2_B, CAKE_TOWER_3_B);
        });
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
