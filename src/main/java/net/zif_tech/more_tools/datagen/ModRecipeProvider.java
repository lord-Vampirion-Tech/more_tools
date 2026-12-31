package net.zif_tech.more_tools.datagen;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.data.PackOutput;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.ItemLike;
import net.zif_tech.more_tools.MoreTools;
import net.zif_tech.more_tools.item.ModItems;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {

    public ModRecipeProvider(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> registries
    ) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(@NotNull RecipeOutput output) {
        Ingredient stone = Ingredient.of(ItemTags.STONE_TOOL_MATERIALS);

        // Netherite smithing upgrades.
        smithing(output, ModItems.DIAMOND_BIG_SHOVEL.get(), Items.NETHERITE_BLOCK, ModItems.NETHERITE_BIG_SHOVEL.get());
        smithing(output, ModItems.DIAMOND_BIG_SHOVEL_LVL_2.get(), Items.NETHERITE_BLOCK, ModItems.NETHERITE_BIG_SHOVEL_LVL_2.get());
        smithing(output, ModItems.DIAMOND_BIG_SHOVEL_LVL_3.get(), Items.NETHERITE_BLOCK, ModItems.NETHERITE_BIG_SHOVEL_LVL_3.get());

        smithing(output, ModItems.DIAMOND_CLEAVER.get(), Items.NETHERITE_BLOCK, ModItems.NETHERITE_CLEAVER.get());
        smithing(output, ModItems.DIAMOND_CLEAVER_LVL_2.get(), Items.NETHERITE_BLOCK, ModItems.NETHERITE_CLEAVER_LVL_2.get());
        smithing(output, ModItems.DIAMOND_CLEAVER_LVL_3.get(), Items.NETHERITE_BLOCK, ModItems.NETHERITE_CLEAVER_LVL_3.get());

        smithing(output, ModItems.DIAMOND_HAMMER.get(), Items.NETHERITE_BLOCK, ModItems.NETHERITE_HAMMER.get());
        smithing(output, ModItems.DIAMOND_HAMMER_LVL_2.get(), Items.NETHERITE_BLOCK, ModItems.NETHERITE_HAMMER_LVL_2.get());
        smithing(output, ModItems.DIAMOND_HAMMER_LVL_3.get(), Items.NETHERITE_BLOCK, ModItems.NETHERITE_HAMMER_LVL_3.get());

        smithing(output, ModItems.DIAMOND_BIG_HOE.get(), Items.NETHERITE_BLOCK, ModItems.NETHERITE_BIG_HOE.get());
        smithing(output, ModItems.DIAMOND_BIG_HOE_LVL_2.get(), Items.NETHERITE_BLOCK, ModItems.NETHERITE_BIG_HOE_LVL_2.get());
        smithing(output, ModItems.DIAMOND_BIG_HOE_LVL_3.get(), Items.NETHERITE_BLOCK, ModItems.NETHERITE_BIG_HOE_LVL_3.get());

        smithing(output, ModItems.DIAMOND_OMNI_TOOL.get(), Items.NETHERITE_INGOT, ModItems.NETHERITE_OMNI_TOOL.get());
        smithing(output, ModItems.DIAMOND_BIG_OMNI_TOOL.get(), Items.NETHERITE_BLOCK, ModItems.NETHERITE_BIG_OMNI_TOOL.get());

        smithing(output, ModItems.DIAMOND_DAGGER.get(), Items.NETHERITE_INGOT, ModItems.NETHERITE_DAGGER.get());
        smithing(output, ModItems.DIAMOND_BROADSWORD.get(), Items.NETHERITE_BLOCK, ModItems.NETHERITE_BROADSWORD.get());

        // Omni tools.
        omniTool(output, ModItems.STONE_OMNI_TOOL.get(), Items.STONE_SHOVEL, Items.STONE_PICKAXE, Items.STONE_AXE);
        omniTool(output, ModItems.IRON_OMNI_TOOL.get(), Items.IRON_SHOVEL, Items.IRON_PICKAXE, Items.IRON_AXE);
        omniTool(output, ModItems.GOLDEN_OMNI_TOOL.get(), Items.GOLDEN_SHOVEL, Items.GOLDEN_PICKAXE, Items.GOLDEN_AXE);
        omniTool(output, ModItems.DIAMOND_OMNI_TOOL.get(), Items.DIAMOND_SHOVEL, Items.DIAMOND_PICKAXE, Items.DIAMOND_AXE);

        bigTool(output, ModItems.IRON_BIG_OMNI_TOOL.get(), ModItems.IRON_OMNI_TOOL.get(), Ingredient.of(Items.IRON_BLOCK));
        bigTool(output, ModItems.GOLDEN_BIG_OMNI_TOOL.get(), ModItems.GOLDEN_OMNI_TOOL.get(), Ingredient.of(Items.GOLD_BLOCK));
        bigTool(output, ModItems.DIAMOND_BIG_OMNI_TOOL.get(), ModItems.DIAMOND_OMNI_TOOL.get(), Ingredient.of(Items.DIAMOND_BLOCK));

        // Daggers.
        dagger(output, ModItems.STONE_DAGGER.get(), stone);
        dagger(output, ModItems.IRON_DAGGER.get(), Ingredient.of(Items.IRON_INGOT));
        dagger(output, ModItems.GOLDEN_DAGGER.get(), Ingredient.of(Items.GOLD_INGOT));
        dagger(output, ModItems.DIAMOND_DAGGER.get(), Ingredient.of(Items.DIAMOND));

        // Broadswords.
        bigTool(output, ModItems.STONE_BROADSWORD.get(), Items.STONE_SWORD, stone);
        bigTool(output, ModItems.IRON_BROADSWORD.get(), Items.IRON_SWORD, Ingredient.of(Items.IRON_INGOT));
        bigTool(output, ModItems.GOLDEN_BROADSWORD.get(), Items.GOLDEN_SWORD, Ingredient.of(Items.GOLD_INGOT));
        bigTool(output, ModItems.DIAMOND_BROADSWORD.get(), Items.DIAMOND_SWORD, Ingredient.of(Items.DIAMOND));

        // Big shovels.
        bigTool(output, ModItems.STONE_BIG_SHOVEL.get(), Items.STONE_SHOVEL, stone);
        bigTool(output, ModItems.IRON_BIG_SHOVEL.get(), Items.IRON_SHOVEL, Ingredient.of(Items.IRON_BLOCK));
        bigTool(output, ModItems.IRON_BIG_SHOVEL_LVL_2.get(), ModItems.IRON_BIG_SHOVEL.get(), Ingredient.of(Items.IRON_BLOCK));
        bigTool(output, ModItems.GOLDEN_BIG_SHOVEL.get(), Items.GOLDEN_SHOVEL, Ingredient.of(Items.GOLD_BLOCK));
        bigTool(output, ModItems.GOLDEN_BIG_SHOVEL_LVL_2.get(), ModItems.GOLDEN_BIG_SHOVEL.get(), Ingredient.of(Items.GOLD_BLOCK));
        bigTool(output, ModItems.DIAMOND_BIG_SHOVEL.get(), Items.DIAMOND_SHOVEL, Ingredient.of(Items.DIAMOND_BLOCK));
        bigTool(output, ModItems.DIAMOND_BIG_SHOVEL_LVL_2.get(), ModItems.DIAMOND_BIG_SHOVEL.get(), Ingredient.of(Items.DIAMOND_BLOCK));
        bigTool(output, ModItems.DIAMOND_BIG_SHOVEL_LVL_3.get(), ModItems.DIAMOND_BIG_SHOVEL_LVL_2.get(), Ingredient.of(Items.DIAMOND_BLOCK));

        // Cleavers.
        bigTool(output, ModItems.STONE_CLEAVER.get(), Items.STONE_AXE, stone);
        bigTool(output, ModItems.IRON_CLEAVER.get(), Items.IRON_AXE, Ingredient.of(Items.IRON_BLOCK));
        bigTool(output, ModItems.IRON_CLEAVER_LVL_2.get(), ModItems.IRON_CLEAVER.get(), Ingredient.of(Items.IRON_BLOCK));
        bigTool(output, ModItems.GOLDEN_CLEAVER.get(), Items.GOLDEN_AXE, Ingredient.of(Items.GOLD_BLOCK));
        bigTool(output, ModItems.GOLDEN_CLEAVER_LVL_2.get(), ModItems.GOLDEN_CLEAVER.get(), Ingredient.of(Items.GOLD_BLOCK));
        bigTool(output, ModItems.DIAMOND_CLEAVER.get(), Items.DIAMOND_AXE, Ingredient.of(Items.DIAMOND_BLOCK));
        bigTool(output, ModItems.DIAMOND_CLEAVER_LVL_2.get(), ModItems.DIAMOND_CLEAVER.get(), Ingredient.of(Items.DIAMOND_BLOCK));
        bigTool(output, ModItems.DIAMOND_CLEAVER_LVL_3.get(), ModItems.DIAMOND_CLEAVER_LVL_2.get(), Ingredient.of(Items.DIAMOND_BLOCK));

        // Hammers.
        bigTool(output, ModItems.STONE_HAMMER.get(), Items.STONE_PICKAXE, stone);
        bigTool(output, ModItems.IRON_HAMMER.get(), Items.IRON_PICKAXE, Ingredient.of(Items.IRON_BLOCK));
        bigTool(output, ModItems.IRON_HAMMER_LVL_2.get(), ModItems.IRON_HAMMER.get(), Ingredient.of(Items.IRON_BLOCK));
        bigTool(output, ModItems.GOLDEN_HAMMER.get(), Items.GOLDEN_PICKAXE, Ingredient.of(Items.GOLD_BLOCK));
        bigTool(output, ModItems.GOLDEN_HAMMER_LVL_2.get(), ModItems.GOLDEN_HAMMER.get(), Ingredient.of(Items.GOLD_BLOCK));
        bigTool(output, ModItems.DIAMOND_HAMMER.get(), Items.DIAMOND_PICKAXE, Ingredient.of(Items.DIAMOND_BLOCK));
        bigTool(output, ModItems.DIAMOND_HAMMER_LVL_2.get(), ModItems.DIAMOND_HAMMER.get(), Ingredient.of(Items.DIAMOND_BLOCK));
        bigTool(output, ModItems.DIAMOND_HAMMER_LVL_3.get(), ModItems.DIAMOND_HAMMER_LVL_2.get(), Ingredient.of(Items.DIAMOND_BLOCK));

        // Big hoes.
        bigTool(output, ModItems.STONE_BIG_HOE.get(), Items.STONE_HOE, stone);
        bigTool(output, ModItems.IRON_BIG_HOE.get(), Items.IRON_HOE, Ingredient.of(Items.IRON_BLOCK));
        bigTool(output, ModItems.IRON_BIG_HOE_LVL_2.get(), ModItems.IRON_BIG_HOE.get(), Ingredient.of(Items.IRON_BLOCK));
        bigTool(output, ModItems.GOLDEN_BIG_HOE.get(), Items.GOLDEN_HOE, Ingredient.of(Items.GOLD_BLOCK));
        bigTool(output, ModItems.GOLDEN_BIG_HOE_LVL_2.get(), ModItems.GOLDEN_BIG_HOE.get(), Ingredient.of(Items.GOLD_BLOCK));
        bigTool(output, ModItems.DIAMOND_BIG_HOE.get(), Items.DIAMOND_HOE, Ingredient.of(Items.DIAMOND_BLOCK));
        bigTool(output, ModItems.DIAMOND_BIG_HOE_LVL_2.get(), ModItems.DIAMOND_BIG_HOE.get(), Ingredient.of(Items.DIAMOND_BLOCK));
        bigTool(output, ModItems.DIAMOND_BIG_HOE_LVL_3.get(), ModItems.DIAMOND_BIG_HOE_LVL_2.get(), Ingredient.of(Items.DIAMOND_BLOCK));
    }

    private void bigTool(RecipeOutput output, ItemLike result, ItemLike tool, Ingredient material) {
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, result)
                .pattern("#x#")
                .pattern(" / ")
                .pattern(" / ")
                .define('#', material)
                .define('x', tool)
                .define('/', Items.STICK)
                .unlockedBy("has_tool", has(tool))
                .unlockedBy("has_stick", has(Items.STICK))
                .save(output);
    }

    private void omniTool(RecipeOutput output, ItemLike result, ItemLike tool1, ItemLike tool2, ItemLike tool3) {
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, result)
                .pattern("123")
                .pattern(" / ")
                .pattern(" / ")
                .define('1', tool1)
                .define('2', tool2)
                .define('3', tool3)
                .define('/', Items.STICK)
                .unlockedBy("has_tool1", has(tool1))
                .unlockedBy("has_tool2", has(tool2))
                .unlockedBy("has_tool3", has(tool3))
                .unlockedBy("has_stick", has(Items.STICK))
                .save(output);
    }

    private void dagger(RecipeOutput output, ItemLike result, Ingredient material) {
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, result)
                .pattern("/#")
                .define('#', material)
                .define('/', Items.STICK)
                .unlockedBy("has_stick", has(Items.STICK))
                .save(output);
    }

    private void smithing(RecipeOutput output, ItemLike base, ItemLike addition, Item result) {
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE),
                        Ingredient.of(base),
                        Ingredient.of(addition),
                        RecipeCategory.TOOLS,
                        result
                )
                .unlocks("has_base", has(base))
                .save(output, ResourceLocation.fromNamespaceAndPath(
                        MoreTools.MOD_ID,
                        BuiltInRegistries.ITEM.getKey(result).getPath() + "_smithing"
                ));
    }
}
