package net.untitledduckmod.platform.forge;

//? forge {

/*import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.untitledduckmod.common.effect.IntimidationStatusEffect;
import net.untitledduckmod.common.helper.Ids;

public class ForgeStatusEffects {
    private static final DeferredRegister<MobEffect> STATUS_EFFECTS = DeferredRegister.create(Registries.MOB_EFFECT, Ids.MOD_ID);
    public static final RegistryObject<MobEffect> INTIMIDATION = STATUS_EFFECTS.register("intimidation", IntimidationStatusEffect::new);

    public ForgeStatusEffects(IEventBus eventBus) {
        STATUS_EFFECTS.register(eventBus);
    }
}
*///?}
