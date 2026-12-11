package net.untitledduckmod.platform.fabric.datagen;

//? fabric {

//? if >= 26.1.2 {

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricEntityLootSubProvider;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.EnchantedCountIncreaseFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.functions.SmeltItemFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
//? if >= 26.3 {
import net.minecraft.world.level.storage.loot.providers.number.ints.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.UniformGenerator;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProvider;
//?} else {
/*import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
*///?}
import net.untitledduckmod.common.init.ModEntityTypes;
import net.untitledduckmod.common.init.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModEntityLootProvider extends FabricEntityLootSubProvider {

    protected ModEntityLootProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    public void generate() {
        add(ModEntityTypes.getDuck(), LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(constant(1))
                        .add(LootItem.lootTableItem(ModItems.DUCK_FEATHER.get())
                                .apply(SetItemCountFunction.setCount(uniform(0, 2)))
                                .apply(EnchantedCountIncreaseFunction.lootingMultiplier(lootingSource(), uniformFloat(0.0F, 1.0F)))))
                .withPool(LootPool.lootPool()
                        .setRolls(constant(1))
                        .add(LootItem.lootTableItem(ModItems.RAW_DUCK.get())
                                //? if >= 26.3 {
                                .apply(SmeltItemFunction.smelted().when(Holder.direct(shouldSmeltLoot().build())))
                                //?} else {
                                /*.apply(SmeltItemFunction.smelted().when(shouldSmeltLoot()))
                                *///?}
                                .apply(EnchantedCountIncreaseFunction.lootingMultiplier(lootingSource(), uniformFloat(0.0F, 1.0F))))));
        add(ModEntityTypes.getGoose(), LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(constant(1))
                        .add(LootItem.lootTableItem(ModItems.GOOSE_FOOT.get()))
                        //? if >= 26.3 {
                        .when(Holder.direct(LootItemRandomChanceCondition.randomChance(0.1F).build())))
                        //?} else {
                        /*.when(LootItemRandomChanceCondition.randomChance(0.1F)))
                        *///?}
                .withPool(LootPool.lootPool()
                        .setRolls(constant(1))
                        .add(LootItem.lootTableItem(ModItems.RAW_GOOSE.get())
                                //? if >= 26.3 {
                                .apply(SmeltItemFunction.smelted().when(Holder.direct(shouldSmeltLoot().build())))
                                //?} else {
                                /*.apply(SmeltItemFunction.smelted().when(shouldSmeltLoot()))
                                *///?}
                                .apply(EnchantedCountIncreaseFunction.lootingMultiplier(lootingSource(), uniformFloat(0.0F, 1.0F))))));
    }

    //? if >= 26.3 {
    private Holder<ContextIntProvider> constant(int value) {
        return Holder.direct(new ConstantValue(value));
    }

    private Holder<ContextIntProvider> uniform(int min, int max) {
        return Holder.direct(new UniformGenerator(constant(min), constant(max)));
    }

    private Holder<ContextFloatProvider> uniformFloat(float min, float max) {
        return Holder.direct(new net.minecraft.world.level.storage.loot.providers.number.floats.UniformGenerator(
                Holder.direct(new net.minecraft.world.level.storage.loot.providers.number.floats.ConstantValue(min)),
                Holder.direct(new net.minecraft.world.level.storage.loot.providers.number.floats.ConstantValue(max))));
    }

    private net.minecraft.core.HolderGetter<net.minecraft.world.item.enchantment.Enchantment> lootingSource() {
        return this.enchantments;
    }
    //?} else {
    /*private NumberProvider constant(int value) {
        return ConstantValue.exactly(value);
    }

    private NumberProvider uniform(int min, int max) {
        return UniformGenerator.between(min, max);
    }

    private NumberProvider uniformFloat(float min, float max) {
        return UniformGenerator.between(min, max);
    }

    private HolderLookup.Provider lootingSource() {
        return this.registries;
    }
    *///?}
}
//?}
//?}