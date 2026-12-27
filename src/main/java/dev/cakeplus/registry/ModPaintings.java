package dev.cakeplus.registry;

import dev.cakeplus.CakePlus;
import net.minecraft.world.entity.decoration.PaintingVariant;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModPaintings {
    public static final DeferredRegister<PaintingVariant> PAINTINGS =
        DeferredRegister.create(ForgeRegistries.PAINTING_VARIANTS, CakePlus.MOD_ID);

    public static final RegistryObject<PaintingVariant> CHOCOLATE_PAINTING = register("choc_painting", 16, 16);
    public static final RegistryObject<PaintingVariant> STRAWBERRY_PAINTING = register("straw_painting", 16, 16);
    public static final RegistryObject<PaintingVariant> VANILLA_PAINTING = register("vanil_painting", 16, 16);
    public static final RegistryObject<PaintingVariant> CHOCOLATE_DREAM = register("chocolate_dream", 32, 32);
    public static final RegistryObject<PaintingVariant> CHOCOLATE_STACK = register("chocolate_stack", 32, 32);
    public static final RegistryObject<PaintingVariant> STRAWBERRY_DREAM = register("strawberry_dream", 32, 32);
    public static final RegistryObject<PaintingVariant> STRAWBERRY_STACK = register("strawberry_stack", 32, 32);
    public static final RegistryObject<PaintingVariant> VANILLA_DREAM = register("vanilla_dream", 32, 32);
    public static final RegistryObject<PaintingVariant> VANILLA_STACK = register("vanilla_stack", 32, 32);

    private ModPaintings() {}

    private static RegistryObject<PaintingVariant> register(String name, int width, int height) {
        return PAINTINGS.register(name, () -> new PaintingVariant(width, height));
    }
}
