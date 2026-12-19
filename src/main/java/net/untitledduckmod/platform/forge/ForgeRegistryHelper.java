package net.untitledduckmod.platform.forge;

//? forge {

/*import net.minecraft.core.Holder;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraftforge.common.world.ModifiableBiomeInfo;
import net.untitledduckmod.common.entity.CustomSpawnGroup;
import net.untitledduckmod.common.init.ModTags;
import net.untitledduckmod.common.platform.Services;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.untitledduckmod.common.entity.DuckEntity;
import net.untitledduckmod.common.entity.GooseEntity;
import net.untitledduckmod.common.init.ModEntityTypes;
import net.untitledduckmod.common.init.ModItems;
import net.untitledduckmod.common.platform.service.IRegistryHelper;

public class ForgeRegistryHelper implements IRegistryHelper {

    @Override
    public void registerAttributes(Object optionalEvent) {
        if (optionalEvent instanceof EntityAttributeCreationEvent event) {
            event.put(ModEntityTypes.getDuck(), DuckEntity.getDefaultAttributes().add(ForgeMod.SWIM_SPEED.get(), DuckEntity.SWIM_SPEED_MULTIPLIER).build());
            event.put(ModEntityTypes.getGoose(), GooseEntity.getDefaultAttributes().add(ForgeMod.SWIM_SPEED.get(), GooseEntity.SWIM_SPEED_MULTIPLIER).build());
        }
    }

    @Override
    public void setupSpawning(Object optionalEvent) {
        if (optionalEvent instanceof SpawnPlacementRegisterEvent event) {
            event.register(ModEntityTypes.getDuck(), SpawnPlacements.Type.NO_RESTRICTIONS, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DuckEntity::checkDuckSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);
            event.register(ModEntityTypes.getGoose(), SpawnPlacements.Type.NO_RESTRICTIONS, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, GooseEntity::checkGooseSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);
        }
    }

    public static void addBiomeSpawns(Holder<Biome> biome, ModifiableBiomeInfo.BiomeInfo.Builder builder) {
        if (biome.is(ModTags.BiomeTags.DUCK_BIOMES)) {
            builder.getMobSpawnSettings().getSpawner(CustomSpawnGroup.WATERFOWL.spawnGroup).add(
                    new MobSpawnSettings.SpawnerData(ModEntityTypes.getDuck(), Services.CONFIG.duckWeight(), Services.CONFIG.duckMinGroupSize(), Services.CONFIG.duckMaxGroupSize()));
        }
        if (biome.is(ModTags.BiomeTags.GOOSE_BIOMES)) {
            builder.getMobSpawnSettings().getSpawner(CustomSpawnGroup.WATERFOWL.spawnGroup).add(
                    new MobSpawnSettings.SpawnerData(ModEntityTypes.getGoose(), Services.CONFIG.gooseWeight(), Services.CONFIG.gooseMinGroupSize(), Services.CONFIG.gooseMaxGroupSize()));
        }
    }

    @Override
    public void setupItemGroups(Object optionalEvent) {
        if (optionalEvent instanceof BuildCreativeModeTabContentsEvent event) {
            if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
                event.accept(ModItems.DUCK_SPAWN_EGG);
                event.accept(ModItems.GOOSE_SPAWN_EGG);
            } else if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
                event.accept(ModItems.DUCK_EGG);
                event.accept(ModItems.GOOSE_EGG);
                event.accept(ModItems.DUCK_FEATHER);
                event.accept(ModItems.GOOSE_FEATHER);
                event.accept(ModItems.GOOSE_FOOT);
            } else if (event.getTabKey() == CreativeModeTabs.COMBAT) {
                event.accept(ModItems.DUCK_EGG);
                event.accept(ModItems.GOOSE_EGG);
            } else if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
                event.accept(ModItems.RAW_DUCK);
                event.accept(ModItems.COOKED_DUCK);
                event.accept(ModItems.RAW_GOOSE);
                event.accept(ModItems.COOKED_GOOSE);
            } else if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
                event.accept(ModItems.DUCK_SACK);
                event.accept(ModItems.GOOSE_SACK);
                event.accept(ModItems.EMPTY_SACK);
                event.accept(ModItems.DUCK_WHISTLE);
                event.accept(ModItems.GOOSE_WHISTLE);
            }
        }
    }
}
*///?}
