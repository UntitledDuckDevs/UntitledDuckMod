package net.untitledduckmod.platform.fabric.datagen;

//? fabric {

//? if >= 1.20.1 && < 1.21.1 {

/*import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;

public class Legacy1201ItemTagsProvider extends FabricTagProvider.ItemTagProvider {

    public Legacy1201ItemTagsProvider(net.fabricmc.fabric.api.datagen.v1.FabricDataOutput output, java.util.concurrent.CompletableFuture<net.minecraft.core.HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void addTags(net.minecraft.core.HolderLookup.Provider registries) {
        getOrCreateTagBuilder(net.untitledduckmod.common.init.ModTags.ItemTags.DUCK_BREEDING_FOOD)
                .add(net.minecraft.world.item.Items.WHEAT_SEEDS, net.minecraft.world.item.Items.MELON_SEEDS, net.minecraft.world.item.Items.PUMPKIN_SEEDS, net.minecraft.world.item.Items.BEETROOT_SEEDS, net.minecraft.world.item.Items.PITCHER_POD, net.minecraft.world.item.Items.TORCHFLOWER_SEEDS)
                .addOptionalTag(cTag("seeds"));
        getOrCreateTagBuilder(net.untitledduckmod.common.init.ModTags.ItemTags.GOOSE_BREEDING_FOOD)
                .add(net.minecraft.world.item.Items.WHEAT_SEEDS, net.minecraft.world.item.Items.MELON_SEEDS, net.minecraft.world.item.Items.PUMPKIN_SEEDS, net.minecraft.world.item.Items.BEETROOT_SEEDS, net.minecraft.world.item.Items.PITCHER_POD, net.minecraft.world.item.Items.TORCHFLOWER_SEEDS)
                .addOptionalTag(cTag("seeds"));
        getOrCreateTagBuilder(net.untitledduckmod.common.init.ModTags.ItemTags.DUCK_TAMING_FOOD)
                .addOptionalTag(minecraftTag("fishes"))
                .addOptionalTag(cTag("foods/raw_fish"))
                .addOptionalTag(cTag("foods/cooked_fish"));
        getOrCreateTagBuilder(net.untitledduckmod.common.init.ModTags.ItemTags.GOOSE_TAMING_FOOD)
                .add(net.minecraft.world.item.Items.KELP, net.minecraft.world.item.Items.SEAGRASS);
        getOrCreateTagBuilder(net.untitledduckmod.common.init.ModTags.ItemTags.DUCK_FOOD)
                .addTag(net.untitledduckmod.common.init.ModTags.ItemTags.DUCK_BREEDING_FOOD)
                .addTag(net.untitledduckmod.common.init.ModTags.ItemTags.DUCK_TAMING_FOOD);
        getOrCreateTagBuilder(net.untitledduckmod.common.init.ModTags.ItemTags.GOOSE_FOOD)
                .addTag(net.untitledduckmod.common.init.ModTags.ItemTags.GOOSE_BREEDING_FOOD)
                .addTag(net.untitledduckmod.common.init.ModTags.ItemTags.GOOSE_TAMING_FOOD);
        getOrCreateTagBuilder(cTag("eggs")).add(net.untitledduckmod.common.init.ModItems.DUCK_EGG.get(), net.untitledduckmod.common.init.ModItems.GOOSE_EGG.get());
        getOrCreateTagBuilder(minecraftTag("eggs")).add(net.untitledduckmod.common.init.ModItems.DUCK_EGG.get(), net.untitledduckmod.common.init.ModItems.GOOSE_EGG.get());
        getOrCreateTagBuilder(cTag("feathers")).add(net.untitledduckmod.common.init.ModItems.DUCK_FEATHER.get());
        getOrCreateTagBuilder(cTag("foods")).add(net.untitledduckmod.common.init.ModItems.RAW_DUCK.get(), net.untitledduckmod.common.init.ModItems.RAW_GOOSE.get());
        getOrCreateTagBuilder(cTag("foods/raw_meat")).add(net.untitledduckmod.common.init.ModItems.RAW_DUCK.get(), net.untitledduckmod.common.init.ModItems.RAW_GOOSE.get());
        getOrCreateTagBuilder(cTag("foods/cooked_meat")).add(net.untitledduckmod.common.init.ModItems.COOKED_DUCK.get(), net.untitledduckmod.common.init.ModItems.COOKED_GOOSE.get());
        getOrCreateTagBuilder(minecraftTag("meat")).add(net.untitledduckmod.common.init.ModItems.RAW_DUCK.get(), net.untitledduckmod.common.init.ModItems.RAW_GOOSE.get(), net.untitledduckmod.common.init.ModItems.COOKED_DUCK.get(), net.untitledduckmod.common.init.ModItems.COOKED_GOOSE.get());
    }

    private static net.minecraft.tags.TagKey<net.minecraft.world.item.Item> cTag(String path) {
        return net.minecraft.tags.TagKey.create(net.minecraft.core.registries.Registries.ITEM, new net.minecraft.resources.Identifier("c", path));
    }

    private static net.minecraft.tags.TagKey<net.minecraft.world.item.Item> minecraftTag(String path) {
        return net.minecraft.tags.TagKey.create(net.minecraft.core.registries.Registries.ITEM, new net.minecraft.resources.Identifier("minecraft", path));
    }
}
*///?}
//?}

