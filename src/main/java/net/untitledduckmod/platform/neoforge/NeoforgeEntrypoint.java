package net.untitledduckmod.platform.neoforge;

//? neoforge {

/*import net.untitledduckmod.common.helper.Ids;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.untitledduckmod.DuckMod;
import net.untitledduckmod.common.helper.MouthGuiHelper;
import net.untitledduckmod.platform.neoforge.NeoMouthGuiHelper;
import net.untitledduckmod.platform.neoforge.*;
import net.untitledduckmod.common.platform.Services;
//? if < 1.21.11 {
import net.untitledduckmod.compat.neoforge.incubation.IncubationCompat;
//?}

@Mod(Ids.MOD_ID)
public class NeoforgeEntrypoint {

    public NeoforgeEntrypoint(IEventBus bus) {
        DuckMod.preInit();
        new NeoEntityTypes(bus);
        new NeoItems(bus);
        new NeoSoundEvents(bus);
        new NeoStatusEffects(bus);
        new NeoPotions(bus);
        new NeoBiomeModifier(bus);
        new NeoMenus(bus);
        MouthGuiHelper.INSTANCE = new NeoMouthGuiHelper();
        //? if < 1.21.11 {
        if (IncubationCompat.isLoaded()) {
            new IncubationCompat(bus);
        }
        //?}
    }

    @EventBusSubscriber
    public static class ModSetup {
        @SubscribeEvent
        public static void commonSetup(FMLCommonSetupEvent event) {
            DuckMod.postInit();
            DuckMod.postEntityInit();
        }

        @SubscribeEvent
        public static void spawnSetting(RegisterSpawnPlacementsEvent event) {
            Services.PLATFORM.setupSpawning(event);
        }

        @SubscribeEvent(priority = EventPriority.LOWEST)
        public static void onRegisterAttributes(EntityAttributeCreationEvent event) {
            Services.PLATFORM.registerAttributes(event);
        }

        @SubscribeEvent
        public static void buildContentsOfCreativeModeTab(BuildCreativeModeTabContentsEvent event) {
            Services.PLATFORM.setupItemGroups(event);
        }
    }
}
*///?}