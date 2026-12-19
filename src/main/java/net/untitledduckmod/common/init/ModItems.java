package net.untitledduckmod.common.init;

import net.untitledduckmod.common.helper.Ids;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
//? if < 26.1.2 {
import net.minecraft.world.item.Items;
//?}
import net.minecraft.world.item.SpawnEggItem;

import net.untitledduckmod.common.item.SackItem;
import net.untitledduckmod.common.item.WaterfowlEggItem;
import net.untitledduckmod.common.item.WhistleItem;

import java.util.function.Function;
import java.util.function.Supplier;

public class ModItems {
    // Duck
    public static Supplier<Item> DUCK_SPAWN_EGG;
    public static Supplier<Item> DUCK_EGG;
    public static Supplier<Item> RAW_DUCK;
    public static Supplier<Item> COOKED_DUCK;
    public static Supplier<Item> DUCK_FEATHER;
    public static Supplier<Item> DUCK_SACK;
    public static Supplier<Item> DUCK_WHISTLE;
    // Goose
    public static Supplier<Item> GOOSE_SPAWN_EGG;
    public static Supplier<Item> GOOSE_EGG;
    public static Supplier<Item> GOOSE_FEATHER;
    public static Supplier<Item> RAW_GOOSE;
    public static Supplier<Item> COOKED_GOOSE;
    public static Supplier<Item> GOOSE_FOOT;
    public static Supplier<Item> GOOSE_SACK;
    public static Supplier<Item> GOOSE_WHISTLE;
    public static Supplier<Item> EMPTY_SACK;

    public ModItems() {
        // Food
        RAW_DUCK = registerItem("raw_duck", Item::new, () -> new Item.Properties().food(food(2, 0.4F)));
        COOKED_DUCK = registerItem("cooked_duck", Item::new, () -> new Item.Properties().food(food(6, 0.8F)));
        RAW_GOOSE = registerItem("raw_goose", Item::new, () -> new Item.Properties().food(food(3, 0.6F)));
        COOKED_GOOSE = registerItem("cooked_goose", Item::new, () -> new Item.Properties().food(food(8, 1.0F)));
        // Item
        DUCK_EGG = registerItem("duck_egg", (Properties) -> new WaterfowlEggItem(Properties, ModEntityTypes::getDuckEgg, ModEntityTypes::getDuck), ModItems::eggProperties);
        DUCK_FEATHER = registerItem("duck_feather", Item::new, Item.Properties::new);
        DUCK_SACK = registerItem("duck_sack", properties -> new SackItem(properties, SackItem.Type.DUCK), Item.Properties::new);
        DUCK_WHISTLE = registerItem("duck_whistle", properties -> new WhistleItem(properties, WhistleItem.Type.DUCK), () -> new Item.Properties().stacksTo(1));
        GOOSE_EGG = registerItem("goose_egg", (Properties) -> new WaterfowlEggItem(Properties, ModEntityTypes::getGooseEgg, ModEntityTypes::getGoose), ModItems::eggProperties);
        GOOSE_FEATHER = registerItem("goose_feather", Item::new, Item.Properties::new);
        GOOSE_FOOT = registerItem("goose_foot", Item::new, Item.Properties::new);
        GOOSE_SACK = registerItem("goose_sack", properties -> new SackItem(properties, SackItem.Type.GOOSE), Item.Properties::new);
        GOOSE_WHISTLE = registerItem("goose_whistle", properties -> new WhistleItem(properties, WhistleItem.Type.GOOSE), () -> new Item.Properties().stacksTo(1));
        EMPTY_SACK = registerItem("empty_sack", Item::new, Item.Properties::new);
        // Spawn Egg
        DUCK_SPAWN_EGG = registerSpawnEggItem("duck_spawn_egg", ModEntityTypes.DUCK);
        GOOSE_SPAWN_EGG = registerSpawnEggItem("goose_spawn_egg", ModEntityTypes.GOOSE);
    }

    private static Item.Properties eggProperties() {
        //? if >= 26.4.1 {
        /*return new Item.Properties().stacksTo(16).dispensed(net.minecraft.core.dispenser.DispenseBehaviorIds.DEFAULT_PROJECTILE);
        *///?} else {
        return new Item.Properties().stacksTo(16);
        //?}
    }

    private static FoodProperties food(int nutrition, float saturation) {
        //? if >= 1.21.1 {
        return new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation).build();
        //?} else {
        /*return new FoodProperties.Builder().nutrition(nutrition).saturationMod(saturation).build();
        *///?}
    }

    public Supplier<Item> registerItem(String name, Function<Item.Properties, Item> factory, Supplier<Item.Properties> properties)
    {
        //? if >= 26.1.2 {
        var key = ResourceKey.create(Registries.ITEM, Ids.mod(name));
        var item =  Registry.register(BuiltInRegistries.ITEM, key, factory.apply(properties.get().setId(key)));
        return () -> item;
        //?} elif >= 1.21.11 {
        /*var item = Items.registerItem(ResourceKey.create(Registries.ITEM, Ids.mod(name)), factory, properties.get());
        return () -> item;
        *///?} else {
        /*var item = Registry.register(BuiltInRegistries.ITEM, Ids.mod(name), factory.apply(properties.get()));
        return () -> item;
        *///?}
    }

    public Supplier<Item> registerSpawnEggItem(
            String name, Supplier<? extends EntityType<? extends Mob>> type
    ) {
        //? if >= 26.4.1 {
        /*return registerItem(name, SpawnEggItem::new, () -> new Item.Properties().component(net.minecraft.core.component.DataComponents.ENTITY_DATA, net.minecraft.world.item.component.TypedEntityData.of(type.get(), new net.minecraft.nbt.CompoundTag())));
        *///?} elif >= 1.21.11 {
        return registerItem(name, SpawnEggItem::new, () -> new Item.Properties().spawnEgg(type.get()));
        //?} else {
        /*int highlight = name.startsWith("duck") ? 0x17a300 : 0xffe100;
        return registerItem(name, properties -> new SpawnEggItem(type.get(), 0xd0c0c0, highlight, properties), Item.Properties::new);
        *///?}
    }

}
