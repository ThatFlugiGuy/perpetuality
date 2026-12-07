package net.flugi.perpetuality;

import net.fabricmc.api.ClientModInitializer;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.flugi.perpetuality.attachment.ModDataAttachments;
import net.flugi.perpetuality.block.ModBlocks;
import net.flugi.perpetuality.block.custom.VeiledBlock;
import net.flugi.perpetuality.client.particle.BoilingWaterParticle;
import net.flugi.perpetuality.client.rendering.HudRenderingEntrypoint;
import net.flugi.perpetuality.item.ModItems;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.network.chat.Component;

public class PerpetualityClient implements ClientModInitializer {

    private boolean hasInsight;

    @Override
    public void onInitializeClient() {




        ColorProviderRegistry.BLOCK.register(
                (state, world, pos, tintIndex) -> world != null && pos != null ? BiomeColors.getAverageWaterColor(world, pos) : -1,
                ModBlocks.CROCKPOT_BLOCK);

        BlockRenderLayerMap.putBlock(ModBlocks.CROCKPOT_BLOCK, ChunkSectionLayer.TRANSLUCENT);


        ParticleFactoryRegistry.getInstance().register(Perpetuality.BOIL_PARTICLE, BoilingWaterParticle.Factory::new);

        ItemTooltipCallback.EVENT.register(((itemStack, tooltipContext, tooltipType, list) -> {
            if (itemStack.getItem()== ModItems.CROCKPOT) {
                list.add(1,Component.translatable("itemToolTip.perpetuality.crockpot_item").withStyle(ChatFormatting.GRAY));
            }
            if (itemStack.getItem()== ModItems.BROKEN_COMPASS) {
                list.add(0,Component.translatable("itemToolTip.perpetuality.broken_compass").withStyle(ChatFormatting.GRAY));
            }
        }));



        Minecraft client = Minecraft.getInstance();
        Perpetuality.interiority = () -> client.player;
        VeiledBlock.solid = ModDataAttachments::solidify;
        BlockRenderLayerMap.putBlock(ModBlocks.PARADIGM, ChunkSectionLayer.CUTOUT);


        ClientTickEvents.END_WORLD_TICK.register(world -> {

            if (hasInsight != Perpetuality.self().getAttachedOrCreate(ModDataAttachments.INSIGHT)) {

                client.levelRenderer.allChanged();

                hasInsight = Perpetuality.self().getAttachedOrCreate(ModDataAttachments.INSIGHT);
            }

        });

        HudRenderingEntrypoint.init();


    }



    public static ClientLevel world() {
        return Minecraft.getInstance().level;
    }



    public static LocalPlayer player() {
        return Minecraft.getInstance().player;
    }




}
