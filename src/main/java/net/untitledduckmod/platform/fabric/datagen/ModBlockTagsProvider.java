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
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.untitledduckmod.common.init.ModTags;

import java.util.concurrent.CompletableFuture;

//? if >= 26.1.2 {
public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {
//?} else {
/*public class ModBlockTagsProvider extends FabricTagProvider.BlockTagProvider {
*///?}

    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        addBlocks(ModTags.BlockTags.DUCKS_SPAWNABLE_ON, Blocks.GRASS_BLOCK, Blocks.MUD, Blocks.DIRT, Blocks.WATER);
        addBlocks(ModTags.BlockTags.GEESE_SPAWNABLE_ON, Blocks.GRASS_BLOCK, Blocks.DIRT, Blocks.WATER);
    }

    private void addBlocks(TagKey<Block> tag, Block... blocks) {
        //? if >= 26.1.2 {
        var b = builder(tag);
        for (Block block : blocks) {
            b.add(BuiltInRegistries.BLOCK.getResourceKey(block).orElseThrow());
        }
        //?} elif >= 1.21.11 {
        /*valueLookupBuilder(tag).add(blocks);
        *///?} else {
        /*getOrCreateTagBuilder(tag).add(blocks);
        *///?}
    }
}
//?}
