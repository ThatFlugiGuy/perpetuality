package net.flugi.perpetuality.mixin;


import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.flugi.perpetuality.attachment.ModDataAttachments;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.level.GameType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ServerGamePacketListenerImpl.class)
public class ServerPlayNetworkHandlerMixin {

    @ModifyExpressionValue(
            method = "handleMovePlayer",
            at = @At(value = "FIELD", target = "Lnet/minecraft/server/level/ServerPlayer;noClip:Z")
    )
    public boolean backroomcaptainclark(ServerPlayer instance, Operation<Boolean> original) {
        return instance.getAttachedOrCreate(ModDataAttachments.INSIGHT) || instance.gameMode() == GameType.SPECTATOR;
    }


}
