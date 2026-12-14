package net.untitledduckmod.platform.fabric.datagen;

//? fabric {

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
//? if >= 26.1.2 {
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
//?} else {
/*import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
*///?}
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.untitledduckmod.common.init.ModTags;
import net.untitledduckmod.common.helper.Ids;

import java.util.concurrent.CompletableFuture;

//? if >= 26.1.2 {
public class ModBiomeTagsProvider extends FabricTagsProvider<Biome> {
//?} else {
/*public class ModBiomeTagsProvider extends FabricTagProvider<Biome> {
*///?}

    public ModBiomeTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, Registries.BIOME, registries);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        addOptionalTags(ModTags.BiomeTags.DUCK_BIOMES, minecraftTag("is_river"), cTag("is_river"), cTag("is_swamp"));
        addOptionalTags(ModTags.BiomeTags.GOOSE_BIOMES, minecraftTag("is_river"), cTag("is_river"));
    }

    @SafeVarargs
    private void addOptionalTags(TagKey<Biome> tag, TagKey<Biome>... optionalTags) {
        //? if >= 1.21.11 {
        var b = builder(tag);
        //?} else {
        /*var b = getOrCreateTagBuilder(tag);
        *///?}
        for (TagKey<Biome> optionalTag : optionalTags) {
            b.addOptionalTag(optionalTag);
        }
    }

    private static TagKey<Biome> cTag(String path) {
        return TagKey.create(Registries.BIOME, Ids.of("c", path));
    }

    private static TagKey<Biome> minecraftTag(String path) {
        return TagKey.create(Registries.BIOME, Ids.mc(path));
    }
}
//?}
