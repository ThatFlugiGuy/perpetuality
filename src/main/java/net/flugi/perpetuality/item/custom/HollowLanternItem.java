package net.flugi.perpetuality.item.custom;

import net.flugi.perpetuality.component.ModComponents;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

public class HollowLanternItem extends Item {
    public HollowLanternItem(Settings settings) {
        super(settings);
    }


    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        stack.set(ModComponents.ACTIVE_FLAME, Boolean.FALSE.equals(stack.get(ModComponents.ACTIVE_FLAME)));
        if (!user.getItemCooldownManager().isCoolingDown(stack)) {
            user.getItemCooldownManager().set(stack, 8);
        }

        return super.use(world, user, hand);
    }
}
