package net.untitledduckmod.common.init;

import net.untitledduckmod.common.helper.Ids;

//? if >= 1.21.1 {
import net.minecraft.core.Holder;
//?}
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;

import net.untitledduckmod.common.effect.IntimidationStatusEffect;

import java.util.function.Supplier;

public class ModStatusEffects {
    //? if >= 1.21.1 {
    public static Holder<MobEffect> intimidation;
    //?} else {
    /*public static MobEffect intimidation;
    *///?}

    public ModStatusEffects() {
        intimidation = registerStatusEffect("intimidation", IntimidationStatusEffect::new);
    }

    //? if >= 1.21.1 {
    public Holder<MobEffect> registerStatusEffect(String name, Supplier<MobEffect> statusEffect) {
        return Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, Ids.mod(name), statusEffect.get());
    }
    //?} else {
    /*public MobEffect registerStatusEffect(String name, Supplier<MobEffect> statusEffect) {
        return Registry.register(BuiltInRegistries.MOB_EFFECT, Ids.mod(name), statusEffect.get());
    }
    *///?}
}

