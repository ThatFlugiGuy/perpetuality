package net.flugi.perpetuality.client.rendering;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.flugi.perpetuality.Perpetuality;
import net.flugi.perpetuality.attachment.Focus;
import net.flugi.perpetuality.attachment.ModDataAttachments;
import net.flugi.perpetuality.effect.ModEffects;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.ColorHelper;

public class HudRenderingEntrypoint {

    public static Boolean IMTRYING = false;
    public static Integer WARNOPACITY = 0;
    public static void init () {

        //HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT, Perpetuality.id("before_chat"), HudRenderingEntrypoint::render);
        HudElementRegistry.addFirst(Perpetuality.id("true_blindness"),HudRenderingEntrypoint::renderBlindness);
        HudElementRegistry.attachElementBefore(VanillaHudElements.CROSSHAIR,Perpetuality.id("focus"),HudRenderingEntrypoint::renderFocus);
        HudElementRegistry.addLast(Perpetuality.id("nice_warning"),HudRenderingEntrypoint::renderWarn);
    }

    private static void renderBlindness(DrawContext graphics, RenderTickCounter tickCounter) {
        if (Perpetuality.self().hasStatusEffect(ModEffects.TRUE_BLINDNESS) && !Focus.get(Perpetuality.self()).getFocused()) {
            graphics.fill(0,0, graphics.getScaledWindowWidth(), graphics.getScaledWindowHeight(), 0x88000000);
        }
    }

    private static void renderWarn(DrawContext graphics, RenderTickCounter tickCounter) {
        if (IMTRYING) {
            WARNOPACITY = 100;
            IMTRYING = false;
        } else
        if (WARNOPACITY >0) {
            WARNOPACITY--;
            Identifier fuckyou = Perpetuality.id("textures/gui/fuckyou.png");
            int width = graphics.getScaledWindowWidth(), height = graphics.getScaledWindowHeight();

            graphics.drawTexture(RenderPipelines.GUI_TEXTURED, fuckyou, 0, 0, 0, 0, width, height, width, height,
                    width, height, ColorHelper.fromFloats(WARNOPACITY / 100f, 1f, 1f, 1f));
        }

    }

    private static void renderFocus(DrawContext graphics, RenderTickCounter tickCounter) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (Focus.get(client.player).getCurrentFocus()< Focus.get(client.player).getMaxFocus() ) {
            int centerx = graphics.getScaledWindowWidth()/2;
            int centery = graphics.getScaledWindowHeight()/2;
            int focus = Focus.get(client.player).getCurrentFocus();
            float maxfocus = Focus.get(client.player).getMaxFocus();
            //Perpetuality.LOGGER.info(String.valueOf(focus)+ " / " +String.valueOf(maxfocus));

            Identifier texture = Perpetuality.id("textures/gui/focus.png");
            int cage_v = 14, cwidth = 31, cheight = 16;
            int spike_v = 30;

            int midh = 13 , midw =   (int) ((focus/maxfocus)*25);
            int midw2 = 25 -  ((int) (Math.cos((focus/maxfocus)*Math.PI) * 12 ) +12) ;

            int midwone = Math.min( 13,13+ (int) (-Math.cos((focus/maxfocus)*Math.PI)*13));
            int midwtwo = (int) (-Math.cos((Math.max(0.5,focus/maxfocus))*Math.PI)*13);
            //Perpetuality.LOGGER.info(String.valueOf( midwone ));
            //Perpetuality.LOGGER.info(String.valueOf(midw2));

            graphics.drawTexture(RenderPipelines.CROSSHAIR,texture,
                    centerx-16,centery, 0,cage_v,cwidth,cheight,cwidth,cheight,
                    64,64);

            graphics.drawTexture(RenderPipelines.GUI_TEXTURED,texture,
                    centerx-13,centery, 0,0,midw,midh,midw,midh,
                    64,64);

            graphics.drawTexture(RenderPipelines.GUI_TEXTURED,texture,
                    centerx-16,centery, 0,spike_v,cwidth,cheight,cwidth,cheight,
                    64,64);


            graphics.drawTexture(RenderPipelines.CROSSHAIR,texture,
                    centerx-16,centery+20, 0,cage_v,cwidth,cheight,cwidth,cheight,
                    64,64);


            //half 1
            graphics.drawTexture(RenderPipelines.GUI_TEXTURED,texture,
                    centerx-13,centery+20, 0,0,midwone,midwone,midwone,midwone,
                    64,64);
            // half two
            graphics.drawTexture(RenderPipelines.GUI_TEXTURED,texture,
                    centerx,centery+20 +(12-midwtwo), 13,12-midwtwo, midwtwo,midwtwo,midwtwo,midwtwo,
                    64,64);


            graphics.drawTexture(RenderPipelines.GUI_TEXTURED,texture,
                    centerx-16,centery+20, 0,spike_v,cwidth,cheight,cwidth,cheight,
                    64,64);



            //graphics.fill(centerx-15,centery+15, centerx+15, centery+5, 0x88000000);
            //graphics.fill(centerx-13,centery+13, (int) (centerx-13+(focus/maxfocus)*26), centery+7, 0xFF880088);

        }

    }


}
