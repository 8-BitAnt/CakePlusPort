
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.cakeplus.init;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.resources.ResourceLocation;

import net.fabricmc.fabric.api.client.itemgroup.FabricItemGroupBuilder;

public class CakeplusModTabs {
	public static CreativeModeTab TAB_CAKE_PLUS;

	public static void load() {
		TAB_CAKE_PLUS = FabricItemGroupBuilder.create(new ResourceLocation("cakeplus", "cake_plus")).icon(() -> new ItemStack(Blocks.CAKE)).build();
	}
}
