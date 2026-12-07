package net.flugi.perpetuality.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class PotRecipeCerealiser implements RecipeSerializer<PotRecipe> {
    public static final MapCodec<PotRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    ItemStack.STRICT_CODEC.fieldOf("result").forGetter(PotRecipe::getResult),
                    Ingredient.CODEC.listOf(1,6).fieldOf("ingredients").forGetter(PotRecipe::getIngredients)

            ).apply(instance, PotRecipe::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, PotRecipe> PACKET_CODEC = StreamCodec.composite(
            ItemStack.STREAM_CODEC,
            PotRecipe::getResult,
            Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list()),
            PotRecipe::getIngredients,
            PotRecipe::new
    );

    @Override
    public MapCodec<PotRecipe> codec() {
        return CODEC;
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, PotRecipe> streamCodec() {
        return PACKET_CODEC;
    }
}
