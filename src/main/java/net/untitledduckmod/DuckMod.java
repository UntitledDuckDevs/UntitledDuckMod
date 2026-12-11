package net.untitledduckmod;

import net.untitledduckmod.common.CommonSetup;
import net.untitledduckmod.common.init.*;
import net.untitledduckmod.common.platform.Services;

public class DuckMod {

    public static void preInit() {
        Services.CONFIG.setup();
    }

    public static void postInit() {
        //? if < 1.21.1 {
        /*ModPotions.registerRecipes();
        *///?}
    }

    public static void postEntityInit() {
        CommonSetup.setupDispenserProjectile(ModItems.DUCK_EGG.get());
        CommonSetup.setupDispenserProjectile(ModItems.GOOSE_EGG.get());
    }
}