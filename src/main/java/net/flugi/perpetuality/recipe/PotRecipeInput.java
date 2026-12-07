package net.flugi.perpetuality.recipe;

import java.util.List;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;

public class PotRecipeInput implements RecipeInput {

    private final List<ItemStack> stacks;
    private final int stackCount;
    public PotRecipeInput(List<ItemStack> stacks) {
        this.stacks = stacks;

        int i = 0;

        for (ItemStack itemStack : stacks) {
            if (!itemStack.isEmpty()) {
                i++;
            }
        }

        this.stackCount = i;

    }

    @Override
    public ItemStack getItem(int slot) {
        return this.stacks.get(slot);
    }

    @Override
    public int size() {
        return this.stacks.size();
    }



}
