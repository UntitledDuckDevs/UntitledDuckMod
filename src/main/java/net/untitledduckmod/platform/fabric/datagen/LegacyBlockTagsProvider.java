package net.untitledduckmod.platform.fabric.datagen;

//? fabric {

//? if >= 1.21.11 && < 26.1.2 {

/*import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.block.Blocks;
import net.untitledduckmod.common.init.ModTags;

import java.util.concurrent.CompletableFuture;

public class LegacyBlockTagsProvider extends FabricTagProvider.BlockTagProvider {

    public LegacyBlockTagsProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        valueLookupBuilder(ModTags.BlockTags.DUCKS_SPAWNABLE_ON)
                .add(Blocks.GRASS_BLOCK, Blocks.MUD, Blocks.DIRT, Blocks.WATER);
        valueLookupBuilder(ModTags.BlockTags.GEESE_SPAWNABLE_ON)
                .add(Blocks.GRASS_BLOCK, Blocks.DIRT, Blocks.WATER);
    }
}
*///?}
//?}
