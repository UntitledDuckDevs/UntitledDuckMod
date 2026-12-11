package net.untitledduckmod.platform.fabric.datagen;

//? fabric {

//? if >= 1.20.1 && < 1.21.1 {

/*import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;

public class Legacy1201BiomeTagsProvider extends FabricTagProvider<net.minecraft.world.level.biome.Biome> {

    public Legacy1201BiomeTagsProvider(net.fabricmc.fabric.api.datagen.v1.FabricDataOutput output, java.util.concurrent.CompletableFuture<net.minecraft.core.HolderLookup.Provider> registries) {
        super(output, net.minecraft.core.registries.Registries.BIOME, registries);
    }

    @Override
    protected void addTags(net.minecraft.core.HolderLookup.Provider registries) {
        getOrCreateTagBuilder(net.untitledduckmod.common.init.ModTags.BiomeTags.DUCK_BIOMES)
                .addOptionalTag(minecraftTag("is_river"))
                .addOptionalTag(cTag("is_river"))
                .addOptionalTag(cTag("is_swamp"));
        getOrCreateTagBuilder(net.untitledduckmod.common.init.ModTags.BiomeTags.GOOSE_BIOMES)
                .addOptionalTag(minecraftTag("is_river"))
                .addOptionalTag(cTag("is_river"));
    }

    private static net.minecraft.tags.TagKey<net.minecraft.world.level.biome.Biome> cTag(String path) {
        return net.minecraft.tags.TagKey.create(net.minecraft.core.registries.Registries.BIOME, new net.minecraft.resources.Identifier("c", path));
    }

    private static net.minecraft.tags.TagKey<net.minecraft.world.level.biome.Biome> minecraftTag(String path) {
        return net.minecraft.tags.TagKey.create(net.minecraft.core.registries.Registries.BIOME, new net.minecraft.resources.Identifier("minecraft", path));
    }
}
*///?}
//?}

