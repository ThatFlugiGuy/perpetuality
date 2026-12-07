package net.flugi.perpetuality.attachment;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.flugi.perpetuality.Perpetuality;
import net.minecraft.network.codec.ByteBufCodecs;

public class ModDataAttachments {

    public static final AttachmentType<Boolean> INSIGHT = AttachmentRegistry.create(
            Perpetuality.id("insight"),
            builder -> builder
                    .initializer(() -> false)
                    .persistent(Codec.BOOL)
                    .syncWith(
                            ByteBufCodecs.BOOL,
                            AttachmentSyncPredicate.targetOnly()
                    )
    );

    public static final AttachmentType<Integer> FUN = AttachmentRegistry.create(
            Perpetuality.id("fun"),
            builder -> builder.syncWith(ByteBufCodecs.INT, AttachmentSyncPredicate.all()).persistent(Codec.INT).copyOnDeath()
    );



    public static boolean solidify() {
        if (Perpetuality.self() == null) {return false;}
        return Perpetuality.self().getAttachedOrCreate(ModDataAttachments.INSIGHT);
    }



    public static void init() {




    }
}
