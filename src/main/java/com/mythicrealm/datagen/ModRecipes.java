package com.mythicrealm.datagen;

import com.mythicrealm.MythicRealm;
import com.mythicrealm.registry.ModBlocks;
import com.mythicrealm.registry.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.concurrent.CompletableFuture;

/**
 * 配方表。
 */
public class ModRecipes extends RecipeProvider {

    public ModRecipes(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MYTHRIL_BLOCK.get())
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', ModItems.MYTHRIL_INGOT.get())
                .unlockedBy("has_mythril_ingot", has(ModItems.MYTHRIL_INGOT.get()))
                .save(recipeOutput, id("mythril_block_from_ingots"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.MYTHRIL_INGOT.get(), 9)
                .requires(ModBlocks.MYTHRIL_BLOCK.get())
                .unlockedBy("has_mythril_block", has(ModBlocks.MYTHRIL_BLOCK.get()))
                .save(recipeOutput, id("mythril_ingot_from_block"));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_MYTHRIL_BLOCK.get())
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', ModItems.RAW_MYTHRIL.get())
                .unlockedBy("has_raw_mythril", has(ModItems.RAW_MYTHRIL.get()))
                .save(recipeOutput, id("raw_mythril_block"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.RAW_MYTHRIL.get(), 9)
                .requires(ModBlocks.RAW_MYTHRIL_BLOCK.get())
                .unlockedBy("has_raw_mythril_block", has(ModBlocks.RAW_MYTHRIL_BLOCK.get()))
                .save(recipeOutput, id("raw_mythril_from_block"));

        SimpleCookingRecipeBuilder
                .smelting(Ingredient.of(ModItems.RAW_MYTHRIL.get()), RecipeCategory.MISC,
                        ModItems.MYTHRIL_INGOT.get(), 0.7F, 200)
                .unlockedBy("has_raw_mythril", has(ModItems.RAW_MYTHRIL.get()))
                .save(recipeOutput, id("mythril_ingot_from_smelting"));
    }

    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MythicRealm.MODID, path);
    }
}
