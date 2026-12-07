package net.flugi.perpetuality.effect;

import net.flugi.perpetuality.attachment.ModDataAttachments;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;

public class TrueBlindnessEffect extends MobEffect {
    protected TrueBlindnessEffect() {
        super(MobEffectCategory.NEUTRAL, 0x000000);
    }



    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return super.shouldApplyEffectTickThisTick(duration, amplifier);
    }

    @Override
    public boolean applyEffectTick(ServerLevel world, LivingEntity entity, int amplifier) {
        return super.applyEffectTick(world, entity, amplifier);
    }

    @Override
    public void onEffectAdded(MobEffectInstance effectInstance, @NotNull LivingEntity entity) {

        entity.setAttached(ModDataAttachments.INSIGHT,true);

        super.onEffectAdded(effectInstance, entity);
    }

    @Override
    public void onEffectRemoved(MobEffectInstance effectInstance, @NotNull LivingEntity entity) {


        entity.setAttached(ModDataAttachments.INSIGHT,false);

        super.onEffectRemoved(effectInstance, entity);
    }
}
