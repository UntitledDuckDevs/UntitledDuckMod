package net.untitledduckmod.platform.fabric.datagen;

//? fabric {

//? if >= 26.1.2 {

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import net.untitledduckmod.common.init.ModItems;
import net.untitledduckmod.common.init.ModTags;
import net.untitledduckmod.common.helper.Ids;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends FabricTagsProvider.ItemTagsProvider {

    public ModItemTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        builder(ModTags.ItemTags.DUCK_BREEDING_FOOD)
                .add(key(Items.WHEAT_SEEDS))
                .add(key(Items.MELON_SEEDS))
                .add(key(Items.PUMPKIN_SEEDS))
                .add(key(Items.BEETROOT_SEEDS))
                .add(key(Items.PITCHER_POD))
                .add(key(Items.TORCHFLOWER_SEEDS))
                .addOptionalTag(cTag("seeds"));
        builder(ModTags.ItemTags.GOOSE_BREEDING_FOOD)
                .add(key(Items.WHEAT_SEEDS))
                .add(key(Items.MELON_SEEDS))
                .add(key(Items.PUMPKIN_SEEDS))
                .add(key(Items.BEETROOT_SEEDS))
                .add(key(Items.PITCHER_POD))
                .add(key(Items.TORCHFLOWER_SEEDS))
                .addOptionalTag(cTag("seeds"));
        builder(ModTags.ItemTags.DUCK_TAMING_FOOD)
                .addOptionalTag(minecraftTag("fishes"))
                .addOptionalTag(cTag("foods/raw_fish"))
                .addOptionalTag(cTag("foods/cooked_fish"));
        builder(ModTags.ItemTags.GOOSE_TAMING_FOOD)
                .add(key(Items.KELP))
                .add(key(Items.SEAGRASS));
        builder(ModTags.ItemTags.DUCK_FOOD)
                .addTag(ModTags.ItemTags.DUCK_BREEDING_FOOD)
                .addTag(ModTags.ItemTags.DUCK_TAMING_FOOD);
        builder(ModTags.ItemTags.GOOSE_FOOD)
                .addTag(ModTags.ItemTags.GOOSE_BREEDING_FOOD)
                .addTag(ModTags.ItemTags.GOOSE_TAMING_FOOD);
        builder(cTag("eggs"))
                .add(key(ModItems.DUCK_EGG.get()))
                .add(key(ModItems.GOOSE_EGG.get()));
        builder(minecraftTag("eggs"))
                .add(key(ModItems.DUCK_EGG.get()))
                .add(key(ModItems.GOOSE_EGG.get()));
        builder(cTag("feathers"))
                .add(key(ModItems.DUCK_FEATHER.get()));
        builder(cTag("foods"))
                .add(key(ModItems.RAW_DUCK.get()))
                .add(key(ModItems.RAW_GOOSE.get()));
        builder(cTag("foods/raw_meat"))
                .add(key(ModItems.RAW_DUCK.get()))
                .add(key(ModItems.RAW_GOOSE.get()));
        builder(cTag("foods/cooked_meat"))
                .add(key(ModItems.COOKED_DUCK.get()))
                .add(key(ModItems.COOKED_GOOSE.get()));
        builder(minecraftTag("meat"))
                .add(key(ModItems.RAW_DUCK.get()))
                .add(key(ModItems.RAW_GOOSE.get()))
                .add(key(ModItems.COOKED_DUCK.get()))
                .add(key(ModItems.COOKED_GOOSE.get()));
    }

    private static net.minecraft.resources.ResourceKey<Item> key(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).orElseThrow();
    }

    private static TagKey<Item> cTag(String path) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", path));
    }

    private static TagKey<Item> minecraftTag(String path) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("minecraft", path));
    }
}
//?}
//?}