
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.cakeplus.init;

import net.minecraft.world.entity.decoration.PaintingVariant;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.Registry;

import net.mcreator.cakeplus.CakeplusMod;

public class CakeplusModPaintings {
	public static void load() {
		Registry.register(Registry.PAINTING_VARIANT, new ResourceLocation(CakeplusMod.MODID, "chocolate_dream"), new PaintingVariant(32, 32));
		Registry.register(Registry.PAINTING_VARIANT, new ResourceLocation(CakeplusMod.MODID, "strawberry_dream"), new PaintingVariant(32, 32));
		Registry.register(Registry.PAINTING_VARIANT, new ResourceLocation(CakeplusMod.MODID, "chocolate_stack"), new PaintingVariant(32, 32));
		Registry.register(Registry.PAINTING_VARIANT, new ResourceLocation(CakeplusMod.MODID, "strawberry_stack"), new PaintingVariant(32, 32));
		Registry.register(Registry.PAINTING_VARIANT, new ResourceLocation(CakeplusMod.MODID, "vanilla_stack"), new PaintingVariant(32, 32));
		Registry.register(Registry.PAINTING_VARIANT, new ResourceLocation(CakeplusMod.MODID, "vanilla_dream"), new PaintingVariant(32, 32));
		Registry.register(Registry.PAINTING_VARIANT, new ResourceLocation(CakeplusMod.MODID, "choc_painting"), new PaintingVariant(16, 16));
		Registry.register(Registry.PAINTING_VARIANT, new ResourceLocation(CakeplusMod.MODID, "straw_painting"), new PaintingVariant(16, 16));
		Registry.register(Registry.PAINTING_VARIANT, new ResourceLocation(CakeplusMod.MODID, "vanil_painting"), new PaintingVariant(16, 16));
	}
}
