package net.flugi.perpetuality.block.entity.custom;

import net.flugi.perpetuality.Perpetuality;
import net.flugi.perpetuality.block.custom.PotBlock;
import net.flugi.perpetuality.block.entity.ModBlockEntities;
import net.flugi.perpetuality.datagen.ModItemTagProvider;
import net.flugi.perpetuality.item.ModItems;
import net.flugi.perpetuality.recipe.ModRecipes;
import net.flugi.perpetuality.recipe.PotRecipe;
import net.flugi.perpetuality.recipe.PotRecipeInput;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.Nullable;


import java.util.Optional;

public class PotBlockEntity extends BlockEntity {
    public PotBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.POT_BLOCK_ENTITY, pos, state);
    }


    private int ingredientCount;
    private final NonNullList<ItemStack> stewIngredients = NonNullList.withSize(6, ItemStack.EMPTY);


    private int boilTimer = 0;





    public boolean addIngredient(@Nullable Player entity, ItemStack stack) {

            if (!(stack.is(ModItemTagProvider.STEW_INGREDIENTS)) || getIngredientCount()>=6) { return false; }
        if (stack.getItem() == Items.MILK_BUCKET && !entity.hasInfiniteMaterials()) { entity.handleExtraItemsCreatedOnUse(new ItemStack(Items.BUCKET));}
            stewIngredients.set(ingredientCount,stack.consumeAndReturn(1,entity));
            setChanged();
            return true;

}


public boolean collectStew(@Nullable LivingEntity entity, ItemStack heldStack, ServerLevel serverWorld) {
    if (!(heldStack.getItem() == Items.BOWL) || getIngredientCount()==0) {return false;}
    heldStack.consumeAndReturn(1, entity);


    PotRecipeInput recipeInput = new PotRecipeInput(stewIngredients);
    Optional<RecipeHolder<PotRecipe>> recipe = serverWorld.recipeAccess().getRecipeFor(ModRecipes.POT_RECIPE_TYPE, recipeInput, serverWorld);

    if (recipe.isPresent()) {

        entity.handleExtraItemsCreatedOnUse(recipe.get().value().assemble(recipeInput, serverWorld.registryAccess()));
    }
    else {
        entity.handleExtraItemsCreatedOnUse(new ItemStack(ModItems.PERPETUAL_STEW));
    }

    //i am not proud of this one

    for (int i = 0; i < getIngredientCount() ; i++) {
        if (!(i==5)) {
        stewIngredients.set(i, stewIngredients.get(i + 1));
        }
    }
    stewIngredients.set(5, ItemStack.EMPTY);
    setChanged();
    return true;
}


    public int getIngredientCount() {
        ingredientCount = 0;

        for (ItemStack stewIngredient : stewIngredients) {
            if (stewIngredient != ItemStack.EMPTY) {
                ingredientCount++;
            }
        }
        return ingredientCount;
    }

    public NonNullList<ItemStack> getStewIngredients() {
        return stewIngredients;
    }


    @Override
    protected void saveAdditional(ValueOutput view) {
        ContainerHelper.saveAllItems(view, this.stewIngredients, true);

        super.saveAdditional(view);
    }

    @Override
    protected void loadAdditional(ValueInput view) {
        super.loadAdditional(view);

        super.loadAdditional(view);
        this.stewIngredients.clear();
        ContainerHelper.loadAllItems(view, this.stewIngredients);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return super.getUpdateTag(registries);
    }

    public static void tick(Level world, BlockPos blockPos, BlockState blockState, PotBlockEntity entity) {

        if (entity.boilTimer !=0) {
            RandomSource random = world.getRandom();
            SimpleParticleType simpleParticleType = Perpetuality.BOIL_PARTICLE;
            if (world instanceof ServerLevel serverWorld) {

                serverWorld.sendParticles(
                        simpleParticleType,
                        blockPos.getX() + 0.5 + (random.nextDouble() / 3.0 * (random.nextBoolean() ? 1 : -1))*0,
                        blockPos.getY() + 4.5/16f,
                        blockPos.getZ() + 0.5 + (random.nextDouble() / 3.0 * (random.nextBoolean() ? 1 : -1))*0,
                        (int) (entity.boilTimer/120f *15 ) ,
                        1.75/16f,
                        0.07,
                        1.75/16f,
                        0.5
                );


            }
        }

        if (blockState.getValue(PotBlock.WATER) && entity.getIngredientCount() == 6) {
            entity.boilTimer++;

        }
        if (entity.boilTimer >= 600) {
            entity.boilTimer = 0;
            world.setBlockAndUpdate(blockPos, blockState.setValue(PotBlock.WATER, false).setValue(PotBlock.LEVEL, 6));
            //Perpetuality.LOGGER.info("yo gurt your soup is ready");
        }
    }

}

