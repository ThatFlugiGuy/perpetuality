package net.flugi.perpetuality.component;

import com.mojang.serialization.Codec;
import net.flugi.perpetuality.Perpetuality;
import net.minecraft.component.ComponentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class ModComponents {

    public static final ComponentType<Boolean> ACTIVE_FLAME = Registry.register(
            Registries.DATA_COMPONENT_TYPE,
            Perpetuality.id("active_flame"),
            ComponentType.<Boolean>builder().codec(Codec.BOOL).skipsHandAnimation().build()
    );




    public static void init() {}
}
