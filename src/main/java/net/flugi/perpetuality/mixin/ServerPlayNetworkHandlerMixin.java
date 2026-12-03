package net.flugi.perpetuality.mixin;


import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.flugi.perpetuality.attachment.ModDataAttachments;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.world.GameMode;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ServerPlayNetworkHandler.class)
public class ServerPlayNetworkHandlerMixin {

    @WrapOperation(
            method = "onPlayerMove",
            at = @At(value = "FIELD", target = "Lnet/minecraft/server/network/ServerPlayerEntity;noClip:Z")
    )
    public boolean backroomcaptainclark(ServerPlayerEntity instance, Operation<Boolean> original) {
        return instance.getAttachedOrCreate(ModDataAttachments.INSIGHT) || instance.getGameMode() == GameMode.SPECTATOR;
    }


}
