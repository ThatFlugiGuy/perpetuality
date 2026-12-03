package net.flugi.perpetuality.item.custom;

import net.flugi.perpetuality.Perpetuality;
import net.flugi.perpetuality.attachment.ModDataAttachments;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class BrokenCompassItem extends Item {
    public BrokenCompassItem(Settings settings) {
        super(settings);
    }


    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        if (!world.isClient()) {
            user.setAttached(ModDataAttachments.INSIGHT, !user.getAttachedOrCreate(ModDataAttachments.INSIGHT));
            Perpetuality.LOGGER.info("erverf:" + String.valueOf(user.getAttached(ModDataAttachments.INSIGHT)));

            if (user instanceof PlayerEntity player) {
                ItemStack stack = player.getStackInHand(hand);
                if (!player.getItemCooldownManager().isCoolingDown(stack)) {
                    player.getItemCooldownManager().set(stack, 8);
                }
            }
        }

        return super.use(world, user, hand);
    }


    @Override
    public void inventoryTick(ItemStack stack, ServerWorld world, Entity entity, @Nullable EquipmentSlot slot) {


        super.inventoryTick(stack, world, entity, slot);
    }
}
