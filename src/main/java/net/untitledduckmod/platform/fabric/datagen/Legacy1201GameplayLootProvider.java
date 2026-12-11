package net.untitledduckmod.platform.fabric.datagen;

//? fabric {

//? if >= 1.20.1 && < 1.21.1 {

/*import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.untitledduckmod.common.init.ModItems;
import net.untitledduckmod.common.init.ModLootTables;

import java.util.function.BiConsumer;

public class Legacy1201GameplayLootProvider extends SimpleFabricLootTableProvider {

    public Legacy1201GameplayLootProvider(FabricDataOutput output) {
        super(output, LootContextParamSets.GIFT);
    }

    @Override
    public void generate(BiConsumer<Identifier, LootTable.Builder> consumer) {
        consumer.accept(ModLootTables.DUCK_LAY, LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(ModItems.DUCK_EGG.get()))));
        consumer.accept(ModLootTables.GOOSE_LAY, LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(ModItems.GOOSE_EGG.get()))));
    }
}
*///?}
//?}
