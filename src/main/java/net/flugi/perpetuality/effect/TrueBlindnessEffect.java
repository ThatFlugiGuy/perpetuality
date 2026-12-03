package net.flugi.perpetuality.effect;

import net.flugi.perpetuality.attachment.ModDataAttachments;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.AttributeContainer;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.server.world.ServerWorld;
import org.jetbrains.annotations.NotNull;

public class TrueBlindnessEffect extends StatusEffect {
    protected TrueBlindnessEffect() {
        super(StatusEffectCategory.NEUTRAL, 0x000000);
    }



    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {
        return super.canApplyUpdateEffect(duration, amplifier);
    }

    @Override
    public boolean applyUpdateEffect(ServerWorld world, LivingEntity entity, int amplifier) {
        return super.applyUpdateEffect(world, entity, amplifier);
    }

    @Override
    public void onEffectAdded(StatusEffectInstance effectInstance, @NotNull LivingEntity entity) {

        entity.setAttached(ModDataAttachments.INSIGHT,true);

        super.onEffectAdded(effectInstance, entity);
    }

    @Override
    public void onEffectRemoved(StatusEffectInstance effectInstance, @NotNull LivingEntity entity) {


        entity.setAttached(ModDataAttachments.INSIGHT,false);

        super.onEffectRemoved(effectInstance, entity);
    }
}
