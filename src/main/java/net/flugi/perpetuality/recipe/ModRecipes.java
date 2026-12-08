package net.flugi.perpetuality.recipe;

import net.flugi.perpetuality.Perpetuality;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;

public class ModRecipes  {

    public static final RecipeSerializer<PotRecipe> POT_RECIPE_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            Identifier.fromNamespaceAndPath(Perpetuality.MOD_ID, "pot"),
            new RecipeSerializer<>(PotRecipe.CODEC,PotRecipe.STREAM_CODEC)
    );

    public static final RecipeType<PotRecipe> POT_RECIPE_TYPE = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            Identifier.fromNamespaceAndPath(Perpetuality.MOD_ID, "pot"),
            new RecipeType<PotRecipe>() {}
    );

    public static void initialize() {
    }
}
