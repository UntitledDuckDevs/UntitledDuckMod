package net.untitledduckmod.platform.fabric.datagen;

//? fabric {

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
//? if < 1.21.11 {
/*import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

import java.util.List;
import java.util.Set;
*///?}

public class FabricDataGeneratorEntrypoint implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator) {
        FabricDataGenerator.Pack pack = generator.createPack();
        pack.addProvider(ModRecipeProvider::new);
        //? if >= 1.21.11 {
        pack.addProvider(ModEntityLootProvider::new);
        //?} elif >= 1.21.1 {
        /*pack.addProvider((output, registries) -> new LootTableProvider(output, Set.of(),
                List.of(new LootTableProvider.SubProviderEntry(ModEntityLootProvider::new, LootContextParamSets.ENTITY)),
                registries));
        *///?} else {
        /*pack.addProvider((FabricPackOutput output) -> new LootTableProvider(output, Set.of(),
                List.of(new LootTableProvider.SubProviderEntry(ModEntityLootProvider::new, LootContextParamSets.ENTITY))));
        *///?}
        pack.addProvider(ModGameplayLootProvider::new);
        pack.addProvider(ModBlockTagsProvider::new);
        pack.addProvider(ModItemTagsProvider::new);
        pack.addProvider(ModBiomeTagsProvider::new);
    }
}
//?}
