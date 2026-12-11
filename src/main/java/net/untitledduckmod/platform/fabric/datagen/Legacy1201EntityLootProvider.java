package net.untitledduckmod.platform.fabric.datagen;

import net.untitledduckmod.common.helper.Ids;

//? fabric {

//? if >= 1.20.1 && < 1.21.1 {

/*import net.minecraft.data.loot.EntityLootSubProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.LootingEnchantFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.untitledduckmod.common.init.ModItems;

import java.util.function.BiConsumer;

public class Legacy1201EntityLootProvider extends EntityLootSubProvider {

    public Legacy1201EntityLootProvider() {
        super(FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    public void generate() {
    }

    @Override
    public void generate(BiConsumer<Identifier, LootTable.Builder> consumer) {
        consumer.accept(Ids.mod("entities/duck"), LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(ModItems.DUCK_FEATHER.get())
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(0, 2)))
                                .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(0, 1)))))
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(ModItems.RAW_DUCK.get())
                                .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(0, 1))))));
        consumer.accept(Ids.mod("entities/goose"), LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(ModItems.GOOSE_FOOT.get()))
                        .when(LootItemRandomChanceCondition.randomChance(0.1F)))
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(ModItems.RAW_GOOSE.get())
                                .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(0, 1))))));
    }
}
*///?}
//?}
