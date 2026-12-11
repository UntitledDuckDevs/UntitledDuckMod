package net.untitledduckmod.platform.fabric.datagen;

//? fabric {

//? if >= 1.20.1 && < 1.21.1 {

/*import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;

public class Legacy1201BlockTagsProvider extends FabricTagProvider.BlockTagProvider {

    public Legacy1201BlockTagsProvider(net.fabricmc.fabric.api.datagen.v1.FabricDataOutput output, java.util.concurrent.CompletableFuture<net.minecraft.core.HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void addTags(net.minecraft.core.HolderLookup.Provider registries) {
        getOrCreateTagBuilder(net.untitledduckmod.common.init.ModTags.BlockTags.DUCKS_SPAWNABLE_ON)
                .add(net.minecraft.world.level.block.Blocks.GRASS_BLOCK, net.minecraft.world.level.block.Blocks.MUD, net.minecraft.world.level.block.Blocks.DIRT, net.minecraft.world.level.block.Blocks.WATER);
        getOrCreateTagBuilder(net.untitledduckmod.common.init.ModTags.BlockTags.GEESE_SPAWNABLE_ON)
                .add(net.minecraft.world.level.block.Blocks.GRASS_BLOCK, net.minecraft.world.level.block.Blocks.DIRT, net.minecraft.world.level.block.Blocks.WATER);
    }
}
*///?}
//?}

