package net.flugi.perpetuality.item.custom;

import net.flugi.perpetuality.component.ModComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class HollowLanternItem extends Item {
    public HollowLanternItem(Properties settings) {
        super(settings);
    }


    @Override
    public InteractionResult use(Level world, Player user, InteractionHand hand) {
        ItemStack stack = user.getItemInHand(hand);
        stack.set(ModComponents.ACTIVE_FLAME, Boolean.FALSE.equals(stack.get(ModComponents.ACTIVE_FLAME)));
        if (!user.getCooldowns().isOnCooldown(stack)) {
            user.getCooldowns().addCooldown(stack, 8);
        }

        return super.use(world, user, hand);
    }
}
