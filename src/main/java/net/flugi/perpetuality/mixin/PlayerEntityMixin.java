package net.flugi.perpetuality.mixin;


import net.flugi.perpetuality.attachment.Focus;
import net.flugi.perpetuality.component.ModComponents;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin {

    @Shadow public abstract void playSound(SoundEvent sound, float volume, float pitch);

    @Inject(
            method = "Lnet/minecraft/entity/player/PlayerEntity;tick()V",
            at = @At("TAIL")
    )
    protected void theMixinThatMakesEverythingWorkLowk(CallbackInfo ci) {
        PlayerEntity player = (PlayerEntity) (Object) this;



        Focus.get(player).updateFocus();



    }


}
