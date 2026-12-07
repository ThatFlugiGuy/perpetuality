package net.flugi.perpetuality.item.custom;

import net.flugi.perpetuality.Perpetuality;
import net.flugi.perpetuality.attachment.ModDataAttachments;
import net.flugi.perpetuality.client.rendering.HudRenderingEntrypoint;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

public class BrokenCompassItem extends Item {
    public BrokenCompassItem(Properties settings) {
        super(settings);
    }


    @Override
    public InteractionResult use(Level world, Player user, InteractionHand hand) {
        if (!world.isClientSide() && user.gameMode().isCreative()) {
            user.setAttached(ModDataAttachments.INSIGHT, !user.getAttachedOrCreate(ModDataAttachments.INSIGHT));
            if (user instanceof Player player) {
                ItemStack stack = player.getItemInHand(hand);
                if (!player.getCooldowns().isOnCooldown(stack)) {
                    player.getCooldowns().addCooldown(stack, 8);
                }
            }
        } else if (user.gameMode() != GameType.CREATIVE ) {
            if (world.isClientSide()) {
                HudRenderingEntrypoint.IMTRYING = true;
                world.playPlayerSound(SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.PLAYERS, 1f, 1f);
            }
        }

        return super.use(world, user, hand);
    }


    @Override
    public void inventoryTick(ItemStack stack, ServerLevel world, Entity entity, @Nullable EquipmentSlot slot) {


        super.inventoryTick(stack, world, entity, slot);
    }
}
