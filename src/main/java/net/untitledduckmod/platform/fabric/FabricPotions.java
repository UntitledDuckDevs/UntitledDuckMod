package net.untitledduckmod.platform.fabric;

//? fabric {

//? if >= 1.21.1 && < 26.1.2 {
/*import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
*///?} elif >= 1.21.1 && < 26.3 {
/*import net.fabricmc.fabric.api.registry.FabricPotionBrewingBuilder;
*///?}
import net.untitledduckmod.common.init.ModPotions;

public class FabricPotions extends ModPotions {

    public FabricPotions() {
        super();
        //? if >= 1.21.1 && < 26.1.2 {
        /*FabricBrewingRecipeRegistryBuilder.BUILD.register(ModPotions::registerRecipes);
        *///?} elif >= 1.21.1 && < 26.3 {
        /*FabricPotionBrewingBuilder.BUILD.register(ModPotions::registerRecipes);
        *///?}
    }
}
//?}
