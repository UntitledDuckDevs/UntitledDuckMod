package net.untitledduckmod.platform.forge;

//? forge {

/*import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.untitledduckmod.common.helper.Ids;

public class ForgePotions {
    private static final DeferredRegister<Potion> POTIONS = DeferredRegister.create(Registries.POTION, Ids.MOD_ID);
    public static final RegistryObject<Potion> INTIMIDATION = POTIONS.register("intimidation", () -> new Potion("intimidation", new MobEffectInstance(ForgeStatusEffects.INTIMIDATION.get(), 3600)));
    public static final RegistryObject<Potion> LONG_INTIMIDATION = POTIONS.register("long_intimidation", () -> new Potion("intimidation", new MobEffectInstance(ForgeStatusEffects.INTIMIDATION.get(), 9600)));

    public ForgePotions(IEventBus eventBus) {
        POTIONS.register(eventBus);
    }
}
*///?}
