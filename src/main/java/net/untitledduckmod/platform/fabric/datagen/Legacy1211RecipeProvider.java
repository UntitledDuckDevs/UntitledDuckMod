package net.untitledduckmod.platform.fabric.datagen;

import net.untitledduckmod.common.helper.Ids;

//? fabric {

//? if >= 1.21.1 && < 1.21.11 {

/*import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

import net.untitledduckmod.common.init.ModItems;

import java.util.concurrent.CompletableFuture;

public class Legacy1211RecipeProvider extends FabricRecipeProvider {

    public Legacy1211RecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    public void buildRecipes(RecipeOutput output) {
        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, Items.CAKE)
                .pattern("AAA")
                .pattern("BEB")
                .pattern("CCC")
                .define('A', Items.MILK_BUCKET)
                .define('B', Items.SUGAR)
                .define('C', Items.WHEAT)
                .define('E', ModItems.DUCK_EGG.get())
                .unlockedBy("has_duck_egg", has(ModItems.DUCK_EGG.get()))
                .save(output, recipeKey("crafting_shaped/duck_cake"));
        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, Items.CAKE)
                .pattern("AAA")
                .pattern("BEB")
                .pattern("CCC")
                .define('A', Items.MILK_BUCKET)
                .define('B', Items.SUGAR)
                .define('C', Items.WHEAT)
                .define('E', ModItems.GOOSE_EGG.get())
                .unlockedBy("has_goose_egg", has(ModItems.GOOSE_EGG.get()))
                .save(output, recipeKey("crafting_shaped/goose_cake"));
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Items.ARROW, 4)
                .pattern("X")
                .pattern("#")
                .pattern("Y")
                .define('#', Items.STICK)
                .define('X', Items.FLINT)
                .define('Y', ModItems.DUCK_FEATHER.get())
                .unlockedBy("has_duck_feather", has(ModItems.DUCK_FEATHER.get()))
                .save(output, recipeKey("crafting_shaped/arrow"));
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.EMPTY_DUCK_SACK.get())
                .pattern(" F ")
                .pattern("L L")
                .pattern(" L ")
                .define('L', Items.LEATHER)
                .define('F', ModItems.DUCK_FEATHER.get())
                .unlockedBy("has_duck_feather", has(ModItems.DUCK_FEATHER.get()))
                .save(output, recipeKey("crafting_shaped/empty_duck_sack"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, Items.PUMPKIN_PIE)
                .requires(Items.PUMPKIN)
                .requires(Items.SUGAR)
                .requires(ModItems.DUCK_EGG.get())
                .unlockedBy("has_duck_egg", has(ModItems.DUCK_EGG.get()))
                .save(output, recipeKey("crafting_shaped/pumpkin_pie"));
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(ModItems.RAW_DUCK.get()), RecipeCategory.FOOD, ModItems.COOKED_DUCK.get(), 0.55F, 200)
                .unlockedBy("has_raw_duck", has(ModItems.RAW_DUCK.get()))
                .save(output, recipeKey("smelting/cooked_duck"));
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(ModItems.RAW_GOOSE.get()), RecipeCategory.FOOD, ModItems.COOKED_GOOSE.get(), 0.55F, 200)
                .unlockedBy("has_raw_goose", has(ModItems.RAW_GOOSE.get()))
                .save(output, recipeKey("smelting/cooked_goose"));
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(ModItems.RAW_DUCK.get()), RecipeCategory.FOOD, ModItems.COOKED_DUCK.get(), 0.55F, 100)
                .unlockedBy("has_raw_duck", has(ModItems.RAW_DUCK.get()))
                .save(output, recipeKey("smoking/cooked_duck"));
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(ModItems.RAW_GOOSE.get()), RecipeCategory.FOOD, ModItems.COOKED_GOOSE.get(), 0.55F, 100)
                .unlockedBy("has_raw_goose", has(ModItems.RAW_GOOSE.get()))
                .save(output, recipeKey("smoking/cooked_goose"));
        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(ModItems.RAW_DUCK.get()), RecipeCategory.FOOD, ModItems.COOKED_DUCK.get(), 0.55F, 600)
                .unlockedBy("has_raw_duck", has(ModItems.RAW_DUCK.get()))
                .save(output, recipeKey("campfire/cooked_duck"));
        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(ModItems.RAW_GOOSE.get()), RecipeCategory.FOOD, ModItems.COOKED_GOOSE.get(), 0.55F, 600)
                .unlockedBy("has_raw_goose", has(ModItems.RAW_GOOSE.get()))
                .save(output, recipeKey("campfire/cooked_goose"));
    }

    @Override
    public String getName() {
        return "Recipes";
    }

    private static Identifier recipeKey(String name) {
        return Identifier.fromNamespaceAndPath(Ids.MOD_ID, name);
    }
}
*///?}
//?}
