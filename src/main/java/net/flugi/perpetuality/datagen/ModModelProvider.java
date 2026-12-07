package net.flugi.perpetuality.datagen;


import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.flugi.perpetuality.block.ModBlocks;
import net.flugi.perpetuality.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {
        blockStateModelGenerator.createTrivialCube(ModBlocks.SIMULACRUM);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {
        itemModelGenerator.generateFlatItem(ModItems.PERPETUAL_STEW, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.MEAT_STEW, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.VEGETABLE_STEW, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.BORSCHT, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.BREAD_SOUP, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.APPLE_COMPOTE, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.CHORUS_COMPOTE, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.COCOA_CEREAL, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.FRUIT_COMPOTE, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.FRUIT_PORRIDGE, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.GLOW_BERRY_COMPOTE, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.KELP_STEW, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.MASHED_POTATOES, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.PORRIDGE, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.SWEET_BERRY_COMPOTE, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.DIRT_STEW,ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.BROKEN_COMPASS,ModelTemplates.FLAT_ITEM);
    }

    @Override
    public String getName() {
        return "ModModelProvider";
    }
}

