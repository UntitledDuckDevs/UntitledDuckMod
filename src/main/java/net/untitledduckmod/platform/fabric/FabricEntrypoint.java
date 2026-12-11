package net.untitledduckmod.platform.fabric;

//? fabric {

import net.fabricmc.api.ModInitializer;
import net.untitledduckmod.DuckMod;
import net.untitledduckmod.common.init.*;
//? if >= 1.21.11 {
import net.untitledduckmod.common.helper.MouthGuiHelper;
import net.untitledduckmod.platform.fabric.FabricMouthGuiHelper;
import net.untitledduckmod.platform.fabric.FabricMenus;
//?}
//? if < 1.21.11 {
/*import net.untitledduckmod.common.helper.MouthGuiHelper;
import net.untitledduckmod.platform.fabric.FabricMouthGuiHelper;
import net.untitledduckmod.platform.fabric.FabricMenus;
*///?}
import net.untitledduckmod.platform.fabric.FabricPotions;
import net.untitledduckmod.common.platform.Services;

public class FabricEntrypoint implements ModInitializer {
    @Override
    public void onInitialize() {
        DuckMod.preInit();
        new ModEntityTypes();
        new ModItems();
        new ModSoundEvents();
        new ModStatusEffects();
        new FabricPotions();
        //? if >= 1.21.11 {
        new FabricMenus();
        //?}
        //? if < 1.21.11 {
        /*new FabricMenus();
        *///?}
        Services.PLATFORM.setupSpawning(null);
        Services.PLATFORM.registerAttributes(null);
        Services.PLATFORM.setupItemGroups(null);
        //? if >= 1.21.11 {
        MouthGuiHelper.INSTANCE = new FabricMouthGuiHelper();
        //?}
        //? if < 1.21.11 {
        /*MouthGuiHelper.INSTANCE = new FabricMouthGuiHelper();
        *///?}
        DuckMod.postInit();
        DuckMod.postEntityInit();
    }
}
//?}