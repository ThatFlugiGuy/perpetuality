package net.flugi.perpetuality.recipe;



import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.PlacementInfo;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import java.util.List;

public class PotRecipe implements Recipe<PotRecipeInput> {
    private final ItemStack result;
    private final List<Ingredient> ingredients;


    public PotRecipe(ItemStack result, List<Ingredient> ingredients) {
        this.result = result;
        this.ingredients = ingredients;


    }

    public ItemStack getResult() {
        return result;
    }

    public List<Ingredient> getIngredients() {
        return ingredients;
    }

    @Override
    public boolean matches(PotRecipeInput input, Level world) {
        // probably not the best way to do it but, it works soooooo
        // feel free to find a better solution if you want :sob:


        //:: ISSUES LIST :://
        // Single ingredient recipes just do whatever
        //        ex: if meat + other ingredient = no recipe
        //              result is meat stew (should be perpetual instead)
        // Fruit compote not craftable either, related to previous issue
        // this all makes perpetual stew basically unobtainable unless you really try


        boolean conditionmet;

        if (ingredients.size() == 1) {
            conditionmet = false;
            for (int i = 0; i < input.size(); i++) {
                conditionmet = conditionmet || ingredients.getFirst().test(input.getItem(i));
            }
            return conditionmet;
        }
        boolean should = true;
        for (Ingredient condition : ingredients) {
            conditionmet = false;
            for (int i = 0; i < input.size(); i++) {

                conditionmet = conditionmet || condition.test(input.getItem(i));
            }
            should = should && conditionmet;
        }
        return should;
    }


    @Override
    public ItemStack assemble(PotRecipeInput recipeInput) {
        return result.copy();
    }



    @Override
    public RecipeSerializer<? extends Recipe<PotRecipeInput>> getSerializer() { return ModRecipes.POT_RECIPE_SERIALIZER; }
    @Override
    public RecipeType<? extends Recipe<PotRecipeInput>> getType() {
        return ModRecipes.POT_RECIPE_TYPE;
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return null;
    }

    @Override
    public PlacementInfo placementInfo() {
        return PlacementInfo.NOT_PLACEABLE;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public boolean showNotification() {return false;}

    @Override
    public String group() {
        return "pot";
    }

    public static final MapCodec<PotRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    ItemStack.CODEC.fieldOf("result").forGetter(PotRecipe::getResult),
                    Ingredient.CODEC.listOf(1,6).fieldOf("ingredients").forGetter(PotRecipe::getIngredients)

            ).apply(instance, PotRecipe::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, PotRecipe> STREAM_CODEC = StreamCodec.composite(
            ItemStack.STREAM_CODEC,
            PotRecipe::getResult,
            Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list()),
            PotRecipe::getIngredients,
            PotRecipe::new
    );



}
