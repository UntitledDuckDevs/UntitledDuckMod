package net.untitledduckmod.platform.forge;

//? forge {

/*import net.untitledduckmod.common.helper.Ids;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.untitledduckmod.DuckMod;
import net.untitledduckmod.compat.forge.incubation.IncubationCompat;
import net.untitledduckmod.common.init.ModPotions;
import net.untitledduckmod.common.init.ModStatusEffects;
import net.untitledduckmod.common.helper.MouthGuiHelper;
import net.untitledduckmod.common.platform.Services;

@Mod(Ids.MOD_ID)
public class ForgeEntrypoint {

    public ForgeEntrypoint() {
        DuckMod.preInit();
        IEventBus eventBus = FMLJavaModLoadingContext.get().getModEventBus();
        new ForgeEntityTypes(eventBus);
        new ForgeItems(eventBus);
        new ForgeSoundEvents(eventBus);
        new ForgeStatusEffects(eventBus);
        new ForgePotions(eventBus);
        new ForgeMenus(eventBus);
        ForgeBiomeModifier.BIOME_MODIFIERS.register(eventBus);
        new IncubationCompat(eventBus);
        MouthGuiHelper.INSTANCE = new ForgeMouthGuiHelper();
    }

    @Mod.EventBusSubscriber(modid = Ids.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class ModEvents {
        @SubscribeEvent
        public static void commonSetup(FMLCommonSetupEvent event) {
            ModStatusEffects.intimidation = ForgeStatusEffects.INTIMIDATION.get();
            ModPotions.INTIMIDATION = ForgePotions.INTIMIDATION.getHolder().orElseThrow();
            ModPotions.LONG_INTIMIDATION = ForgePotions.LONG_INTIMIDATION.getHolder().orElseThrow();
            DuckMod.postInit();
            DuckMod.postEntityInit();
        }

        @SubscribeEvent
        public static void registerAttributes(EntityAttributeCreationEvent event) {
            Services.PLATFORM.registerAttributes(event);
        }

        @SubscribeEvent
        public static void registerSpawnPlacements(SpawnPlacementRegisterEvent event) {
            Services.PLATFORM.setupSpawning(event);
        }

        @SubscribeEvent
        public static void buildCreativeTabs(BuildCreativeModeTabContentsEvent event) {
            Services.PLATFORM.setupItemGroups(event);
        }
    }
}
*///?}
