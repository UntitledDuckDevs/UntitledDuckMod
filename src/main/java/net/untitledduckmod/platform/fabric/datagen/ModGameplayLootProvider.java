package net.untitledduckmod.platform.fabric.datagen;

//? fabric {

//? if >= 26.1.2 {

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableSubProvider;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
//? if >= 26.3 {
import net.minecraft.world.level.storage.loot.providers.number.ints.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
//?} else {
/*import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
*///?}
import net.untitledduckmod.common.init.ModItems;
import net.untitledduckmod.common.init.ModLootTables;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class ModGameplayLootProvider extends SimpleFabricLootTableSubProvider {

    public ModGameplayLootProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, LootContextParamSets.GIFT);
    }

    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> consumer) {
        consumer.accept(ModLootTables.DUCK_LAY, LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(rolls(1))
                        .add(LootItem.lootTableItem(ModItems.DUCK_EGG.get()))));
        consumer.accept(ModLootTables.GOOSE_LAY, LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(rolls(1))
                        .add(LootItem.lootTableItem(ModItems.GOOSE_EGG.get()))));
    }

    //? if >= 26.3 {
    private Holder<ContextIntProvider> rolls(int value) {
        return Holder.direct((ContextIntProvider) new ConstantValue(value));
    }
    //?} else {
    /*private NumberProvider rolls(int value) {
        return ConstantValue.exactly(value);
    }
    *///?}
}
//?}
//?}
