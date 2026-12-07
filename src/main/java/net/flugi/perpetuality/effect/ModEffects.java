package net.flugi.perpetuality.effect;

import net.flugi.perpetuality.Perpetuality;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;

public class ModEffects {

    public static final Holder<MobEffect> TRUE_BLINDNESS =
            Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, Perpetuality.id("true_blindness"), new TrueBlindnessEffect());

    public static void init() {}

}
