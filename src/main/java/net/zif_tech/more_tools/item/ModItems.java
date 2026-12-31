package net.zif_tech.more_tools.item;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import net.zif_tech.more_tools.item.custom.ModHammerItem;
import net.zif_tech.more_tools.item.custom.ModOmniToolItem;
import net.zif_tech.more_tools.item.custom.ModBigOmniToolItem;
import net.zif_tech.more_tools.item.custom.ModCleaverItem;
import net.zif_tech.more_tools.item.custom.ModHoeItem;
import net.zif_tech.more_tools.item.custom.ModShovelItem;
import net.zif_tech.more_tools.item.custom.ModSwordItem;

import static net.zif_tech.more_tools.util.ModToolMaterials.CUSTOM;

public final class ModItems {
  private static <T extends Item> T register(String name, T item) {
    return Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath("more_tools", name), item);
  }

  private static Tier materialTool(Tier tier, float durability, float miningSpeed) {
    return CUSTOM(tier, durability, miningSpeed);
  }

  // STONE TOOLS
  public static final ModShovelItem STONE_BIG_SHOVEL = register("stone_big_shovel", new ModShovelItem(
    materialTool(Tiers.STONE, 3.5f, 1f), 2f, -2.8f, 1, 0));
  public static final ModCleaverItem STONE_CLEAVER = register("stone_cleaver", new ModCleaverItem(
    materialTool(Tiers.STONE, 3.5f, 1f), 8f, -3.5f, 1, 0));
  public static final ModHammerItem STONE_HAMMER = register("stone_hammer", new ModHammerItem(
    materialTool(Tiers.STONE, 3.5f, 1f), 2f, -2.8f, 1, 0));
  public static final ModHoeItem STONE_BIG_HOE = register("stone_big_hoe", new ModHoeItem(
    materialTool(Tiers.STONE, 3.5f, 1f), -1f, -1.5f, 1, 0));

  public static final ModOmniToolItem STONE_OMNI_TOOL = register("stone_omni_tool", new ModOmniToolItem(
    materialTool(Tiers.STONE, 3.5f, 1f), 5f, -2.8f));

  public static final ModSwordItem STONE_BROADSWORD = register("stone_broadsword", new ModSwordItem(
    materialTool(Tiers.STONE, 2f, 0f), 8, -3.5f));
  public static final ModSwordItem STONE_DAGGER = register("stone_dagger", new ModSwordItem(
    materialTool(Tiers.STONE, 0.5f, 0f), 0, -1.5f));

  // IRON TOOLS
  public static final ModShovelItem IRON_BIG_SHOVEL = register("iron_big_shovel", new ModShovelItem(
    materialTool(Tiers.IRON, 3.5f, 1f), 2f, -2.8f, 1, 0));
  public static final ModCleaverItem IRON_CLEAVER = register("iron_cleaver", new ModCleaverItem(
    materialTool(Tiers.IRON, 3.5f, 1f), 8f, -3.5f, 1, 0));
  public static final ModHammerItem IRON_HAMMER = register("iron_hammer", new ModHammerItem(
    materialTool(Tiers.IRON, 3.5f, 1f), 2f, -2.8f, 1, 0));
  public static final ModHoeItem IRON_BIG_HOE = register("iron_big_hoe", new ModHoeItem(
    materialTool(Tiers.IRON, 3.5f, 1f), -1f, -1.5f, 1, 0));

  public static final ModShovelItem IRON_BIG_SHOVEL_LVL_2 = register("iron_big_shovel_lvl_2", new ModShovelItem(
    materialTool(Tiers.IRON, 4.5f, 1.5f), 2f, -2.8f, 2, 0));
  public static final ModCleaverItem IRON_CLEAVER_LVL_2 = register("iron_cleaver_lvl_2", new ModCleaverItem(
    materialTool(Tiers.IRON, 4.5f, 1.5f), 9f, -3.7f, 2, 0));
  public static final ModHammerItem IRON_HAMMER_LVL_2 = register("iron_hammer_lvl_2", new ModHammerItem(
    materialTool(Tiers.IRON, 4.5f, 1.5f), 2f, -2.8f, 2, 0));
  public static final ModHoeItem IRON_BIG_HOE_LVL_2 = register("iron_big_hoe_lvl_2", new ModHoeItem(
    materialTool(Tiers.IRON, 4.5f, 1.5f), 0f, -1.8f, 2, 0));

  public static final ModBigOmniToolItem IRON_BIG_OMNI_TOOL = register("iron_big_omni_tool", new ModBigOmniToolItem(
    materialTool(Tiers.IRON, 4f, 2f), 6f, -3f, 1, 0));
  public static final ModOmniToolItem IRON_OMNI_TOOL = register("iron_omni_tool", new ModOmniToolItem(
    materialTool(Tiers.IRON, 3.5f, 1f), 5f, -2f));

  public static final ModSwordItem IRON_BROADSWORD = register("iron_broadsword", new ModSwordItem(
    materialTool(Tiers.IRON, 2f, 0f), 8, -3.5f));
  public static final ModSwordItem IRON_DAGGER = register("iron_dagger", new ModSwordItem(
    materialTool(Tiers.IRON, 0.5f, 0f), 0, -1.5f));

  // GOLDEN TOOLS
  public static final ModShovelItem GOLDEN_BIG_SHOVEL = register("golden_big_shovel", new ModShovelItem(
    materialTool(Tiers.GOLD, 2f, 2f), 2f, -2.8f, 1, 0  ));
  public static final ModCleaverItem GOLDEN_CLEAVER = register("golden_cleaver", new ModCleaverItem(
    materialTool(Tiers.GOLD, 2f, 2f), 8f, -3.5f, 1, 0  ));
  public static final ModHammerItem GOLDEN_HAMMER = register("golden_hammer", new ModHammerItem(
    materialTool(Tiers.GOLD, 2f, 2f), 2f, -2.8f, 1, 0  ));
  public static final ModHoeItem GOLDEN_BIG_HOE = register("golden_big_hoe", new ModHoeItem(
    materialTool(Tiers.GOLD, 2f, 2f), 0f, -1.5f, 1, 0  ));

  public static final ModShovelItem GOLDEN_BIG_SHOVEL_LVL_2 = register("golden_big_shovel_lvl_2", new ModShovelItem(
    materialTool(Tiers.GOLD, 3f, 3f), 1f, -1.8f, 2, 0  ));
  public static final ModCleaverItem GOLDEN_CLEAVER_LVL_2 = register("golden_cleaver_lvl_2", new ModCleaverItem(
    materialTool(Tiers.GOLD, 3f, 3f), 9f, -2.5f, 2, 0  ));
  public static final ModHammerItem GOLDEN_HAMMER_LVL_2 = register("golden_hammer_lvl_2", new ModHammerItem(
    materialTool(Tiers.GOLD, 3f, 3f), 3f, -1.8f, 2, 0  ));
  public static final ModHoeItem GOLDEN_BIG_HOE_LVL_2 = register("golden_big_hoe_lvl_2", new ModHoeItem(
    materialTool(Tiers.GOLD, 3f, 3f), 1f, -0.5f, 2, 0  ));

  public static final ModBigOmniToolItem GOLDEN_BIG_OMNI_TOOL = register("golden_big_omni_tool", new ModBigOmniToolItem(
    materialTool(Tiers.GOLD, 4f, 2f), 6f, -3f, 1, 0));
  public static final ModOmniToolItem GOLDEN_OMNI_TOOL = register("golden_omni_tool", new ModOmniToolItem(
    materialTool(Tiers.GOLD, 2f, 2f), 5f, -2f));

  public static final ModSwordItem GOLDEN_BROADSWORD = register("golden_broadsword", new ModSwordItem(
    materialTool(Tiers.GOLD, 2f, 0f), 8, -3.5f));
  public static final ModSwordItem GOLDEN_DAGGER = register("golden_dagger", new ModSwordItem(
    materialTool(Tiers.GOLD, 0.5f, 0f), 0, -1.5f));

  // DIAMOND TOOLS
  public static final ModShovelItem DIAMOND_BIG_SHOVEL = register("diamond_big_shovel", new ModShovelItem(
    materialTool(Tiers.DIAMOND, 3.5f, 1f), 2f, -2.8f, 1, 0));
  public static final ModCleaverItem DIAMOND_CLEAVER = register("diamond_cleaver", new ModCleaverItem(
    materialTool(Tiers.DIAMOND, 3.5f, 1f), 7f, -3.5f, 1, 0));
  public static final ModHammerItem DIAMOND_HAMMER = register("diamond_hammer", new ModHammerItem(
    materialTool(Tiers.DIAMOND, 3.5f, 1f), 2f, -2.8f, 1, 0));
  public static final ModHoeItem DIAMOND_BIG_HOE = register("diamond_big_hoe", new ModHoeItem(
    materialTool(Tiers.DIAMOND, 3.5f, 1f), -2f, 0f, 1, 0));

  public static final ModShovelItem DIAMOND_BIG_SHOVEL_LVL_2 = register("diamond_big_shovel_lvl_2", new ModShovelItem(
    materialTool(Tiers.DIAMOND, 4.5f, 1.5f), 2f, -2.8f, 2, 0));
  public static final ModCleaverItem DIAMOND_CLEAVER_LVL_2 = register("diamond_cleaver_lvl_2", new ModCleaverItem(
    materialTool(Tiers.DIAMOND, 4.5f, 1.5f), 8f, -3.7f, 2, 0));
  public static final ModHammerItem DIAMOND_HAMMER_LVL_2 = register("diamond_hammer_lvl_2", new ModHammerItem(
    materialTool(Tiers.DIAMOND, 4.5f, 1.5f), 2f, -2.8f, 2, 0));
  public static final ModHoeItem DIAMOND_BIG_HOE_LVL_2 = register("diamond_big_hoe_lvl_2", new ModHoeItem(
    materialTool(Tiers.DIAMOND, 4.5f, 1.5f), -1f, 0f, 2, 0));

  public static final ModShovelItem DIAMOND_BIG_SHOVEL_LVL_3 = register("diamond_big_shovel_lvl_3", new ModShovelItem(
    materialTool(Tiers.DIAMOND, 5.5f, 2f), 2f, -2.8f, 2, 2));
  public static final ModCleaverItem DIAMOND_CLEAVER_LVL_3 = register("diamond_cleaver_lvl_3", new ModCleaverItem(
    materialTool(Tiers.DIAMOND, 5.5f, 2f), 10f, -3.8f, 2, 2));
  public static final ModHammerItem DIAMOND_HAMMER_LVL_3 = register("diamond_hammer_lvl_3", new ModHammerItem(
    materialTool(Tiers.DIAMOND, 5.5f, 2f), 2f, -2.6f, 2, 2));
  public static final ModHoeItem DIAMOND_BIG_HOE_LVL_3 = register("diamond_big_hoe_lvl_3", new ModHoeItem(
    materialTool(Tiers.DIAMOND, 5.5f, 2f), -1f, 0f, 2, 2));

  public static final ModBigOmniToolItem DIAMOND_BIG_OMNI_TOOL = register("diamond_big_omni_tool", new ModBigOmniToolItem(
    materialTool(Tiers.DIAMOND, 4f, 2f), 6f, -3f, 1, 0));
  public static final ModOmniToolItem DIAMOND_OMNI_TOOL = register("diamond_omni_tool", new ModOmniToolItem(
    materialTool(Tiers.DIAMOND, 3.5f, 1f), 5f, -2f));

  public static final ModSwordItem DIAMOND_BROADSWORD = register("diamond_broadsword", new ModSwordItem(
    materialTool(Tiers.DIAMOND, 2f, 0f), 8, -3.5f));
  public static final ModSwordItem DIAMOND_DAGGER = register("diamond_dagger", new ModSwordItem(
    materialTool(Tiers.DIAMOND, 0.5f, 0f), 0, -1.5f));

  // NETHERITE TOOLS
  public static final ModShovelItem NETHERITE_BIG_SHOVEL = register("netherite_big_shovel", new ModShovelItem(
    materialTool(Tiers.NETHERITE, 3.5f, 1f), 2f, -2.8f, 1, 0));
  public static final ModCleaverItem NETHERITE_CLEAVER = register("netherite_cleaver", new ModCleaverItem(
    materialTool(Tiers.NETHERITE, 3.5f, 1f), 8f, -3.5f, 1, 0));
  public static final ModHammerItem NETHERITE_HAMMER = register("netherite_hammer", new ModHammerItem(
    materialTool(Tiers.NETHERITE, 3.5f, 1f), 2f, -2.8f, 1, 0));
  public static final ModHoeItem NETHERITE_BIG_HOE = register("netherite_big_hoe", new ModHoeItem(
    materialTool(Tiers.NETHERITE, 3.5f, 1f), -3f, 0f, 1, 0));

  public static final ModShovelItem NETHERITE_BIG_SHOVEL_LVL_2 = register("netherite_big_shovel_lvl_2", new ModShovelItem(
    materialTool(Tiers.NETHERITE, 4.5f, 1.5f), 2f, -2.8f, 2, 2));
  public static final ModCleaverItem NETHERITE_CLEAVER_LVL_2 = register("netherite_cleaver_lvl_2", new ModCleaverItem(
    materialTool(Tiers.NETHERITE, 4.5f, 1.5f), 9f, -3.7f, 2, 2));
  public static final ModHammerItem NETHERITE_HAMMER_LVL_2 = register("netherite_hammer_lvl_2", new ModHammerItem(
    materialTool(Tiers.NETHERITE, 4.5f, 1.5f), 2f, -2.8f, 2, 2));
  public static final ModHoeItem NETHERITE_BIG_HOE_LVL_2 = register("netherite_big_hoe_lvl_2", new ModHoeItem(
    materialTool(Tiers.NETHERITE, 4.5f, 1.5f), -2f, 0f, 2, 2));

  public static final ModShovelItem NETHERITE_BIG_SHOVEL_LVL_3 = register("netherite_big_shovel_lvl_3", new ModShovelItem(
    materialTool(Tiers.NETHERITE, 5.5f, 2f), 2f, -2.8f, 3, 2));
  public static final ModCleaverItem NETHERITE_CLEAVER_LVL_3 = register("netherite_cleaver_lvl_3", new ModCleaverItem(
    materialTool(Tiers.NETHERITE, 5.5f, 2f), 10f, -3.8f, 3, 2));
  public static final ModHammerItem NETHERITE_HAMMER_LVL_3 = register("netherite_hammer_lvl_3", new ModHammerItem(
    materialTool(Tiers.NETHERITE, 5.5f, 2f), 2f, -2.6f, 3, 2));
  public static final ModHoeItem NETHERITE_BIG_HOE_LVL_3 = register("netherite_big_hoe_lvl_3", new ModHoeItem(
    materialTool(Tiers.NETHERITE, 5.5f, 2f), -1f, 0f, 3, 2));

  public static final ModBigOmniToolItem NETHERITE_BIG_OMNI_TOOL = register("netherite_big_omni_tool", new ModBigOmniToolItem(
    materialTool(Tiers.NETHERITE, 4f, 2f), 6f, -3f, 1, 0));
  public static final ModOmniToolItem NETHERITE_OMNI_TOOL = register("netherite_omni_tool", new ModOmniToolItem(
    materialTool(Tiers.NETHERITE, 3.5f, 1f), 5f, -2f));

  public static final ModSwordItem NETHERITE_BROADSWORD = register("netherite_broadsword", new ModSwordItem(
    materialTool(Tiers.NETHERITE, 2f, 0f), 8, -3.5f));
  public static final ModSwordItem NETHERITE_DAGGER = register("netherite_dagger", new ModSwordItem(
    materialTool(Tiers.NETHERITE, 0.5f, 0f), 0, -1.5f));

  private ModItems() {
  }
}
