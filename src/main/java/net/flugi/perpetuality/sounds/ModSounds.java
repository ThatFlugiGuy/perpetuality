package net.flugi.perpetuality.sounds;

import net.flugi.perpetuality.Perpetuality;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {
    private ModSounds() {}
    public static final SoundEvent WATER_BOIL = registerSound("water_boil");

    private static SoundEvent registerSound(String id) {
        Identifier identifier = Perpetuality.id(id);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, identifier, SoundEvent.createVariableRangeEvent(identifier));
    }

    public static void init() {
        Perpetuality.LOGGER.info("registering sounds or something");
    }
}
