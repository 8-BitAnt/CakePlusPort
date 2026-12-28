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
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
        DeferredRegister.createBlocks(CakePlus.MOD_ID);
    public static final DeferredRegister.Items ITEMS =
        DeferredRegister.createItems(CakePlus.MOD_ID);

    public static final DeferredBlock<TowerTopBlock> TOWER_TOP = BLOCKS.register(
        "tower_top", () -> new TowerTopBlock(Block.Properties.ofFullCopy(Blocks.CAKE).noLootTable())
    );

    public static final DeferredBlock<Block> CREEPER_CAKE = registerBlock(
        "creeper_cake",
        () -> new CreeperCakeBlock(cakeProperties())
    );

    public static final DeferredBlock<BiteCakeBlock> CAKE_TOWER = registerCake("cake_tower", 6, 0, 26, true);
    public static final DeferredBlock<FlavoredCakeBlock> CHOCOLATE_CAKE = registerFlavor("chocolate_cake", 0);
    public static final DeferredBlock<FlavoredCakeBlock> STRAWBERRY_CAKE = registerFlavor("strawberry_cake", 0);

    public static final DeferredBlock<FlavoredCakeBlock> CHOCOLATE_CAKE_1_B = registerFlavor("chocolate_cake_1_b", 1);
    public static final DeferredBlock<FlavoredCakeBlock> CHOCOLATE_CAKE_2_B = registerFlavor("chocolate_cake_2_b", 2);
    public static final DeferredBlock<FlavoredCakeBlock> CHOCOLATE_CAKE_3_B = registerFlavor("chocolate_cake_3_b", 3);
    public static final DeferredBlock<FlavoredCakeBlock> CHOCOLATE_CAKE_4_B = registerFlavor("chocolate_cake_4_b", 4);
    public static final DeferredBlock<FlavoredCakeBlock> CHOCOLATE_CAKE_5_B = registerFlavor("chocolate_cake_5_b", 5);
    public static final DeferredBlock<FlavoredCakeBlock> CHOCOLATE_CAKE_6_B = registerFlavor("chocolate_cake_6_b", 6);

    public static final DeferredBlock<FlavoredCakeBlock> STRAWBERRY_CAKE_1_B = registerFlavor("strawberry_cake_1_b", 1);
    public static final DeferredBlock<FlavoredCakeBlock> STRAWBERRY_CAKE_2_B = registerFlavor("strawberry_cake_2_b", 2);
    public static final DeferredBlock<FlavoredCakeBlock> STRAWBERRY_CAKE_3_B = registerFlavor("strawberry_cake_3_b", 3);
    public static final DeferredBlock<FlavoredCakeBlock> STRAWBERRY_CAKE_4_B = registerFlavor("strawberry_cake_4_b", 4);
    public static final DeferredBlock<FlavoredCakeBlock> STRAWBERRY_CAKE_5_B = registerFlavor("strawberry_cake_5_b", 5);
    public static final DeferredBlock<FlavoredCakeBlock> STRAWBERRY_CAKE_6_B = registerFlavor("strawberry_cake_6_b", 6);

    public static final DeferredBlock<BiteCakeBlock> CAKE_TOWER_1_B = registerCake("cake_tower_1_b", 6, 0, 21, true);
    public static final DeferredBlock<BiteCakeBlock> CAKE_TOWER_2_B = registerCake("cake_tower_2_b", 6, 0, 15, true);
    public static final DeferredBlock<BiteCakeBlock> CAKE_TOWER_3_B = registerCake("cake_tower_3_b", 6, 0, 8, true);

    private ModBlocks() {}

    public static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            connectStages(CAKE_TOWER, CAKE_TOWER_1_B, CAKE_TOWER_2_B, CAKE_TOWER_3_B);
        });
    }

    private static DeferredBlock<FlavoredCakeBlock> registerFlavor(String name, int bites) {
        return registerBlock(name, () -> new FlavoredCakeBlock(Block.Properties.ofFullCopy(Blocks.CAKE), bites));
    }

    private static DeferredBlock<BiteCakeBlock> registerCake(String name, int nutrition, int bites, int height, boolean tall) {
        return registerBlock(name, () -> new BiteCakeBlock(cakeProperties(), nutrition, bites, height, tall));
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> factory) {
        DeferredBlock<T> block = BLOCKS.register(name, factory);
        ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        return block;
    }

    private static Block.Properties cakeProperties() {
        return Block.Properties.ofFullCopy(Blocks.CAKE).strength(3.0F);
    }

    @SafeVarargs
    private static void connectStages(DeferredBlock<BiteCakeBlock>... stages) {
        for (int index = 0; index < stages.length - 1; index++) {
            BiteCakeBlock current = stages[index].get();
            BiteCakeBlock next = stages[index + 1].get();
            current.setNextStage(next);
        }
    }
}
