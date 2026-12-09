package net.flugi.perpetuality.datagen;


import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.flugi.perpetuality.Perpetuality;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.references.BlockItemIds;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.references.ItemIds;
import java.util.concurrent.CompletableFuture;
public class ModItemTagProvider extends FabricTagsProvider.ItemTagsProvider {

    public static final TagKey<Item> STEW_INGREDIENTS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Perpetuality.MOD_ID, "stew_ingredients"));
    public static final TagKey<Item> MEATS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Perpetuality.MOD_ID,"meats"));
    public static final TagKey<Item> VEGETABLES = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Perpetuality.MOD_ID, "vegetables"));
    public static final TagKey<Item> FRUITS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Perpetuality.MOD_ID, "fruits"));
    public static final TagKey<Item> MUSHROOMS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Perpetuality.MOD_ID, "mushrooms"));

    //tag with dirt in it
    public static final TagKey<Item> TAGLASSO = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Perpetuality.MOD_ID, "taglasso"));

    //stew ruiner ingredients
    public static final TagKey<Item> AWHELLNAWDONTPUTTHISINYOURSTEW = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Perpetuality.MOD_ID, "awhellnawdontputthisinyourstew"));

    public ModItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {

        builder(MEATS)
                .add(ItemIds.BEEF)
                .add(ItemIds.COOKED_BEEF)
                .add(ItemIds.PORKCHOP)
                .add(ItemIds.COOKED_PORKCHOP)
                .add(ItemIds.MUTTON)
                .add(ItemIds.COOKED_MUTTON)
                .add(ItemIds.CHICKEN)
                .add(ItemIds.COOKED_CHICKEN)
                .add(ItemIds.RABBIT)
                .add(ItemIds.COOKED_RABBIT)
                .setReplace(true);

        builder(VEGETABLES)
                .add(BlockItemIds.CARROT_CROP)
                .add(ItemIds.BEETROOT)
                .add(BlockItemIds.POTATO_CROP)
                .add(ItemIds.BAKED_POTATO)
                .setReplace(true);

        builder(TAGLASSO)
                .add(BlockItemIds.DIRT)
                .add(BlockItemIds.GRASS_BLOCK)
                .add(BlockItemIds.PODZOL)
                .add(BlockItemIds.MYCELIUM)
                .add(BlockItemIds.COARSE_DIRT)
                .add(BlockItemIds.MUD)
                .add(BlockItemIds.DIRT_PATH)
                .add(BlockItemIds.MUDDY_MANGROVE_ROOTS)
                .add(BlockItemIds.ROOTED_DIRT)
                .add(BlockItemIds.FARMLAND)
                .setReplace(true);

        builder(MUSHROOMS)
                .add(BlockItemIds.BROWN_MUSHROOM)
                .add(BlockItemIds.RED_MUSHROOM)
                .setReplace(true);

        builder(FRUITS)
                .add(ItemIds.APPLE)
                .add(ItemIds.CHORUS_FRUIT)
                .add(BlockItemIds.GLOW_BERRY_CROP)
                .add(BlockItemIds.SWEET_BERRY_CROP)
                .setReplace(true);

        // this one just the stuff that you can put in stew or not
        builder(STEW_INGREDIENTS)
                .addTag(MEATS)
                .addTag(MUSHROOMS)
                .addTag(VEGETABLES)
                .addTag(TAGLASSO)
                .addTag(FRUITS)
                .add(ItemIds.DRIED_KELP)
                .add(ItemIds.BREAD)
                .add(ItemIds.WHEAT)
                .add(BlockItemIds.COCOA_CROP)
                .add(ItemIds.MILK_BUCKET)
                .setReplace(true);
    }
}
