package net.untitledduckmod.platform.fabric.datagen;

//? fabric {

//? if >= 1.21.1 && < 1.21.11 {

/*import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.untitledduckmod.common.init.ModTags;

import java.util.concurrent.CompletableFuture;

public class Legacy1211BiomeTagsProvider extends FabricTagProvider<Biome> {

    public Legacy1211BiomeTagsProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, Registries.BIOME, registries);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        getOrCreateTagBuilder(ModTags.BiomeTags.DUCK_BIOMES)
                .addOptionalTag(minecraftTag("is_river"))
                .addOptionalTag(cTag("is_river"))
                .addOptionalTag(cTag("is_swamp"));
        getOrCreateTagBuilder(ModTags.BiomeTags.GOOSE_BIOMES)
                .addOptionalTag(minecraftTag("is_river"))
                .addOptionalTag(cTag("is_river"));
    }

    private static TagKey<Biome> cTag(String path) {
        return TagKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("c", path));
    }

    private static TagKey<Biome> minecraftTag(String path) {
        return TagKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("minecraft", path));
    }
}
*///?}
//?}
