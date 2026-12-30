
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.cakeplus.init;

import net.minecraft.world.level.block.Block;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.Registry;

import net.mcreator.cakeplus.block.StrawberryCakeBlock;
import net.mcreator.cakeplus.block.StrawberryCake6BBlock;
import net.mcreator.cakeplus.block.StrawberryCake5BBlock;
import net.mcreator.cakeplus.block.StrawberryCake4BBlock;
import net.mcreator.cakeplus.block.StrawberryCake3BBlock;
import net.mcreator.cakeplus.block.StrawberryCake2BBlock;
import net.mcreator.cakeplus.block.StrawberryCake1BBlock;
import net.mcreator.cakeplus.block.CreeperCakeBlock;
import net.mcreator.cakeplus.block.ChocolateCakeBlock;
import net.mcreator.cakeplus.block.ChocolateCake6BBlock;
import net.mcreator.cakeplus.block.ChocolateCake5BBlock;
import net.mcreator.cakeplus.block.ChocolateCake4BBlock;
import net.mcreator.cakeplus.block.ChocolateCake3BBlock;
import net.mcreator.cakeplus.block.ChocolateCake2BBlock;
import net.mcreator.cakeplus.block.ChocolateCake1BBlock;
import net.mcreator.cakeplus.block.CakeTowerBlock;
import net.mcreator.cakeplus.block.CakeTower3BBlock;
import net.mcreator.cakeplus.block.CakeTower2BBlock;
import net.mcreator.cakeplus.block.CakeTower1BBlock;
import net.mcreator.cakeplus.CakeplusMod;

public class CakeplusModBlocks {
	public static Block CREEPER_CAKE;
	public static Block CAKE_TOWER;
	public static Block CHOCOLATE_CAKE;
	public static Block STRAWBERRY_CAKE;
	public static Block CHOCOLATE_CAKE_1_B;
	public static Block CHOCOLATE_CAKE_2_B;
	public static Block CHOCOLATE_CAKE_3_B;
	public static Block CHOCOLATE_CAKE_4_B;
	public static Block CHOCOLATE_CAKE_5_B;
	public static Block CHOCOLATE_CAKE_6_B;
	public static Block STRAWBERRY_CAKE_1_B;
	public static Block STRAWBERRY_CAKE_2_B;
	public static Block STRAWBERRY_CAKE_3_B;
	public static Block STRAWBERRY_CAKE_4_B;
	public static Block STRAWBERRY_CAKE_5_B;
	public static Block STRAWBERRY_CAKE_6_B;
	public static Block CAKE_TOWER_1_B;
	public static Block CAKE_TOWER_2_B;
	public static Block CAKE_TOWER_3_B;

	public static void load() {
		CREEPER_CAKE = Registry.register(Registry.BLOCK, new ResourceLocation(CakeplusMod.MODID, "creeper_cake"), new CreeperCakeBlock());
		CAKE_TOWER = Registry.register(Registry.BLOCK, new ResourceLocation(CakeplusMod.MODID, "cake_tower"), new CakeTowerBlock());
		CHOCOLATE_CAKE = Registry.register(Registry.BLOCK, new ResourceLocation(CakeplusMod.MODID, "chocolate_cake"), new ChocolateCakeBlock());
		STRAWBERRY_CAKE = Registry.register(Registry.BLOCK, new ResourceLocation(CakeplusMod.MODID, "strawberry_cake"), new StrawberryCakeBlock());
		CHOCOLATE_CAKE_1_B = Registry.register(Registry.BLOCK, new ResourceLocation(CakeplusMod.MODID, "chocolate_cake_1_b"),
				new ChocolateCake1BBlock());
		CHOCOLATE_CAKE_2_B = Registry.register(Registry.BLOCK, new ResourceLocation(CakeplusMod.MODID, "chocolate_cake_2_b"),
				new ChocolateCake2BBlock());
		CHOCOLATE_CAKE_3_B = Registry.register(Registry.BLOCK, new ResourceLocation(CakeplusMod.MODID, "chocolate_cake_3_b"),
				new ChocolateCake3BBlock());
		CHOCOLATE_CAKE_4_B = Registry.register(Registry.BLOCK, new ResourceLocation(CakeplusMod.MODID, "chocolate_cake_4_b"),
				new ChocolateCake4BBlock());
		CHOCOLATE_CAKE_5_B = Registry.register(Registry.BLOCK, new ResourceLocation(CakeplusMod.MODID, "chocolate_cake_5_b"),
				new ChocolateCake5BBlock());
		CHOCOLATE_CAKE_6_B = Registry.register(Registry.BLOCK, new ResourceLocation(CakeplusMod.MODID, "chocolate_cake_6_b"),
				new ChocolateCake6BBlock());
		STRAWBERRY_CAKE_1_B = Registry.register(Registry.BLOCK, new ResourceLocation(CakeplusMod.MODID, "strawberry_cake_1_b"),
				new StrawberryCake1BBlock());
		STRAWBERRY_CAKE_2_B = Registry.register(Registry.BLOCK, new ResourceLocation(CakeplusMod.MODID, "strawberry_cake_2_b"),
				new StrawberryCake2BBlock());
		STRAWBERRY_CAKE_3_B = Registry.register(Registry.BLOCK, new ResourceLocation(CakeplusMod.MODID, "strawberry_cake_3_b"),
				new StrawberryCake3BBlock());
		STRAWBERRY_CAKE_4_B = Registry.register(Registry.BLOCK, new ResourceLocation(CakeplusMod.MODID, "strawberry_cake_4_b"),
				new StrawberryCake4BBlock());
		STRAWBERRY_CAKE_5_B = Registry.register(Registry.BLOCK, new ResourceLocation(CakeplusMod.MODID, "strawberry_cake_5_b"),
				new StrawberryCake5BBlock());
		STRAWBERRY_CAKE_6_B = Registry.register(Registry.BLOCK, new ResourceLocation(CakeplusMod.MODID, "strawberry_cake_6_b"),
				new StrawberryCake6BBlock());
		CAKE_TOWER_1_B = Registry.register(Registry.BLOCK, new ResourceLocation(CakeplusMod.MODID, "cake_tower_1_b"), new CakeTower1BBlock());
		CAKE_TOWER_2_B = Registry.register(Registry.BLOCK, new ResourceLocation(CakeplusMod.MODID, "cake_tower_2_b"), new CakeTower2BBlock());
		CAKE_TOWER_3_B = Registry.register(Registry.BLOCK, new ResourceLocation(CakeplusMod.MODID, "cake_tower_3_b"), new CakeTower3BBlock());
	}

	public static void clientLoad() {
		CreeperCakeBlock.clientInit();
		CakeTowerBlock.clientInit();
		ChocolateCakeBlock.clientInit();
		StrawberryCakeBlock.clientInit();
		ChocolateCake1BBlock.clientInit();
		ChocolateCake2BBlock.clientInit();
		ChocolateCake3BBlock.clientInit();
		ChocolateCake4BBlock.clientInit();
		ChocolateCake5BBlock.clientInit();
		ChocolateCake6BBlock.clientInit();
		StrawberryCake1BBlock.clientInit();
		StrawberryCake2BBlock.clientInit();
		StrawberryCake3BBlock.clientInit();
		StrawberryCake4BBlock.clientInit();
		StrawberryCake5BBlock.clientInit();
		StrawberryCake6BBlock.clientInit();
		CakeTower1BBlock.clientInit();
		CakeTower2BBlock.clientInit();
		CakeTower3BBlock.clientInit();
	}
}
