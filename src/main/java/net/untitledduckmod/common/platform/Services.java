package net.untitledduckmod.common.platform;

//? fabric {
import net.untitledduckmod.platform.fabric.FabricRegistryHelper;
import net.untitledduckmod.platform.fabric.FabricUntitledConfig;
//?} neoforge {
/*import net.untitledduckmod.platform.neoforge.NeoForgeRegistryHelper;
import net.untitledduckmod.platform.neoforge.NeoForgeUntitledConfig;
*///?}
//? forge {
/*import net.untitledduckmod.platform.forge.ForgeRegistryHelper;
import net.untitledduckmod.platform.forge.ForgeUntitledConfig;
*///?}
import net.untitledduckmod.common.platform.service.IRegistryHelper;
import net.untitledduckmod.common.platform.service.IUntitledConfig;

public class Services {

    public static final IRegistryHelper PLATFORM = createRegistryHelper();

    public static final IUntitledConfig CONFIG = createConfig();

    private static IRegistryHelper createRegistryHelper() {
        //? fabric {
        return new FabricRegistryHelper();
        //?} neoforge {
        /*return new NeoForgeRegistryHelper();
        *///?}
        //? forge {
        /*return new ForgeRegistryHelper();
        *///?}
    }

    private static IUntitledConfig createConfig() {
        //? fabric {
        return new FabricUntitledConfig();
        //?} neoforge {
        /*return new NeoForgeUntitledConfig();
        *///?}
        //? forge {
        /*return new ForgeUntitledConfig();
        *///?}
    }
}
