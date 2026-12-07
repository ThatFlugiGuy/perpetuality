package net.flugi.perpetuality.mixin;


import net.flugi.perpetuality.attachment.Focus;
import net.flugi.perpetuality.component.ModComponents;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public abstract class PlayerEntityMixin {

    @Shadow public abstract void playSound(SoundEvent sound, float volume, float pitch);

    @Inject(
            method = "tick()V",
            at = @At("TAIL")
    )
    protected void theMixinThatMakesEverythingWorkLowk(CallbackInfo ci) {
        Player player = (Player) (Object) this;



        Focus.get(player).updateFocus();



    }


}
