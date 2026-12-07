package net.flugi.perpetuality.component;

import com.mojang.serialization.Codec;
import net.flugi.perpetuality.Perpetuality;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;

public class ModComponents {

    public static final DataComponentType<Boolean> ACTIVE_FLAME = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Perpetuality.id("active_flame"),
            DataComponentType.<Boolean>builder().persistent(Codec.BOOL).ignoreSwapAnimation().build()
    );




    public static void init() {}
}
