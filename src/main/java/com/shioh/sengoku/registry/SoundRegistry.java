package com.shioh.sengoku.registry;

import com.shioh.sengoku.Constants;
import com.shioh.sengoku.registry.helper.Reggie;
import com.shioh.sengoku.registry.helper.Reginald;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;

public class SoundRegistry {
    private static final Reginald REGISTRARS = new Reginald();
    private static final Reggie<SoundEvent> SOUND_REGISTRAR = REGISTRARS.get(Registries.SOUND_EVENT);

    public static final SoundEvent POSTURE_BREAK = register("posture_break");
    public static final SoundEvent GIANT_FOOTSTEPS = register("giant_footsteps"); // ✅ new sound

    private static SoundEvent register(String name) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, name);
        return SOUND_REGISTRAR.register(name, () -> SoundEvent.createVariableRangeEvent(id)).get();
    }

    public static void init() {
        // force class load
    }
}
