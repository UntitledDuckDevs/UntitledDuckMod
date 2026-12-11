package net.untitledduckmod.platform.forge;

//? forge {

/*import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.untitledduckmod.common.helper.Ids;
import net.untitledduckmod.common.init.ModSoundEvents;

import java.util.function.Supplier;

public class ForgeSoundEvents extends ModSoundEvents {
    private static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(Registries.SOUND_EVENT, Ids.MOD_ID);

    public ForgeSoundEvents(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }

    @Override
    public Supplier<SoundEvent> registerSoundEvent(String name) {
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(Ids.mod(name)));
    }
}
*///?}
