package net.untitledduckmod.platform.fabric.datagen;

//? fabric {

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class FabricDataGeneratorEntrypoint implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator) {
        FabricDataGenerator.Pack pack = generator.createPack();
        //? if >= 26.3 {
        pack.addProvider(ModRecipeProvider::new);
        //?} elif >= 1.21.11 {
        /*pack.addProvider(LegacyRecipeProvider::new);
        *///?} elif >= 1.21.1 {
        /*pack.addProvider(Legacy1211RecipeProvider::new);
        *///?} elif >= 1.20.1 {
        /*pack.addProvider(Legacy1201RecipeProvider::new);
        *///?}
        //? if >= 26.1.2 {
        pack.addProvider(ModEntityLootProvider::new);
        pack.addProvider(ModGameplayLootProvider::new);
        pack.addProvider(ModBlockTagsProvider::new);
        pack.addProvider(ModItemTagsProvider::new);
        pack.addProvider(ModBiomeTagsProvider::new);
        //?} elif >= 1.21.11 {
        /*pack.addProvider(LegacyEntityLootProvider::new);
        pack.addProvider(LegacyGameplayLootProvider::new);
        pack.addProvider(LegacyBlockTagsProvider::new);
        pack.addProvider(LegacyItemTagsProvider::new);
        pack.addProvider(LegacyBiomeTagsProvider::new);
        *///?} elif >= 1.21.1 {
        /*pack.addProvider((output, registries) -> new net.minecraft.data.loot.LootTableProvider(output, java.util.Set.of(),
                java.util.List.of(new net.minecraft.data.loot.LootTableProvider.SubProviderEntry(Legacy1211EntityLootProvider::new, net.minecraft.world.level.storage.loot.parameters.LootContextParamSets.ENTITY)),
                registries));
        pack.addProvider(Legacy1211GameplayLootProvider::new);
        pack.addProvider(Legacy1211BlockTagsProvider::new);
        pack.addProvider(Legacy1211ItemTagsProvider::new);
        pack.addProvider(Legacy1211BiomeTagsProvider::new);
        *///?} elif >= 1.20.1 {
        /*pack.addProvider((net.fabricmc.fabric.api.datagen.v1.FabricDataOutput output) -> new net.minecraft.data.loot.LootTableProvider(output, java.util.Set.of(),
                java.util.List.of(new net.minecraft.data.loot.LootTableProvider.SubProviderEntry(Legacy1201EntityLootProvider::new, net.minecraft.world.level.storage.loot.parameters.LootContextParamSets.ENTITY))));
        pack.addProvider(Legacy1201GameplayLootProvider::new);
        pack.addProvider(Legacy1201BlockTagsProvider::new);
        pack.addProvider(Legacy1201ItemTagsProvider::new);
        pack.addProvider(Legacy1201BiomeTagsProvider::new);
        *///?}
    }
}
//?}
