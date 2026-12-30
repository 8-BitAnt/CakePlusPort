
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.cakeplus.init;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.Registry;

import net.mcreator.cakeplus.item.VanillaFrostingItem;
import net.mcreator.cakeplus.item.StrawberryFrostingItem;
import net.mcreator.cakeplus.item.ChocolateFrostingItem;
import net.mcreator.cakeplus.CakeplusMod;

public class CakeplusModItems {
	public static Item CREEPER_CAKE;
	public static Item CAKE_TOWER;
	public static Item CHOCOLATE_CAKE;
	public static Item STRAWBERRY_CAKE;
	public static Item CHOCOLATE_FROSTING;
	public static Item STRAWBERRY_FROSTING;
	public static Item VANILLA_FROSTING;
	public static Item CHOCOLATE_CAKE_1_B;
	public static Item CHOCOLATE_CAKE_2_B;
	public static Item CHOCOLATE_CAKE_3_B;
	public static Item CHOCOLATE_CAKE_4_B;
	public static Item CHOCOLATE_CAKE_5_B;
	public static Item CHOCOLATE_CAKE_6_B;
	public static Item STRAWBERRY_CAKE_1_B;
	public static Item STRAWBERRY_CAKE_2_B;
	public static Item STRAWBERRY_CAKE_3_B;
	public static Item STRAWBERRY_CAKE_4_B;
	public static Item STRAWBERRY_CAKE_5_B;
	public static Item STRAWBERRY_CAKE_6_B;
	public static Item CAKE_TOWER_1_B;
	public static Item CAKE_TOWER_2_B;
	public static Item CAKE_TOWER_3_B;

	public static void load() {
		CREEPER_CAKE = Registry.register(Registry.ITEM, new ResourceLocation(CakeplusMod.MODID, "creeper_cake"),
				new BlockItem(CakeplusModBlocks.CREEPER_CAKE, new Item.Properties().tab(CakeplusModTabs.TAB_CAKE_PLUS)));
		CAKE_TOWER = Registry.register(Registry.ITEM, new ResourceLocation(CakeplusMod.MODID, "cake_tower"),
				new BlockItem(CakeplusModBlocks.CAKE_TOWER, new Item.Properties().tab(CakeplusModTabs.TAB_CAKE_PLUS)));
		CHOCOLATE_CAKE = Registry.register(Registry.ITEM, new ResourceLocation(CakeplusMod.MODID, "chocolate_cake"),
				new BlockItem(CakeplusModBlocks.CHOCOLATE_CAKE, new Item.Properties().tab(CakeplusModTabs.TAB_CAKE_PLUS)));
		STRAWBERRY_CAKE = Registry.register(Registry.ITEM, new ResourceLocation(CakeplusMod.MODID, "strawberry_cake"),
				new BlockItem(CakeplusModBlocks.STRAWBERRY_CAKE, new Item.Properties().tab(CakeplusModTabs.TAB_CAKE_PLUS)));
		CHOCOLATE_FROSTING = Registry.register(Registry.ITEM, new ResourceLocation(CakeplusMod.MODID, "chocolate_frosting"),
				new ChocolateFrostingItem());
		STRAWBERRY_FROSTING = Registry.register(Registry.ITEM, new ResourceLocation(CakeplusMod.MODID, "strawberry_frosting"),
				new StrawberryFrostingItem());
		VANILLA_FROSTING = Registry.register(Registry.ITEM, new ResourceLocation(CakeplusMod.MODID, "vanilla_frosting"), new VanillaFrostingItem());
		CHOCOLATE_CAKE_1_B = Registry.register(Registry.ITEM, new ResourceLocation(CakeplusMod.MODID, "chocolate_cake_1_b"),
				new BlockItem(CakeplusModBlocks.CHOCOLATE_CAKE_1_B, new Item.Properties().tab(null)));
		CHOCOLATE_CAKE_2_B = Registry.register(Registry.ITEM, new ResourceLocation(CakeplusMod.MODID, "chocolate_cake_2_b"),
				new BlockItem(CakeplusModBlocks.CHOCOLATE_CAKE_2_B, new Item.Properties().tab(null)));
		CHOCOLATE_CAKE_3_B = Registry.register(Registry.ITEM, new ResourceLocation(CakeplusMod.MODID, "chocolate_cake_3_b"),
				new BlockItem(CakeplusModBlocks.CHOCOLATE_CAKE_3_B, new Item.Properties().tab(null)));
		CHOCOLATE_CAKE_4_B = Registry.register(Registry.ITEM, new ResourceLocation(CakeplusMod.MODID, "chocolate_cake_4_b"),
				new BlockItem(CakeplusModBlocks.CHOCOLATE_CAKE_4_B, new Item.Properties().tab(null)));
		CHOCOLATE_CAKE_5_B = Registry.register(Registry.ITEM, new ResourceLocation(CakeplusMod.MODID, "chocolate_cake_5_b"),
				new BlockItem(CakeplusModBlocks.CHOCOLATE_CAKE_5_B, new Item.Properties().tab(null)));
		CHOCOLATE_CAKE_6_B = Registry.register(Registry.ITEM, new ResourceLocation(CakeplusMod.MODID, "chocolate_cake_6_b"),
				new BlockItem(CakeplusModBlocks.CHOCOLATE_CAKE_6_B, new Item.Properties().tab(null)));
		STRAWBERRY_CAKE_1_B = Registry.register(Registry.ITEM, new ResourceLocation(CakeplusMod.MODID, "strawberry_cake_1_b"),
				new BlockItem(CakeplusModBlocks.STRAWBERRY_CAKE_1_B, new Item.Properties().tab(null)));
		STRAWBERRY_CAKE_2_B = Registry.register(Registry.ITEM, new ResourceLocation(CakeplusMod.MODID, "strawberry_cake_2_b"),
				new BlockItem(CakeplusModBlocks.STRAWBERRY_CAKE_2_B, new Item.Properties().tab(null)));
		STRAWBERRY_CAKE_3_B = Registry.register(Registry.ITEM, new ResourceLocation(CakeplusMod.MODID, "strawberry_cake_3_b"),
				new BlockItem(CakeplusModBlocks.STRAWBERRY_CAKE_3_B, new Item.Properties().tab(null)));
		STRAWBERRY_CAKE_4_B = Registry.register(Registry.ITEM, new ResourceLocation(CakeplusMod.MODID, "strawberry_cake_4_b"),
				new BlockItem(CakeplusModBlocks.STRAWBERRY_CAKE_4_B, new Item.Properties().tab(null)));
		STRAWBERRY_CAKE_5_B = Registry.register(Registry.ITEM, new ResourceLocation(CakeplusMod.MODID, "strawberry_cake_5_b"),
				new BlockItem(CakeplusModBlocks.STRAWBERRY_CAKE_5_B, new Item.Properties().tab(null)));
		STRAWBERRY_CAKE_6_B = Registry.register(Registry.ITEM, new ResourceLocation(CakeplusMod.MODID, "strawberry_cake_6_b"),
				new BlockItem(CakeplusModBlocks.STRAWBERRY_CAKE_6_B, new Item.Properties().tab(null)));
		CAKE_TOWER_1_B = Registry.register(Registry.ITEM, new ResourceLocation(CakeplusMod.MODID, "cake_tower_1_b"),
				new BlockItem(CakeplusModBlocks.CAKE_TOWER_1_B, new Item.Properties().tab(null)));
		CAKE_TOWER_2_B = Registry.register(Registry.ITEM, new ResourceLocation(CakeplusMod.MODID, "cake_tower_2_b"),
				new BlockItem(CakeplusModBlocks.CAKE_TOWER_2_B, new Item.Properties().tab(null)));
		CAKE_TOWER_3_B = Registry.register(Registry.ITEM, new ResourceLocation(CakeplusMod.MODID, "cake_tower_3_b"),
				new BlockItem(CakeplusModBlocks.CAKE_TOWER_3_B, new Item.Properties().tab(null)));
	}
}
