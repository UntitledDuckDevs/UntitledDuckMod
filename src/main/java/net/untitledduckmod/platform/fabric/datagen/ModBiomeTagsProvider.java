package net.untitledduckmod.platform.fabric.datagen;

//? fabric {

//? if >= 26.1.2 {

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.untitledduckmod.common.init.ModTags;
import net.untitledduckmod.common.helper.Ids;

import java.util.concurrent.CompletableFuture;

public class ModBiomeTagsProvider extends FabricTagsProvider<Biome> {

    public ModBiomeTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, Registries.BIOME, registries);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        builder(ModTags.BiomeTags.DUCK_BIOMES)
                .addOptionalTag(minecraftTag("is_river"))
                .addOptionalTag(cTag("is_river"))
                .addOptionalTag(cTag("is_swamp"));
        builder(ModTags.BiomeTags.GOOSE_BIOMES)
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
//?}
//?}