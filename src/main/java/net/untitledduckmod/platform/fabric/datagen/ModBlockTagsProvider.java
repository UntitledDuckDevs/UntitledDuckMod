package net.untitledduckmod.platform.fabric.datagen;

//? fabric {

//? if >= 26.1.2 {

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.untitledduckmod.common.init.ModTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {

    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        builder(ModTags.BlockTags.DUCKS_SPAWNABLE_ON)
                .add(key(Blocks.GRASS_BLOCK))
                .add(key(Blocks.MUD))
                .add(key(Blocks.DIRT))
                .add(key(Blocks.WATER));
        builder(ModTags.BlockTags.GEESE_SPAWNABLE_ON)
                .add(key(Blocks.GRASS_BLOCK))
                .add(key(Blocks.DIRT))
                .add(key(Blocks.WATER));
    }

    private static net.minecraft.resources.ResourceKey<Block> key(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).orElseThrow();
    }
}
//?}
//?}
