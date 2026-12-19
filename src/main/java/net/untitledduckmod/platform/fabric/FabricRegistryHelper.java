package net.untitledduckmod.platform.fabric;

//? fabric {

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
//? if >= 26.1.2 {
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
//?} else {
/*import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
*///?}
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
//? if >= 1.21.1 {
import net.minecraft.world.entity.SpawnPlacementTypes;
//?}
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.levelgen.Heightmap;
import net.untitledduckmod.common.entity.CustomSpawnGroup;
import net.untitledduckmod.common.entity.DuckEntity;
import net.untitledduckmod.common.entity.GooseEntity;
import net.untitledduckmod.common.init.ModEntityTypes;
import net.untitledduckmod.common.init.ModItems;
import net.untitledduckmod.common.init.ModTags;
import net.untitledduckmod.common.platform.Services;
import net.untitledduckmod.common.platform.service.IRegistryHelper;

import java.util.function.Consumer;

public class FabricRegistryHelper implements IRegistryHelper {
    public void registerAttributes(Object optionalEvent) {
        FabricDefaultAttributeRegistry.register(ModEntityTypes.getDuck(), DuckEntity.getDefaultAttributes());
        FabricDefaultAttributeRegistry.register(ModEntityTypes.getGoose(), GooseEntity.getDefaultAttributes());
    }

    public void setupSpawning(Object optionalEvent) {
        //? if >= 1.21.1 {
        var placement = SpawnPlacementTypes.NO_RESTRICTIONS;
        //?} else {
        /*var placement = SpawnPlacements.Type.NO_RESTRICTIONS;
        *///?}
        SpawnPlacements.register(ModEntityTypes.getDuck(), placement, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DuckEntity::checkDuckSpawnRules);
        SpawnPlacements.register(ModEntityTypes.getGoose(), placement, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, GooseEntity::checkGooseSpawnRules);
        // BiomeModifications is experimental but approved
        BiomeModifications.addSpawn(context -> context.hasTag(ModTags.BiomeTags.DUCK_BIOMES), CustomSpawnGroup.WATERFOWL.spawnGroup, ModEntityTypes.getDuck(),
                Services.CONFIG.duckWeight(),
                Services.CONFIG.duckMinGroupSize(),
                Services.CONFIG.duckMaxGroupSize());
        BiomeModifications.addSpawn(context -> context.hasTag(ModTags.BiomeTags.GOOSE_BIOMES), CustomSpawnGroup.WATERFOWL.spawnGroup, ModEntityTypes.getGoose(),
                Services.CONFIG.gooseWeight(),
                Services.CONFIG.gooseMinGroupSize(),
                Services.CONFIG.gooseMaxGroupSize());
    }

    public void setupItemGroups(Object optionalEvent) {
        modifyTab(CreativeModeTabs.SPAWN_EGGS, content -> {
            content.accept(ModItems.DUCK_SPAWN_EGG.get());
            content.accept(ModItems.GOOSE_SPAWN_EGG.get());
        });
        //? if >= 26.1.2 {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(content -> {
            content.insertAfter(Items.BLUE_EGG, ModItems.DUCK_EGG.get());
            content.insertAfter(Items.BLUE_EGG, ModItems.GOOSE_EGG.get());
            content.accept(ModItems.DUCK_FEATHER.get());
            content.accept(ModItems.GOOSE_FEATHER.get());
            content.accept(ModItems.GOOSE_FOOT.get());
        });
        //?} else {
        /*modifyTab(CreativeModeTabs.INGREDIENTS, content -> {
            content.accept(ModItems.DUCK_EGG.get());
            content.accept(ModItems.GOOSE_EGG.get());
            content.accept(ModItems.DUCK_FEATHER.get());
            content.accept(ModItems.GOOSE_FEATHER.get());
            content.accept(ModItems.GOOSE_FOOT.get());
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(content -> {
            //? if >= 1.21.11 {
            content.addAfter(Items.BLUE_EGG, ModItems.DUCK_EGG.get());
            content.addAfter(Items.BLUE_EGG, ModItems.GOOSE_EGG.get());
            //?} else {
            content.accept(ModItems.DUCK_EGG.get());
            content.accept(ModItems.GOOSE_EGG.get());
            //?}
        });
        *///?}
        modifyTab(CreativeModeTabs.FOOD_AND_DRINKS, content -> {
            content.accept(ModItems.RAW_DUCK.get());
            content.accept(ModItems.COOKED_DUCK.get());
            content.accept(ModItems.RAW_GOOSE.get());
            content.accept(ModItems.COOKED_GOOSE.get());
        });
        modifyTab(CreativeModeTabs.TOOLS_AND_UTILITIES, content -> {
            content.accept(ModItems.DUCK_SACK.get());
            content.accept(ModItems.GOOSE_SACK.get());
            content.accept(ModItems.EMPTY_SACK.get());
            content.accept(ModItems.DUCK_WHISTLE.get());
            content.accept(ModItems.GOOSE_WHISTLE.get());
        });
    }

    private static void modifyTab(ResourceKey<CreativeModeTab> tab, Consumer<CreativeModeTab.Output> action) {
        //? if >= 26.1.2 {
        CreativeModeTabEvents.modifyOutputEvent(tab).register(action::accept);
        //?} else {
        /*ItemGroupEvents.modifyEntriesEvent(tab).register(action::accept);
        *///?}
    }
}
//?}
