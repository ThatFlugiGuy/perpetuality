package net.flugi.perpetuality.attachment;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentTarget;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.flugi.perpetuality.Perpetuality;
import net.flugi.perpetuality.component.ModComponents;
import net.flugi.perpetuality.effect.ModEffects;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;

public class Focus {

    // all of this shit if probably unoptimized ,, needs testing




    private static final AttachmentType<Integer> MAX_FOCUS = AttachmentRegistry.create(
            Perpetuality.id("max_focus"),
            builder -> builder
                    .persistent(Codec.INT)
                    .copyOnDeath()
                    .syncWith(ByteBufCodecs.INT, AttachmentSyncPredicate.all())
    );

    private static final AttachmentType<Integer> CURRENT_FOCUS = AttachmentRegistry.create(
            Perpetuality.id("current_focus"),
            builder -> builder
                    .persistent(Codec.INT)
                    .syncWith(ByteBufCodecs.INT, AttachmentSyncPredicate.all())
    );



    public static final AttachmentType<Boolean> FOCUSED = AttachmentRegistry.create(
            Perpetuality.id("focused"),
            builder -> builder
                    .initializer(() -> false)
                    .persistent(Codec.BOOL)
                    .syncWith(ByteBufCodecs.BOOL, AttachmentSyncPredicate.all())
    );

    public static final AttachmentType<Boolean> FOCUS_COOLDOWN = AttachmentRegistry.create(
            Perpetuality.id("focus_cooldown"),
            builder -> builder
                    .initializer(() -> false)
                    .persistent(Codec.BOOL)
                    .syncWith(ByteBufCodecs.BOOL, AttachmentSyncPredicate.all())
    );


    public static FocusData get(AttachmentTarget target) {
        return new FocusData(target);
    }

    public record FocusData(AttachmentTarget target) {
        public int getCurrentFocus() {
            return this.target.getAttachedOrCreate(CURRENT_FOCUS, this::getMaxFocus);
        }

        public void incrementCurrentFocus(int val) {
                this.target.getAttachedOrCreate(CURRENT_FOCUS, this::getMaxFocus);
                this.target.modifyAttached(CURRENT_FOCUS, currentFocus -> currentFocus + val);

        }

        public void setCurrentFocus(int value) {
            this.target.setAttached(CURRENT_FOCUS, value);
        }


        public int getMaxFocus() {
            return this.target.getAttachedOrCreate(MAX_FOCUS, () ->  60*20 + target.getAttached(ModDataAttachments.FUN)); // 5*60 secs * 20 ticks * 2
        }

        public void setMaxFocus(int value) {
            this.target.setAttached(MAX_FOCUS, value);
        }

        public boolean getFocused() {
            return this.target.getAttachedOrCreate(FOCUSED);
        }
        public void setFocused(boolean value) {
            this.target.setAttached(FOCUSED, value);
        }



        public boolean getFocusCooldown() {
            return this.target.getAttachedOrCreate(FOCUS_COOLDOWN);
        }
        public void setFocusCooldown(boolean value) {
            this.target.setAttached(FOCUS_COOLDOWN, value);
        }

        public void updateFocused() {
            if (this.target instanceof Player player) {

                // yea
                boolean carryingItemWithFlame = Boolean.TRUE.equals(player.getItemInHand(InteractionHand.MAIN_HAND).get(ModComponents.ACTIVE_FLAME))
                        || Boolean.TRUE.equals(player.getItemInHand(InteractionHand.OFF_HAND).get(ModComponents.ACTIVE_FLAME));

                setFocused(player.hasEffect(ModEffects.TRUE_BLINDNESS) && !getFocusCooldown() && carryingItemWithFlame);

            }
        }


        public void updateFocus() {
            if (this.target instanceof Player player) {

                updateFocused();
                if (getCurrentFocus() <= 0) {
                    // if focus reaches zero, disable focused state, enable cooldown
                    setFocused(false);
                    setFocusCooldown(true);

                } else if (getCurrentFocus() > getMaxFocus()) {
                    // prevent focus overflow
                    setCurrentFocus(getMaxFocus());

                } else if (getCurrentFocus() == getMaxFocus()) {
                    // remove cooldown once focus reaches max capacity again
                    setFocusCooldown(false);
                }
                if (getFocused() && !getFocusCooldown()) {
                    // decrement focus when active
                    incrementCurrentFocus(-2);
                } else {
                    // increment focus when inactive
                    incrementCurrentFocus(1);
                }
                //Perpetuality.LOGGER.info("cooldown "+String.valueOf(getFocusCooldown()));


            }

        }


    }
}
