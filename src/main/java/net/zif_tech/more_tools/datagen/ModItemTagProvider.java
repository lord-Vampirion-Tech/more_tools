package net.zif_tech.more_tools.datagen;

import net.minecraft.core.HolderLookup;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.tags.ItemTags;
import net.zif_tech.more_tools.item.ModItems;
import net.zif_tech.more_tools.util.ModTags;

import java.util.concurrent.CompletableFuture;

public final class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {

  public ModItemTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
    super(output, lookupProvider);
  }


  @Override
  protected void addTags(HolderLookup.Provider provider) {


    getOrCreateTagBuilder(ModTags.Items.BIG_SHOVELS)
      .add(ModItems.STONE_BIG_SHOVEL)
      .add(ModItems.IRON_BIG_SHOVEL, ModItems.IRON_BIG_SHOVEL_LVL_2)
      .add(ModItems.GOLDEN_BIG_SHOVEL,ModItems.GOLDEN_BIG_SHOVEL_LVL_2)
      .add(ModItems.DIAMOND_BIG_SHOVEL, ModItems.DIAMOND_BIG_SHOVEL_LVL_2, ModItems.DIAMOND_BIG_SHOVEL_LVL_3)
      .add(ModItems.NETHERITE_BIG_SHOVEL, ModItems.NETHERITE_BIG_SHOVEL_LVL_2, ModItems.NETHERITE_BIG_SHOVEL_LVL_3);

    getOrCreateTagBuilder(ModTags.Items.BIG_AXES)
      .add(ModItems.STONE_CLEAVER)
      .add(ModItems.IRON_CLEAVER, ModItems.IRON_CLEAVER_LVL_2)
      .add(ModItems.GOLDEN_CLEAVER, ModItems.GOLDEN_CLEAVER_LVL_2)
      .add(ModItems.DIAMOND_CLEAVER, ModItems.DIAMOND_CLEAVER_LVL_2, ModItems.DIAMOND_CLEAVER_LVL_3)
      .add(ModItems.NETHERITE_CLEAVER, ModItems.NETHERITE_CLEAVER_LVL_2, ModItems.NETHERITE_CLEAVER_LVL_3);

    getOrCreateTagBuilder(ModTags.Items.BIG_PICKAXES)
      .add(ModItems.STONE_HAMMER)
      .add(ModItems.IRON_HAMMER, ModItems.IRON_HAMMER_LVL_2)
      .add(ModItems.GOLDEN_HAMMER, ModItems.GOLDEN_HAMMER_LVL_2)
      .add(ModItems.DIAMOND_HAMMER, ModItems.DIAMOND_HAMMER_LVL_2, ModItems.DIAMOND_HAMMER_LVL_3)
      .add(ModItems.NETHERITE_HAMMER, ModItems.NETHERITE_HAMMER_LVL_2, ModItems.NETHERITE_HAMMER_LVL_3);

    getOrCreateTagBuilder(ModTags.Items.BIG_HOES)
      .add(ModItems.STONE_BIG_HOE)
      .add(ModItems.IRON_BIG_HOE, ModItems.IRON_BIG_HOE_LVL_2)
      .add(ModItems.GOLDEN_BIG_HOE, ModItems.GOLDEN_BIG_HOE_LVL_2)
      .add(ModItems.DIAMOND_BIG_HOE, ModItems.DIAMOND_BIG_HOE_LVL_2, ModItems.DIAMOND_BIG_HOE_LVL_3)
      .add(ModItems.NETHERITE_BIG_HOE, ModItems.NETHERITE_BIG_HOE_LVL_2, ModItems.NETHERITE_BIG_HOE_LVL_3);

    getOrCreateTagBuilder(ModTags.Items.BIG_SWORDS)
      .add(ModItems.STONE_BROADSWORD)
      .add(ModItems.IRON_BROADSWORD)
      .add(ModItems.GOLDEN_BROADSWORD)
      .add(ModItems.DIAMOND_BROADSWORD)
      .add(ModItems.NETHERITE_BROADSWORD);

    getOrCreateTagBuilder(ModTags.Items.SMALL_SWORDS)
      .add(ModItems.STONE_DAGGER)
      .add(ModItems.IRON_DAGGER)
      .add(ModItems.GOLDEN_DAGGER)
      .add(ModItems.DIAMOND_DAGGER)
      .add(ModItems.NETHERITE_DAGGER);

    getOrCreateTagBuilder(ModTags.Items.OMNI_TOOLS)
      .add(ModItems.STONE_OMNI_TOOL)
      .add(ModItems.IRON_OMNI_TOOL, ModItems.IRON_BIG_OMNI_TOOL)
      .add(ModItems.GOLDEN_OMNI_TOOL, ModItems.GOLDEN_BIG_OMNI_TOOL)
      .add(ModItems.DIAMOND_OMNI_TOOL, ModItems.DIAMOND_BIG_OMNI_TOOL)
      .add(ModItems.NETHERITE_OMNI_TOOL, ModItems.NETHERITE_BIG_OMNI_TOOL);

    getOrCreateTagBuilder(ModTags.Items.BIG_TOOLS)
      .forceAddTag(ModTags.Items.BIG_SHOVELS)
      .forceAddTag(ModTags.Items.BIG_AXES)
      .forceAddTag(ModTags.Items.BIG_PICKAXES)
      .forceAddTag(ModTags.Items.BIG_HOES)
      .forceAddTag(ModTags.Items.BIG_SWORDS);

    getOrCreateTagBuilder(ItemTags.MINING_ENCHANTABLE)
      .forceAddTag(ModTags.Items.OMNI_TOOLS)
      .forceAddTag(ModTags.Items.BIG_TOOLS);

    getOrCreateTagBuilder(ItemTags.MINING_LOOT_ENCHANTABLE)
      .forceAddTag(ModTags.Items.OMNI_TOOLS)
      .forceAddTag(ModTags.Items.BIG_TOOLS);

    getOrCreateTagBuilder(ItemTags.SHARP_WEAPON_ENCHANTABLE)
      .forceAddTag(ModTags.Items.OMNI_TOOLS)
      .forceAddTag(ModTags.Items.BIG_SWORDS)
      .forceAddTag(ModTags.Items.SMALL_SWORDS);

    getOrCreateTagBuilder(ItemTags.DURABILITY_ENCHANTABLE)
      .forceAddTag(ModTags.Items.OMNI_TOOLS)
      .forceAddTag(ModTags.Items.BIG_TOOLS)
      .forceAddTag(ModTags.Items.SMALL_SWORDS);
  }
}
