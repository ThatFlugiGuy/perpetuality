package net.flugi.perpetuality.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.flugi.perpetuality.Perpetuality;
import net.flugi.perpetuality.block.ModBlocks;
import net.flugi.perpetuality.component.ModComponents;
import net.flugi.perpetuality.item.custom.BrokenCompassItem;
import net.flugi.perpetuality.item.custom.CrockPotItem;
import net.flugi.perpetuality.item.custom.HollowLanternItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item.*;
import net.minecraft.network.chat.Component;
import net.minecraft.core.Registry.*;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import java.util.function.Function;

public class ModItems {



    /*public static final Item BLINDING_STEW = register("blinding_stew", BlindingStewItem::new, new Item.Settings()
            .food(BLINDING_FOOD_COMPONENT, BLINDING_FOOD_CONSUMABLE_COMPONENT)
            .maxCount(32)
            .useRemainder(Items.BOWL)
    );*/

    //public static final Item DUBIOUS_STEW = register("dubious_stew", Item::new, new Item.Settings());

    // stews type shit
    public static final Item PERPETUAL_STEW = register("perpetual_stew", Item::new, new
            Item.Properties().food(ModFoodComponents.PERPETUAL_STEW, ModFoodComponents.DRINK).stacksTo(16).usingConvertsTo(Items.BOWL));
    public static final Item MEAT_STEW = register("meat_stew", Item::new, new
            Item.Properties().food(ModFoodComponents.MEAT_STEW, ModFoodComponents.FOOD).stacksTo(16).usingConvertsTo(Items.BOWL));
    public static final Item VEGETABLE_STEW = register("vegetable_stew", Item::new, new
            Item.Properties().food(ModFoodComponents.VEGETABLE_STEW, ModFoodComponents.FOOD).stacksTo(16).usingConvertsTo(Items.BOWL));
    public static final Item KELP_STEW = register("kelp_stew", Item::new, new
            Item.Properties().food(ModFoodComponents.KELP_STEW, ModFoodComponents.DRINK).stacksTo(16).usingConvertsTo(Items.BOWL));
    public static final Item DIRT_STEW = register("dirt_stew", Item::new, new
            Item.Properties().food(ModFoodComponents.DIRT_STEW, ModFoodComponents.GIVES_HUNGER).stacksTo(16).usingConvertsTo(Items.BOWL));
    public static final Item BORSCHT = register("borscht", Item::new, new
            Item.Properties().food(ModFoodComponents.BORSCHT, ModFoodComponents.DRINK).stacksTo(16).usingConvertsTo(Items.BOWL));
    public static final Item PORRIDGE = register("porridge", Item::new, new
            Item.Properties().food(ModFoodComponents.PORRIDGE, ModFoodComponents.FOOD).stacksTo(16).usingConvertsTo(Items.BOWL));
    public static final Item FRUIT_PORRIDGE = register("fruit_porridge", Item::new, new
            Item.Properties().food(ModFoodComponents.FRUIT_PORRIDGE, ModFoodComponents.FOOD).stacksTo(16).usingConvertsTo(Items.BOWL));
    public static final Item MASHED_POTATOES = register("mashed_potatoes", Item::new, new
            Item.Properties().food(ModFoodComponents.MASHED_POTATOES, ModFoodComponents.FOOD).stacksTo(16).usingConvertsTo(Items.BOWL));
    public static final Item COCOA_CEREAL = register("cocoa_cereal", Item::new, new
            Item.Properties().food(ModFoodComponents.COCOA_CEREAL, ModFoodComponents.COCOA).stacksTo(16).usingConvertsTo(Items.BOWL));
    public static final Item BREAD_SOUP = register("bread_soup", Item::new, new
            Item.Properties().food(ModFoodComponents.BREAD_SOUP, ModFoodComponents.DRINK).stacksTo(16).usingConvertsTo(Items.BOWL));
    public static final Item APPLE_COMPOTE = register("apple_compote", Item::new, new
            Item.Properties().food(ModFoodComponents.APPLE_COMPOTE, ModFoodComponents.REGEN).stacksTo(16).usingConvertsTo(Items.BOWL));
    public static final Item CHORUS_COMPOTE = register("chorus_compote", Item::new, new
            Item.Properties().food(ModFoodComponents.CHORUS_COMPOTE, ModFoodComponents.CHORUS).stacksTo(16).usingConvertsTo(Items.BOWL));
    public static final Item GLOW_BERRY_COMPOTE = register("glow_berry_compote", Item::new, new
            Item.Properties().food(ModFoodComponents.GLOW_BERRY_COMPOTE, ModFoodComponents.GLOW).stacksTo(16).usingConvertsTo(Items.BOWL));
    public static final Item SWEET_BERRY_COMPOTE = register("sweet_berry_compote", Item::new, new
            Item.Properties().food(ModFoodComponents.SWEET_BERRY_COMPOTE, ModFoodComponents.SPEED).stacksTo(16).usingConvertsTo(Items.BOWL));
    public static final Item FRUIT_COMPOTE = register("fruit_compote", Item::new, new
            Item.Properties().food(ModFoodComponents.FRUIT_COMPOTE).stacksTo(16).usingConvertsTo(Items.BOWL));



    public static final  Item CROCKPOT = register("crockpot", CrockPotItem::new, new Item.Properties());

    public static final  Item BROKEN_COMPASS = register("broken_compass", BrokenCompassItem::new,new Item.Properties());

    public static final Item HOLLOW_LANTERN = register("hollow_lantern", HollowLanternItem::new,
            new Item.Properties().component(ModComponents.ACTIVE_FLAME, false));

    public  static <T extends Item> T register(String name, Function<Item.Properties, T> itemFactory, Item.Properties settings) {

        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Perpetuality.MOD_ID, name));

        T item = itemFactory.apply(settings.setId(itemKey));

        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    public static final ResourceKey<CreativeModeTab> PERPETUALITY_CREATIVE_TAB_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(), Identifier.fromNamespaceAndPath(Perpetuality.MOD_ID, "perpetuality_items")
    );
    public static final CreativeModeTab PERPETUALITY_CREATIVE_TAB = FabricItemGroup.builder()
            .icon(()-> new ItemStack(ModItems.PERPETUAL_STEW))
            .title(Component.translatable("itemGroup.perpetuality"))
            .displayItems((((displayContext, entries) -> {
                //entries.add(ModItems.BLINDING_STEW);
                //entries.add(ModItems.DUBIOUS_STEW);
                entries.accept(ModItems.CROCKPOT);
                entries.accept(Items.CAMPFIRE);
                entries.accept(ModItems.PERPETUAL_STEW);
                entries.accept(ModItems.VEGETABLE_STEW);
                entries.accept(ModItems.MEAT_STEW);
                entries.accept(ModItems.KELP_STEW);
                entries.accept(ModItems.BORSCHT);
                entries.accept(ModItems.MASHED_POTATOES);
                entries.accept(ModItems.FRUIT_COMPOTE);
                entries.accept(ModItems.APPLE_COMPOTE);
                entries.accept(ModItems.SWEET_BERRY_COMPOTE);
                entries.accept(ModItems.GLOW_BERRY_COMPOTE);
                entries.accept(ModItems.CHORUS_COMPOTE);
                entries.accept(ModItems.PORRIDGE);
                entries.accept(ModItems.FRUIT_PORRIDGE);
                entries.accept(ModItems.COCOA_CEREAL);
                entries.accept(ModItems.DIRT_STEW);
                entries.accept(ModItems.BREAD_SOUP);
                //entries.add(ModItems.LANTERN);
                entries.accept(ModBlocks.PARADIGM.asItem());
                entries.accept(ModBlocks.SIMULACRUM.asItem());
            })))
            .build();





    public static  void  initialize() {

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register((itemGroup) -> {
                    itemGroup.accept(ModItems.PERPETUAL_STEW);
                    itemGroup.accept(ModItems.VEGETABLE_STEW);
                    itemGroup.accept(ModItems.MEAT_STEW);
                    itemGroup.accept(ModItems.KELP_STEW);
                    itemGroup.accept(ModItems.BORSCHT);
                    itemGroup.accept(ModItems.MASHED_POTATOES);
                    itemGroup.accept(ModItems.FRUIT_COMPOTE);
                    itemGroup.accept(ModItems.APPLE_COMPOTE);
                    itemGroup.accept(ModItems.SWEET_BERRY_COMPOTE);
                    itemGroup.accept(ModItems.GLOW_BERRY_COMPOTE);
                    itemGroup.accept(ModItems.CHORUS_COMPOTE);
                    itemGroup.accept(ModItems.PORRIDGE);
                    itemGroup.accept(ModItems.FRUIT_PORRIDGE);
                    itemGroup.accept(ModItems.COCOA_CEREAL);
                    itemGroup.accept(ModItems.DIRT_STEW);
                    itemGroup.accept(ModItems.BREAD_SOUP);
                });

        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, PERPETUALITY_CREATIVE_TAB_KEY, PERPETUALITY_CREATIVE_TAB);

        Perpetuality.LOGGER.info("rejestering items for perpetuahlity");
    }


}

