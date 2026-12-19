package net.untitledduckmod.platform.fabric.datagen;

//? fabric {

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.untitledduckmod.common.init.ModItems;
import net.untitledduckmod.common.init.ModTags;
import net.untitledduckmod.common.helper.Ids;

//? if >= 26.3 {
import net.minecraft.advancements.Advancement;
import net.minecraft.core.Holder;
import net.minecraft.data.recipes.BrewingRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.Potions;
import net.untitledduckmod.common.init.ModPotions;
//?}
//? if >= 26.1.2 {
import net.minecraft.world.item.crafting.CookingBookCategory;
//?}
//? if >= 1.21.11 {
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Recipe;
//?}
//? if >= 1.21.1 {
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeOutput;
import java.util.concurrent.CompletableFuture;
//?} else {
/*import net.minecraft.data.recipes.FinishedRecipe;
import java.util.function.Consumer;
*///?}

public class ModRecipeProvider extends FabricRecipeProvider {

    @FunctionalInterface
    private interface Unlocker {
        void unlock(RecipeBuilder builder, String name, Item item);
    }

    //? if >= 1.21.1 {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }
    //?} else {
    /*public ModRecipeProvider(FabricPackOutput output) {
        super(output);
    }
    *///?}

    //? if >= 26.3 {
    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                HolderGetter<Item> items = registries.lookupOrThrow(Registries.ITEM);
                buildAllRecipes(items, output, (b, name, item) -> b.unlockedBy(name, has(item)));
                brewingRecipes(output);
            }
        };
    }
    //?} elif >= 1.21.11 {
    /*@Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        return new RecipeProvider(registries, output) {
            @Override
            public void buildRecipes() {
                HolderGetter<Item> items = registries.lookupOrThrow(Registries.ITEM);
                buildAllRecipes(items, output, (b, name, item) -> b.unlockedBy(name, has(item)));
            }
        };
    }
    *///?} elif >= 1.21.1 {
    /*@Override
    public void buildRecipes(RecipeOutput output) {
        buildAllRecipes(null, output, (b, name, item) -> b.unlockedBy(name, has(item)));
    }
    *///?} else {
    /*@Override
    public void buildRecipes(Consumer<FinishedRecipe> output) {
        buildAllRecipes(null, output, (b, name, item) -> b.unlockedBy(name, has(item)));
    }
    *///?}

    //? if < 26.3 {
    /*@Override
    public String getName() {
        return "Recipes";
    }
    *///?}

    private static void buildAllRecipes(
            //? if >= 1.21.11 {
            HolderGetter<Item> items,
            //?} else {
            /*Object items,
            *///?}
            //? if >= 1.21.1 {
            RecipeOutput output,
            //?} else {
            /*Consumer<FinishedRecipe> output,
            *///?}
            Unlocker unlocker
    ) {
        save(shaped(items, RecipeCategory.FOOD, Items.CAKE, 1)
                        .pattern("AAA")
                        .pattern("BEB")
                        .pattern("CCC")
                        .define('A', Items.MILK_BUCKET)
                        .define('B', Items.SUGAR)
                        .define('C', Items.WHEAT)
                        .define('E', ModItems.DUCK_EGG.get()),
                "has_duck_egg", ModItems.DUCK_EGG.get(), "crafting_shaped/duck_cake", output, unlocker);
        save(shaped(items, RecipeCategory.FOOD, Items.CAKE, 1)
                        .pattern("AAA")
                        .pattern("BEB")
                        .pattern("CCC")
                        .define('A', Items.MILK_BUCKET)
                        .define('B', Items.SUGAR)
                        .define('C', Items.WHEAT)
                        .define('E', ModItems.GOOSE_EGG.get()),
                "has_goose_egg", ModItems.GOOSE_EGG.get(), "crafting_shaped/goose_cake", output, unlocker);
        save(shaped(items, RecipeCategory.COMBAT, Items.ARROW, 4)
                        .pattern("X")
                        .pattern("#")
                        .pattern("Y")
                        .define('#', Items.STICK)
                        .define('X', Items.FLINT)
                        .define('Y', ModItems.DUCK_FEATHER.get()),
                "has_duck_feather", ModItems.DUCK_FEATHER.get(), "crafting_shaped/arrow", output, unlocker);
        save(shaped(items, RecipeCategory.TOOLS, ModItems.EMPTY_SACK.get(), 1)
                        .pattern(" F ")
                        .pattern("L L")
                        .pattern(" L ")
                        .define('L', Items.LEATHER)
                        .define('F', ModTags.ItemTags.FEATHERS),
                "has_duck_feather", ModItems.DUCK_FEATHER.get(), "crafting_shaped/empty_sack", output, unlocker);
        save(shaped(items, RecipeCategory.TOOLS, ModItems.DUCK_WHISTLE.get(), 1)
                        .pattern(" F ")
                        .pattern(" C ")
                        .pattern(" S ")
                        .define('F', ModItems.DUCK_FEATHER.get())
                        .define('C', Items.COPPER_INGOT)
                        .define('S', Items.STICK),
                "has_duck_feather", ModItems.DUCK_FEATHER.get(), "crafting_shaped/duck_whistle", output, unlocker);
        save(shaped(items, RecipeCategory.TOOLS, ModItems.GOOSE_WHISTLE.get(), 1)
                        .pattern(" G ")
                        .pattern(" C ")
                        .pattern(" S ")
                        .define('G', ModItems.GOOSE_FEATHER.get())
                        .define('C', Items.COPPER_INGOT)
                        .define('S', Items.STICK),
                "has_goose_feather", ModItems.GOOSE_FEATHER.get(), "crafting_shaped/goose_whistle", output, unlocker);
        save(shapeless(items, RecipeCategory.FOOD, Items.PUMPKIN_PIE)
                        .requires(Items.PUMPKIN)
                        .requires(Items.SUGAR)
                        .requires(ModItems.DUCK_EGG.get()),
                "has_duck_egg", ModItems.DUCK_EGG.get(), "crafting_shaped/pumpkin_pie", output, unlocker);

        cookingRecipes(ModItems.RAW_DUCK.get(), ModItems.COOKED_DUCK.get(), "has_raw_duck", "cooked_duck", output, unlocker);
        cookingRecipes(ModItems.RAW_GOOSE.get(), ModItems.COOKED_GOOSE.get(), "has_raw_goose", "cooked_goose", output, unlocker);
    }

    private static void cookingRecipes(
            Item raw, Item cooked, String criterionName, String recipeSuffix,
            //? if >= 1.21.1 {
            RecipeOutput output,
            //?} else {
            /*Consumer<FinishedRecipe> output,
            *///?}
            Unlocker unlocker
    ) {
        save(smelting(Ingredient.of(raw), RecipeCategory.FOOD, cooked, 0.55F, 200),
                criterionName, raw, "smelting/" + recipeSuffix, output, unlocker);
        save(SimpleCookingRecipeBuilder.smoking(Ingredient.of(raw), RecipeCategory.FOOD, cooked, 0.55F, 100),
                criterionName, raw, "smoking/" + recipeSuffix, output, unlocker);
        save(SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(raw), RecipeCategory.FOOD, cooked, 0.55F, 600),
                criterionName, raw, "campfire/" + recipeSuffix, output, unlocker);
    }

    private static ShapedRecipeBuilder shaped(
            //? if >= 1.21.11 {
            HolderGetter<Item> items,
            //?} else {
            /*Object items,
            *///?}
            RecipeCategory category, ItemLike result, int count
    ) {
        //? if >= 1.21.11 {
        return ShapedRecipeBuilder.shaped(items, category, result, count);
        //?} else {
        /*return ShapedRecipeBuilder.shaped(category, result, count);
        *///?}
    }

    private static ShapelessRecipeBuilder shapeless(
            //? if >= 1.21.11 {
            HolderGetter<Item> items,
            //?} else {
            /*Object items,
            *///?}
            RecipeCategory category, ItemLike result
    ) {
        //? if >= 1.21.11 {
        return ShapelessRecipeBuilder.shapeless(items, category, result);
        //?} else {
        /*return ShapelessRecipeBuilder.shapeless(category, result);
        *///?}
    }

    private static SimpleCookingRecipeBuilder smelting(Ingredient ingredient, RecipeCategory category, ItemLike result, float experience, int cookingTime) {
        //? if >= 26.1.2 {
        return SimpleCookingRecipeBuilder.smelting(ingredient, category, CookingBookCategory.FOOD, result, experience, cookingTime);
        //?} else {
        /*return SimpleCookingRecipeBuilder.smelting(ingredient, category, result, experience, cookingTime);
        *///?}
    }

    private static void save(
            RecipeBuilder builder, String criterionName, Item triggerItem, String recipeName,
            //? if >= 1.21.1 {
            RecipeOutput output,
            //?} else {
            /*Consumer<FinishedRecipe> output,
            *///?}
            Unlocker unlocker
    ) {
        unlocker.unlock(builder, criterionName, triggerItem);
        //? if >= 1.21.11 {
        builder.save(output, recipeKey(recipeName));
        //?} else {
        /*builder.save(output, Ids.mod(recipeName));
        *///?}
    }

    //? if >= 1.21.11 {
    private static ResourceKey<Recipe<?>> recipeKey(String name) {
        return ResourceKey.create(Registries.RECIPE, Ids.mod(name));
    }
    //?}

    //? if >= 26.3 {
    private static void brewingRecipes(RecipeOutput output) {
        brewing(output, Items.POTION, Potions.AWKWARD, ModItems.GOOSE_FOOT.get(), ModPotions.INTIMIDATION, "brewing/potion_awkward_goose_foot");
        brewing(output, Items.SPLASH_POTION, Potions.AWKWARD, ModItems.GOOSE_FOOT.get(), ModPotions.INTIMIDATION, "brewing/splash_potion_awkward_goose_foot");
        brewing(output, Items.LINGERING_POTION, Potions.AWKWARD, ModItems.GOOSE_FOOT.get(), ModPotions.INTIMIDATION, "brewing/lingering_potion_awkward_goose_foot");
        brewing(output, Items.POTION, ModPotions.INTIMIDATION, Items.REDSTONE, ModPotions.LONG_INTIMIDATION, "brewing/potion_intimidation_redstone");
        brewing(output, Items.SPLASH_POTION, ModPotions.INTIMIDATION, Items.REDSTONE, ModPotions.LONG_INTIMIDATION, "brewing/splash_potion_intimidation_redstone");
        brewing(output, Items.LINGERING_POTION, ModPotions.INTIMIDATION, Items.REDSTONE, ModPotions.LONG_INTIMIDATION, "brewing/lingering_potion_intimidation_redstone");
    }

    private static void brewing(RecipeOutput output, Item container, Holder<Potion> from, Item reagent, Holder<Potion> to, String name) {
        BrewingRecipeBuilder.brewingMix(container, from, reagent, to)
                .save(output, recipeKey(name));
    }
    //?}
}
//?}
