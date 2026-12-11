package net.untitledduckmod.common.init;

import net.untitledduckmod.common.helper.Ids;
//? if < 1.21.1 {
/*import net.untitledduckmod.mixin.PotionBrewingInvoker;
*///?}

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;
//? if < 26.3 {
/*import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.alchemy.Potions;
*///?}
import net.minecraft.world.item.alchemy.Potion;


import java.util.function.Supplier;

public class ModPotions {

    public static Holder<Potion> INTIMIDATION;

    public static Holder<Potion> LONG_INTIMIDATION;

    public ModPotions() {
        INTIMIDATION = registerPotion("intimidation", () -> new Potion("intimidation", new MobEffectInstance(ModStatusEffects.intimidation, 3600)));
        LONG_INTIMIDATION = registerPotion("long_intimidation", () -> new Potion("intimidation", new MobEffectInstance(ModStatusEffects.intimidation, 9600)));
    }

    public Holder<Potion> registerPotion(String name, Supplier<Potion> potion) {
        return Registry.registerForHolder(BuiltInRegistries.POTION, Ids.mod(name), potion.get());
    }

    //? if >= 1.21.1 && < 26.3 {
    /*public static void registerRecipes(PotionBrewing.Builder builder) {
        builder.addMix(Potions.AWKWARD, ModItems.GOOSE_FOOT.get(), INTIMIDATION);
        builder.addMix(INTIMIDATION, Items.REDSTONE, LONG_INTIMIDATION);
    }
    *///?} else if < 1.21.1 {
    /*public static void registerRecipes() {
        PotionBrewingInvoker.addMix(Potions.AWKWARD, ModItems.GOOSE_FOOT.get(), INTIMIDATION.value());
        PotionBrewingInvoker.addMix(INTIMIDATION.value(), Items.REDSTONE, LONG_INTIMIDATION.value());
    }
    *///?}
}