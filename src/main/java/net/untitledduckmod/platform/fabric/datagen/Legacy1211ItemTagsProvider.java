package net.untitledduckmod.platform.fabric.datagen;

//? fabric {

//? if >= 1.21.1 && < 1.21.11 {

/*import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.untitledduckmod.common.init.ModItems;
import net.untitledduckmod.common.init.ModTags;

import java.util.concurrent.CompletableFuture;

public class Legacy1211ItemTagsProvider extends FabricTagProvider.ItemTagProvider {

    public Legacy1211ItemTagsProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        getOrCreateTagBuilder(ModTags.ItemTags.DUCK_BREEDING_FOOD)
                .add(Items.WHEAT_SEEDS, Items.MELON_SEEDS, Items.PUMPKIN_SEEDS, Items.BEETROOT_SEEDS, Items.PITCHER_POD, Items.TORCHFLOWER_SEEDS)
                .addOptionalTag(cTag("seeds"));
        getOrCreateTagBuilder(ModTags.ItemTags.GOOSE_BREEDING_FOOD)
                .add(Items.WHEAT_SEEDS, Items.MELON_SEEDS, Items.PUMPKIN_SEEDS, Items.BEETROOT_SEEDS, Items.PITCHER_POD, Items.TORCHFLOWER_SEEDS)
                .addOptionalTag(cTag("seeds"));
        getOrCreateTagBuilder(ModTags.ItemTags.DUCK_TAMING_FOOD)
                .addOptionalTag(minecraftTag("fishes"))
                .addOptionalTag(cTag("foods/raw_fish"))
                .addOptionalTag(cTag("foods/cooked_fish"));
        getOrCreateTagBuilder(ModTags.ItemTags.GOOSE_TAMING_FOOD)
                .add(Items.KELP, Items.SEAGRASS);
        getOrCreateTagBuilder(ModTags.ItemTags.DUCK_FOOD)
                .addTag(ModTags.ItemTags.DUCK_BREEDING_FOOD)
                .addTag(ModTags.ItemTags.DUCK_TAMING_FOOD);
        getOrCreateTagBuilder(ModTags.ItemTags.GOOSE_FOOD)
                .addTag(ModTags.ItemTags.GOOSE_BREEDING_FOOD)
                .addTag(ModTags.ItemTags.GOOSE_TAMING_FOOD);
        getOrCreateTagBuilder(cTag("eggs"))
                .add(ModItems.DUCK_EGG.get(), ModItems.GOOSE_EGG.get());
        getOrCreateTagBuilder(minecraftTag("eggs"))
                .add(ModItems.DUCK_EGG.get(), ModItems.GOOSE_EGG.get());
        getOrCreateTagBuilder(cTag("feathers"))
                .add(ModItems.DUCK_FEATHER.get());
        getOrCreateTagBuilder(cTag("foods"))
                .add(ModItems.RAW_DUCK.get(), ModItems.RAW_GOOSE.get());
        getOrCreateTagBuilder(cTag("foods/raw_meat"))
                .add(ModItems.RAW_DUCK.get(), ModItems.RAW_GOOSE.get());
        getOrCreateTagBuilder(cTag("foods/cooked_meat"))
                .add(ModItems.COOKED_DUCK.get(), ModItems.COOKED_GOOSE.get());
        getOrCreateTagBuilder(minecraftTag("meat"))
                .add(ModItems.RAW_DUCK.get(), ModItems.RAW_GOOSE.get(), ModItems.COOKED_DUCK.get(), ModItems.COOKED_GOOSE.get());
    }

    private static TagKey<Item> cTag(String path) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", path));
    }

    private static TagKey<Item> minecraftTag(String path) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("minecraft", path));
    }
}
*///?}
//?}
