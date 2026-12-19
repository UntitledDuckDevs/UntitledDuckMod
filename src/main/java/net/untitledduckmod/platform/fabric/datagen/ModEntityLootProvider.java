package net.untitledduckmod.platform.fabric.datagen;

//? fabric {

//? if >= 26.1.2 {
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricEntityLootSubProvider;
//?} elif >= 1.21.11 {
/*import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricEntityLootTableProvider;
*///?} else {
/*import net.minecraft.data.loot.EntityLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
*///?}
//? if >= 26.3 {
import net.minecraft.core.Holder;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.UniformGenerator;
//?} else {
/*import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
*///?}
//? if >= 1.21.1 {
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.storage.loot.functions.EnchantedCountIncreaseFunction;
import net.minecraft.world.level.storage.loot.functions.SmeltItemFunction;
import net.untitledduckmod.common.init.ModEntityTypes;
//?} else {
/*import net.minecraft.resources.Identifier;
import net.minecraft.world.level.storage.loot.functions.LootingEnchantFunction;
import net.untitledduckmod.common.helper.Ids;
*///?}
//? if >= 1.21.1 && < 1.21.11 {
/*import net.minecraft.resources.ResourceKey;
*///?}
//? if >= 1.21.11 {
import java.util.concurrent.CompletableFuture;
//?} else {
/*import java.util.function.BiConsumer;
*///?}
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.untitledduckmod.common.init.ModItems;

//? if >= 26.1.2 {
public class ModEntityLootProvider extends FabricEntityLootSubProvider {

    protected ModEntityLootProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }
//?} elif >= 1.21.11 {
/*public class ModEntityLootProvider extends FabricEntityLootTableProvider {

    protected ModEntityLootProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }
*///?} elif >= 1.21.1 {
/*public class ModEntityLootProvider extends EntityLootSubProvider {

    public ModEntityLootProvider(HolderLookup.Provider registries) {
        super(FeatureFlags.REGISTRY.allFlags(), registries);
    }
*///?} else {
/*public class ModEntityLootProvider extends EntityLootSubProvider {

    public ModEntityLootProvider() {
        super(FeatureFlags.REGISTRY.allFlags());
    }
*///?}

    //? if >= 1.21.11 {
    @Override
    public void generate() {
        add(ModEntityTypes.getDuck(), duckLoot());
        add(ModEntityTypes.getGoose(), gooseLoot());
    }
    //?} else {
    /*@Override
    public void generate() {
    }

    @Override
    //? if >= 1.21.1 {
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> consumer) {
        consumer.accept(ModEntityTypes.getDuck().getDefaultLootTable(), duckLoot());
        consumer.accept(ModEntityTypes.getGoose().getDefaultLootTable(), gooseLoot());
    }
    //?} else {
    public void generate(BiConsumer<Identifier, LootTable.Builder> consumer) {
        consumer.accept(Ids.mod("entities/duck"), duckLoot());
        consumer.accept(Ids.mod("entities/goose"), gooseLoot());
    }
    //?}
    *///?}

    private LootTable.Builder duckLoot() {
        return LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(constant(1))
                        .add(LootItem.lootTableItem(ModItems.DUCK_FEATHER.get())
                                .apply(SetItemCountFunction.setCount(uniform(0, 2)))
                                .apply(looting(0.0F, 1.0F))))
                .withPool(LootPool.lootPool()
                        .setRolls(constant(1))
                        .add(cookedDrop(ModItems.RAW_DUCK.get())));
    }

    private LootTable.Builder gooseLoot() {
        var footEntry = LootItem.lootTableItem(ModItems.GOOSE_FOOT.get());
        //? if >= 26.3 {
        footEntry.when(Holder.direct(LootItemRandomChanceCondition.randomChance(0.1F).build()));
        //?} else {
        /*footEntry.when(LootItemRandomChanceCondition.randomChance(0.1F));
        *///?}
        return LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(constant(1))
                        .add(footEntry))
                .withPool(LootPool.lootPool()
                        .setRolls(constant(1))
                        .add(LootItem.lootTableItem(ModItems.GOOSE_FEATHER.get())
                                .apply(SetItemCountFunction.setCount(uniform(0, 2)))
                                .apply(looting(0.0F, 1.0F))))
                .withPool(LootPool.lootPool()
                        .setRolls(constant(1))
                        .add(cookedDrop(ModItems.RAW_GOOSE.get())));
    }

    private LootPoolEntryContainer.Builder<?> cookedDrop(Item item) {
        var entry = LootItem.lootTableItem(item);
        //? if >= 26.3 {
        entry.apply(SmeltItemFunction.smelted().when(Holder.direct(shouldSmeltLoot().build())));
        //?} elif >= 1.21.1 {
        /*entry.apply(SmeltItemFunction.smelted().when(shouldSmeltLoot()));
        *///?}
        return entry.apply(looting(0.0F, 1.0F));
    }

    private LootItemFunction.Builder looting(float min, float max) {
        //? if >= 26.3 {
        return EnchantedCountIncreaseFunction.lootingMultiplier(this.enchantments, uniformFloat(min, max));
        //?} elif >= 1.21.1 {
        /*return EnchantedCountIncreaseFunction.lootingMultiplier(this.registries, uniformFloat(min, max));
        *///?} else {
        /*return LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(min, max));
        *///?}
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
    *///?}
}
//?}
