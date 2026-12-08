package net.flugi.perpetuality.block;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.flugi.perpetuality.Perpetuality;
import net.flugi.perpetuality.block.custom.BlackLight;
import net.flugi.perpetuality.block.custom.PotBlock;
import net.flugi.perpetuality.block.custom.StibicDust;
import net.flugi.perpetuality.block.custom.VeiledBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import java.util.function.Function;

public class ModBlocks {


    //:: NOT YET :://
    public static final Block PARADIGM = register(
            "paradigm",
            VeiledBlock.of(true),
            BlockBehaviour.Properties.of()
                    .isSuffocating(VeiledBlock.SUFFOCATION_PREDICATE)
                    .isViewBlocking(VeiledBlock.SUFFOCATION_PREDICATE)
                    .noOcclusion()
                    .strength(0.5f)
                    , true
    );

    public static final Block SIMULACRUM = register(
            "simulacrum",
            VeiledBlock.of(false),
            BlockBehaviour.Properties.of()
                    .isSuffocating(VeiledBlock.SUFFOCATION_PREDICATE)
                    .isViewBlocking(VeiledBlock.SUFFOCATION_PREDICATE)
                    .noOcclusion()
                    .strength(0.5f)
            , true
    );

    //:: YOU'LL HAVE TO WAIT AND SEE :://


    public static final Block BLACKLIGHT = register("blacklight", BlackLight::new, BlockBehaviour.Properties.of()
            .sound(SoundType.LANTERN).randomTicks(),
            true
    );

    public static final Block STIBIC_DUST = register("stibic_dust", StibicDust::new,BlockBehaviour.Properties.of()
            .replaceable().noCollision(),
            true
    );


    //loot table of pot not really working ):
    // neither does it have the block breaking overlay
    public static final Block CROCKPOT_BLOCK = register("crockpot_block", PotBlock::new, BlockBehaviour.Properties.of()
            .sound(SoundType.DECORATED_POT).strength(1f)
            .lightLevel(PotBlock::getLuminance)
            , false
    );



    private static Block register(String name, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties settings, boolean shouldRegisterItem ) {

        ResourceKey<Block> blockKey = keyOfBlock(name);
        Block block = blockFactory.apply(settings.setId(blockKey));

        if (shouldRegisterItem) {
            ResourceKey<Item> itemKey = keyOfItem(name);

            BlockItem blockItem = new BlockItem(block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix());
            Registry.register(BuiltInRegistries.ITEM, itemKey, blockItem);
        }
        return Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
    }

    private static ResourceKey<Block> keyOfBlock(String name) {
        return ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Perpetuality.MOD_ID, name));
    }
    private  static  ResourceKey<Item> keyOfItem(String name) {
        return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Perpetuality.MOD_ID, name));
    }

    public static void initialize() {

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS)
                .register((itemGroup) -> {
                    itemGroup.accept(ModBlocks.PARADIGM.asItem());
                });

        Perpetuality.LOGGER.info("geristering blocks for perpetuah");
    }


}
