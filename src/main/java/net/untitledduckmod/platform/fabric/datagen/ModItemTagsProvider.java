package net.untitledduckmod.platform.fabric.datagen;

//? fabric {

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
//? if >= 26.1.2 {
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.registries.BuiltInRegistries;
//?} else {
/*import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
*///?}
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.untitledduckmod.common.init.ModItems;
import net.untitledduckmod.common.init.ModTags;
import net.untitledduckmod.common.helper.Ids;

import java.util.concurrent.CompletableFuture;

//? if >= 26.1.2 {
public class ModItemTagsProvider extends FabricTagsProvider.ItemTagsProvider {
//?} else {
/*public class ModItemTagsProvider extends FabricTagProvider.ItemTagProvider {
*///?}

    public ModItemTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        addBreedingFood(ModTags.ItemTags.DUCK_BREEDING_FOOD);
        addBreedingFood(ModTags.ItemTags.GOOSE_BREEDING_FOOD);
        addOptionalTags(ModTags.ItemTags.DUCK_TAMING_FOOD, minecraftTag("fishes"), cTag("foods/raw_fish"), cTag("foods/cooked_fish"));
        addItems(ModTags.ItemTags.GOOSE_TAMING_FOOD, Items.KELP, Items.SEAGRASS);
        addTags(ModTags.ItemTags.DUCK_FOOD, ModTags.ItemTags.DUCK_BREEDING_FOOD, ModTags.ItemTags.DUCK_TAMING_FOOD);
        addTags(ModTags.ItemTags.GOOSE_FOOD, ModTags.ItemTags.GOOSE_BREEDING_FOOD, ModTags.ItemTags.GOOSE_TAMING_FOOD);
        addItems(cTag("eggs"), ModItems.DUCK_EGG.get(), ModItems.GOOSE_EGG.get());
        addItems(minecraftTag("eggs"), ModItems.DUCK_EGG.get(), ModItems.GOOSE_EGG.get());
        addItems(ModTags.ItemTags.FEATHERS, ModItems.DUCK_FEATHER.get(), ModItems.GOOSE_FEATHER.get());
        addItems(cTag("foods"), ModItems.RAW_DUCK.get(), ModItems.RAW_GOOSE.get());
        addItems(ModTags.ItemTags.RAW_MEAT, ModItems.RAW_DUCK.get(), ModItems.RAW_GOOSE.get());
        addItems(ModTags.ItemTags.COOKED_MEAT, ModItems.COOKED_DUCK.get(), ModItems.COOKED_GOOSE.get());
        addItems(minecraftTag("meat"), ModItems.RAW_DUCK.get(), ModItems.RAW_GOOSE.get(), ModItems.COOKED_DUCK.get(), ModItems.COOKED_GOOSE.get());
    }

    private void addBreedingFood(TagKey<Item> tag) {
        addItems(tag, Items.WHEAT_SEEDS, Items.MELON_SEEDS, Items.PUMPKIN_SEEDS, Items.BEETROOT_SEEDS, Items.PITCHER_POD, Items.TORCHFLOWER_SEEDS);
        addOptionalTags(tag, cTag("seeds"));
    }

    private void addItems(TagKey<Item> tag, Item... items) {
        //? if >= 26.1.2 {
        var b = builder(tag);
        for (Item item : items) {
            b.add(BuiltInRegistries.ITEM.getResourceKey(item).orElseThrow());
        }
        //?} elif >= 1.21.11 {
        /*valueLookupBuilder(tag).add(items);
        *///?} else {
        /*getOrCreateTagBuilder(tag).add(items);
        *///?}
    }

    @SafeVarargs
    private void addTags(TagKey<Item> tag, TagKey<Item>... subTags) {
        //? if >= 1.21.11 {
        var b = builder(tag);
        //?} else {
        /*var b = getOrCreateTagBuilder(tag);
        *///?}
        for (TagKey<Item> subTag : subTags) {
            b.addTag(subTag);
        }
    }

    @SafeVarargs
    private void addOptionalTags(TagKey<Item> tag, TagKey<Item>... subTags) {
        //? if >= 26.1.2 {
        var b = builder(tag);
        //?} elif >= 1.21.11 {
        /*var b = valueLookupBuilder(tag);
        *///?} else {
        /*var b = getOrCreateTagBuilder(tag);
        *///?}
        for (TagKey<Item> subTag : subTags) {
            b.addOptionalTag(subTag);
        }
    }

    private static TagKey<Item> cTag(String path) {
        return TagKey.create(Registries.ITEM, Ids.of("c", path));
    }

    private static TagKey<Item> minecraftTag(String path) {
        return TagKey.create(Registries.ITEM, Ids.mc(path));
    }
}
//?}
