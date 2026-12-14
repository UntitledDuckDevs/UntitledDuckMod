package net.untitledduckmod.platform.fabric.datagen;

//? fabric {

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
//? if >= 26.1.2 {
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableSubProvider;
//?} else {
/*import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableProvider;
*///?}
//? if >= 26.3 {
import net.minecraft.core.Holder;
import net.minecraft.world.level.storage.loot.providers.number.ints.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
//?} else {
/*import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
*///?}
//? if >= 1.21.1 {
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceKey;
import java.util.concurrent.CompletableFuture;
//?} else {
/*import net.minecraft.resources.Identifier;
*///?}
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.untitledduckmod.common.init.ModItems;
import net.untitledduckmod.common.init.ModLootTables;

import java.util.function.BiConsumer;

//? if >= 26.1.2 {
public class ModGameplayLootProvider extends SimpleFabricLootTableSubProvider {
//?} else {
/*public class ModGameplayLootProvider extends SimpleFabricLootTableProvider {
*///?}

    //? if >= 1.21.1 {
    public ModGameplayLootProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, LootContextParamSets.GIFT);
    }

    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> consumer) {
    //?} else {
    /*public ModGameplayLootProvider(FabricPackOutput output) {
        super(output, LootContextParamSets.GIFT);
    }

    @Override
    public void generate(BiConsumer<Identifier, LootTable.Builder> consumer) {
    *///?}
        consumer.accept(ModLootTables.DUCK_LAY, singleItemLoot(ModItems.DUCK_EGG.get()));
        consumer.accept(ModLootTables.GOOSE_LAY, singleItemLoot(ModItems.GOOSE_EGG.get()));
    }

    private LootTable.Builder singleItemLoot(net.minecraft.world.item.Item item) {
        return LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(rolls(1))
                        .add(LootItem.lootTableItem(item)));
    }

    //? if >= 26.3 {
    private Holder<ContextIntProvider> rolls(int value) {
        return Holder.direct(new ConstantValue(value));
    }
    //?} else {
    /*private NumberProvider rolls(int value) {
        return ConstantValue.exactly(value);
    }
    *///?}
}
//?}
