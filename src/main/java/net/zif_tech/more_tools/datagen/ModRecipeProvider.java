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
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.ItemLike;
import net.zif_tech.more_tools.MoreTools;
import net.zif_tech.more_tools.item.ModItems;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;

import java.util.concurrent.CompletableFuture;

public final class ModRecipeProvider extends FabricRecipeProvider {

    public ModRecipeProvider(
            FabricDataOutput output,
            CompletableFuture<HolderLookup.Provider> registries
    ) {
        super(output, registries);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registryLookup, RecipeOutput exporter) {
        return new RecipeProvider(registryLookup, exporter) {
            @Override
            public void buildRecipes() {
        RecipeOutput output = exporter;
        Ingredient stone = Ingredient.of(ItemTags.STONE_TOOL_MATERIALS);

        // Netherite smithing upgrades.
        smithing(output, ModItems.DIAMOND_BIG_SHOVEL, Items.NETHERITE_BLOCK, ModItems.NETHERITE_BIG_SHOVEL);
        smithing(output, ModItems.DIAMOND_BIG_SHOVEL_LVL_2, Items.NETHERITE_BLOCK, ModItems.NETHERITE_BIG_SHOVEL_LVL_2);
        smithing(output, ModItems.DIAMOND_BIG_SHOVEL_LVL_3, Items.NETHERITE_BLOCK, ModItems.NETHERITE_BIG_SHOVEL_LVL_3);

        smithing(output, ModItems.DIAMOND_CLEAVER, Items.NETHERITE_BLOCK, ModItems.NETHERITE_CLEAVER);
        smithing(output, ModItems.DIAMOND_CLEAVER_LVL_2, Items.NETHERITE_BLOCK, ModItems.NETHERITE_CLEAVER_LVL_2);
        smithing(output, ModItems.DIAMOND_CLEAVER_LVL_3, Items.NETHERITE_BLOCK, ModItems.NETHERITE_CLEAVER_LVL_3);

        smithing(output, ModItems.DIAMOND_HAMMER, Items.NETHERITE_BLOCK, ModItems.NETHERITE_HAMMER);
        smithing(output, ModItems.DIAMOND_HAMMER_LVL_2, Items.NETHERITE_BLOCK, ModItems.NETHERITE_HAMMER_LVL_2);
        smithing(output, ModItems.DIAMOND_HAMMER_LVL_3, Items.NETHERITE_BLOCK, ModItems.NETHERITE_HAMMER_LVL_3);

        smithing(output, ModItems.DIAMOND_BIG_HOE, Items.NETHERITE_BLOCK, ModItems.NETHERITE_BIG_HOE);
        smithing(output, ModItems.DIAMOND_BIG_HOE_LVL_2, Items.NETHERITE_BLOCK, ModItems.NETHERITE_BIG_HOE_LVL_2);
        smithing(output, ModItems.DIAMOND_BIG_HOE_LVL_3, Items.NETHERITE_BLOCK, ModItems.NETHERITE_BIG_HOE_LVL_3);

        smithing(output, ModItems.DIAMOND_OMNI_TOOL, Items.NETHERITE_INGOT, ModItems.NETHERITE_OMNI_TOOL);
        smithing(output, ModItems.DIAMOND_BIG_OMNI_TOOL, Items.NETHERITE_BLOCK, ModItems.NETHERITE_BIG_OMNI_TOOL);

        smithing(output, ModItems.DIAMOND_DAGGER, Items.NETHERITE_INGOT, ModItems.NETHERITE_DAGGER);
        smithing(output, ModItems.DIAMOND_BROADSWORD, Items.NETHERITE_BLOCK, ModItems.NETHERITE_BROADSWORD);

        // Omni tools.
        omniTool(output, ModItems.STONE_OMNI_TOOL, Items.STONE_SHOVEL, Items.STONE_PICKAXE, Items.STONE_AXE);
        omniTool(output, ModItems.IRON_OMNI_TOOL, Items.IRON_SHOVEL, Items.IRON_PICKAXE, Items.IRON_AXE);
        omniTool(output, ModItems.GOLDEN_OMNI_TOOL, Items.GOLDEN_SHOVEL, Items.GOLDEN_PICKAXE, Items.GOLDEN_AXE);
        omniTool(output, ModItems.DIAMOND_OMNI_TOOL, Items.DIAMOND_SHOVEL, Items.DIAMOND_PICKAXE, Items.DIAMOND_AXE);

        bigTool(output, ModItems.IRON_BIG_OMNI_TOOL, ModItems.IRON_OMNI_TOOL, Ingredient.of(Items.IRON_BLOCK));
        bigTool(output, ModItems.GOLDEN_BIG_OMNI_TOOL, ModItems.GOLDEN_OMNI_TOOL, Ingredient.of(Items.GOLD_BLOCK));
        bigTool(output, ModItems.DIAMOND_BIG_OMNI_TOOL, ModItems.DIAMOND_OMNI_TOOL, Ingredient.of(Items.DIAMOND_BLOCK));

        // Daggers.
        dagger(output, ModItems.STONE_DAGGER, stone);
        dagger(output, ModItems.IRON_DAGGER, Ingredient.of(Items.IRON_INGOT));
        dagger(output, ModItems.GOLDEN_DAGGER, Ingredient.of(Items.GOLD_INGOT));
        dagger(output, ModItems.DIAMOND_DAGGER, Ingredient.of(Items.DIAMOND));

        // Broadswords.
        bigTool(output, ModItems.STONE_BROADSWORD, Items.STONE_SWORD, stone);
        bigTool(output, ModItems.IRON_BROADSWORD, Items.IRON_SWORD, Ingredient.of(Items.IRON_INGOT));
        bigTool(output, ModItems.GOLDEN_BROADSWORD, Items.GOLDEN_SWORD, Ingredient.of(Items.GOLD_INGOT));
        bigTool(output, ModItems.DIAMOND_BROADSWORD, Items.DIAMOND_SWORD, Ingredient.of(Items.DIAMOND));

        // Big shovels.
        bigTool(output, ModItems.STONE_BIG_SHOVEL, Items.STONE_SHOVEL, stone);
        bigTool(output, ModItems.IRON_BIG_SHOVEL, Items.IRON_SHOVEL, Ingredient.of(Items.IRON_BLOCK));
        bigTool(output, ModItems.IRON_BIG_SHOVEL_LVL_2, ModItems.IRON_BIG_SHOVEL, Ingredient.of(Items.IRON_BLOCK));
        bigTool(output, ModItems.GOLDEN_BIG_SHOVEL, Items.GOLDEN_SHOVEL, Ingredient.of(Items.GOLD_BLOCK));
        bigTool(output, ModItems.GOLDEN_BIG_SHOVEL_LVL_2, ModItems.GOLDEN_BIG_SHOVEL, Ingredient.of(Items.GOLD_BLOCK));
        bigTool(output, ModItems.DIAMOND_BIG_SHOVEL, Items.DIAMOND_SHOVEL, Ingredient.of(Items.DIAMOND_BLOCK));
        bigTool(output, ModItems.DIAMOND_BIG_SHOVEL_LVL_2, ModItems.DIAMOND_BIG_SHOVEL, Ingredient.of(Items.DIAMOND_BLOCK));
        bigTool(output, ModItems.DIAMOND_BIG_SHOVEL_LVL_3, ModItems.DIAMOND_BIG_SHOVEL_LVL_2, Ingredient.of(Items.DIAMOND_BLOCK));

        // Cleavers.
        bigTool(output, ModItems.STONE_CLEAVER, Items.STONE_AXE, stone);
        bigTool(output, ModItems.IRON_CLEAVER, Items.IRON_AXE, Ingredient.of(Items.IRON_BLOCK));
        bigTool(output, ModItems.IRON_CLEAVER_LVL_2, ModItems.IRON_CLEAVER, Ingredient.of(Items.IRON_BLOCK));
        bigTool(output, ModItems.GOLDEN_CLEAVER, Items.GOLDEN_AXE, Ingredient.of(Items.GOLD_BLOCK));
        bigTool(output, ModItems.GOLDEN_CLEAVER_LVL_2, ModItems.GOLDEN_CLEAVER, Ingredient.of(Items.GOLD_BLOCK));
        bigTool(output, ModItems.DIAMOND_CLEAVER, Items.DIAMOND_AXE, Ingredient.of(Items.DIAMOND_BLOCK));
        bigTool(output, ModItems.DIAMOND_CLEAVER_LVL_2, ModItems.DIAMOND_CLEAVER, Ingredient.of(Items.DIAMOND_BLOCK));
        bigTool(output, ModItems.DIAMOND_CLEAVER_LVL_3, ModItems.DIAMOND_CLEAVER_LVL_2, Ingredient.of(Items.DIAMOND_BLOCK));

        // Hammers.
        bigTool(output, ModItems.STONE_HAMMER, Items.STONE_PICKAXE, stone);
        bigTool(output, ModItems.IRON_HAMMER, Items.IRON_PICKAXE, Ingredient.of(Items.IRON_BLOCK));
        bigTool(output, ModItems.IRON_HAMMER_LVL_2, ModItems.IRON_HAMMER, Ingredient.of(Items.IRON_BLOCK));
        bigTool(output, ModItems.GOLDEN_HAMMER, Items.GOLDEN_PICKAXE, Ingredient.of(Items.GOLD_BLOCK));
        bigTool(output, ModItems.GOLDEN_HAMMER_LVL_2, ModItems.GOLDEN_HAMMER, Ingredient.of(Items.GOLD_BLOCK));
        bigTool(output, ModItems.DIAMOND_HAMMER, Items.DIAMOND_PICKAXE, Ingredient.of(Items.DIAMOND_BLOCK));
        bigTool(output, ModItems.DIAMOND_HAMMER_LVL_2, ModItems.DIAMOND_HAMMER, Ingredient.of(Items.DIAMOND_BLOCK));
        bigTool(output, ModItems.DIAMOND_HAMMER_LVL_3, ModItems.DIAMOND_HAMMER_LVL_2, Ingredient.of(Items.DIAMOND_BLOCK));

        // Big hoes.
        bigTool(output, ModItems.STONE_BIG_HOE, Items.STONE_HOE, stone);
        bigTool(output, ModItems.IRON_BIG_HOE, Items.IRON_HOE, Ingredient.of(Items.IRON_BLOCK));
        bigTool(output, ModItems.IRON_BIG_HOE_LVL_2, ModItems.IRON_BIG_HOE, Ingredient.of(Items.IRON_BLOCK));
        bigTool(output, ModItems.GOLDEN_BIG_HOE, Items.GOLDEN_HOE, Ingredient.of(Items.GOLD_BLOCK));
        bigTool(output, ModItems.GOLDEN_BIG_HOE_LVL_2, ModItems.GOLDEN_BIG_HOE, Ingredient.of(Items.GOLD_BLOCK));
        bigTool(output, ModItems.DIAMOND_BIG_HOE, Items.DIAMOND_HOE, Ingredient.of(Items.DIAMOND_BLOCK));
        bigTool(output, ModItems.DIAMOND_BIG_HOE_LVL_2, ModItems.DIAMOND_BIG_HOE, Ingredient.of(Items.DIAMOND_BLOCK));
        bigTool(output, ModItems.DIAMOND_BIG_HOE_LVL_3, ModItems.DIAMOND_BIG_HOE_LVL_2, Ingredient.of(Items.DIAMOND_BLOCK));
    
            }
        };
    }

    private void bigTool(RecipeOutput output, ItemLike result, ItemLike tool, Ingredient material) {
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, result)
                .pattern("#x#")
                .pattern(" / ")
                .pattern(" / ")
                .define('#', material)
                .define('x', tool)
                .define('/', Items.STICK)
                .unlockedBy("has_tool", InventoryChangeTrigger.TriggerInstance.hasItems(tool))
                .unlockedBy("has_stick", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STICK))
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
                .unlockedBy("has_tool1", InventoryChangeTrigger.TriggerInstance.hasItems(tool1))
                .unlockedBy("has_tool2", InventoryChangeTrigger.TriggerInstance.hasItems(tool2))
                .unlockedBy("has_tool3", InventoryChangeTrigger.TriggerInstance.hasItems(tool3))
                .unlockedBy("has_stick", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STICK))
                .save(output);
    }

    private void dagger(RecipeOutput output, ItemLike result, Ingredient material) {
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, result)
                .pattern("/#")
                .define('#', material)
                .define('/', Items.STICK)
                .unlockedBy("has_stick", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STICK))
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
                .unlocks("has_base", InventoryChangeTrigger.TriggerInstance.hasItems(base))
                .save(output, ResourceLocation.fromNamespaceAndPath(
                        MoreTools.MOD_ID,
                        BuiltInRegistries.ITEM.getKey(result).getPath() + "_smithing"
                ));
    }
}
