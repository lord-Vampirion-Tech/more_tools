package net.zif_tech.more_tools.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.zif_tech.more_tools.MoreTools;
import net.zif_tech.more_tools.item.custom.ModHammerItem;
import net.zif_tech.more_tools.item.custom.ModOmniToolItem;
import net.zif_tech.more_tools.item.custom.ModBigOmniToolItem;
import net.zif_tech.more_tools.item.custom.ModCleaverItem;
import net.zif_tech.more_tools.item.custom.ModHoeItem;
import net.zif_tech.more_tools.item.custom.ModShovelItem;
import net.zif_tech.more_tools.item.custom.ModSwordItem;

import static net.zif_tech.more_tools.util.ModToolMaterials.CUSTOM;

public final class ModItems {
  public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MoreTools.MOD_ID);

  private static Tier materialTool(Tier tier, float durability, float miningSpeed) {
    return CUSTOM(tier, durability, miningSpeed);
  }

  // STONE TOOLS
  public static final DeferredItem<ModShovelItem> STONE_BIG_SHOVEL = ITEMS.register("stone_big_shovel", () -> new ModShovelItem(
    materialTool(Tiers.STONE, 3.5f, 1f), 2f, -2.8f, 1, 0));
  public static final DeferredItem<ModCleaverItem> STONE_CLEAVER = ITEMS.register("stone_cleaver", () -> new ModCleaverItem(
    materialTool(Tiers.STONE, 3.5f, 1f), 8f, -3.5f, 1, 0));
  public static final DeferredItem<ModHammerItem> STONE_HAMMER = ITEMS.register("stone_hammer", () -> new ModHammerItem(
    materialTool(Tiers.STONE, 3.5f, 1f), 2f, -2.8f, 1, 0));
  public static final DeferredItem<ModHoeItem> STONE_BIG_HOE = ITEMS.register("stone_big_hoe", () -> new ModHoeItem(
    materialTool(Tiers.STONE, 3.5f, 1f), -1f, -1.5f, 1, 0));

  public static final DeferredItem<ModOmniToolItem> STONE_OMNI_TOOL = ITEMS.register("stone_omni_tool", () -> new ModOmniToolItem(
    materialTool(Tiers.STONE, 3.5f, 1f), 5f, -2.8f));

  public static final DeferredItem<ModSwordItem> STONE_BROADSWORD = ITEMS.register("stone_broadsword", () -> new ModSwordItem(
    materialTool(Tiers.STONE, 2f, 0f), 8, -3.5f));
  public static final DeferredItem<ModSwordItem> STONE_DAGGER = ITEMS.register("stone_dagger", () -> new ModSwordItem(
    materialTool(Tiers.STONE, 0.5f, 0f), 0, -1.5f));

  // IRON TOOLS
  public static final DeferredItem<ModShovelItem> IRON_BIG_SHOVEL = ITEMS.register("iron_big_shovel", () -> new ModShovelItem(
    materialTool(Tiers.IRON, 3.5f, 1f), 2f, -2.8f, 1, 0));
  public static final DeferredItem<ModCleaverItem> IRON_CLEAVER = ITEMS.register("iron_cleaver", () -> new ModCleaverItem(
    materialTool(Tiers.IRON, 3.5f, 1f), 8f, -3.5f, 1, 0));
  public static final DeferredItem<ModHammerItem> IRON_HAMMER = ITEMS.register("iron_hammer", () -> new ModHammerItem(
    materialTool(Tiers.IRON, 3.5f, 1f), 2f, -2.8f, 1, 0));
  public static final DeferredItem<ModHoeItem> IRON_BIG_HOE = ITEMS.register("iron_big_hoe", () -> new ModHoeItem(
    materialTool(Tiers.IRON, 3.5f, 1f), -1f, -1.5f, 1, 0));

  public static final DeferredItem<ModShovelItem> IRON_BIG_SHOVEL_LVL_2 = ITEMS.register("iron_big_shovel_lvl_2", () -> new ModShovelItem(
    materialTool(Tiers.IRON, 4.5f, 1.5f), 2f, -2.8f, 2, 0));
  public static final DeferredItem<ModCleaverItem> IRON_CLEAVER_LVL_2 = ITEMS.register("iron_cleaver_lvl_2", () -> new ModCleaverItem(
    materialTool(Tiers.IRON, 4.5f, 1.5f), 9f, -3.7f, 2, 0));
  public static final DeferredItem<ModHammerItem> IRON_HAMMER_LVL_2 = ITEMS.register("iron_hammer_lvl_2", () -> new ModHammerItem(
    materialTool(Tiers.IRON, 4.5f, 1.5f), 2f, -2.8f, 2, 0));
  public static final DeferredItem<ModHoeItem> IRON_BIG_HOE_LVL_2 = ITEMS.register("iron_big_hoe_lvl_2", () -> new ModHoeItem(
    materialTool(Tiers.IRON, 4.5f, 1.5f), 0f, -1.8f, 2, 0));

  public static final DeferredItem<ModBigOmniToolItem> IRON_BIG_OMNI_TOOL = ITEMS.register("iron_big_omni_tool", () -> new ModBigOmniToolItem(
    materialTool(Tiers.IRON, 4f, 2f), 6f, -3f, 1, 0));
  public static final DeferredItem<ModOmniToolItem> IRON_OMNI_TOOL = ITEMS.register("iron_omni_tool", () -> new ModOmniToolItem(
    materialTool(Tiers.IRON, 3.5f, 1f), 5f, -2f));

  public static final DeferredItem<ModSwordItem> IRON_BROADSWORD = ITEMS.register("iron_broadsword", () -> new ModSwordItem(
    materialTool(Tiers.IRON, 2f, 0f), 8, -3.5f));
  public static final DeferredItem<ModSwordItem> IRON_DAGGER = ITEMS.register("iron_dagger", () -> new ModSwordItem(
    materialTool(Tiers.IRON, 0.5f, 0f), 0, -1.5f));

  // GOLDEN TOOLS
  public static final DeferredItem<ModShovelItem> GOLDEN_BIG_SHOVEL = ITEMS.register("golden_big_shovel", () -> new ModShovelItem(
    materialTool(Tiers.GOLD, 2f, 2f), 2f, -2.8f, 1, 0  ));
  public static final DeferredItem<ModCleaverItem> GOLDEN_CLEAVER = ITEMS.register("golden_cleaver", () -> new ModCleaverItem(
    materialTool(Tiers.GOLD, 2f, 2f), 8f, -3.5f, 1, 0  ));
  public static final DeferredItem<ModHammerItem> GOLDEN_HAMMER = ITEMS.register("golden_hammer", () -> new ModHammerItem(
    materialTool(Tiers.GOLD, 2f, 2f), 2f, -2.8f, 1, 0  ));
  public static final DeferredItem<ModHoeItem> GOLDEN_BIG_HOE = ITEMS.register("golden_big_hoe", () -> new ModHoeItem(
    materialTool(Tiers.GOLD, 2f, 2f), 0f, -1.5f, 1, 0  ));

  public static final DeferredItem<ModShovelItem> GOLDEN_BIG_SHOVEL_LVL_2 = ITEMS.register("golden_big_shovel_lvl_2", () -> new ModShovelItem(
    materialTool(Tiers.GOLD, 3f, 3f), 1f, -1.8f, 2, 0  ));
  public static final DeferredItem<ModCleaverItem> GOLDEN_CLEAVER_LVL_2 = ITEMS.register("golden_cleaver_lvl_2", () -> new ModCleaverItem(
    materialTool(Tiers.GOLD, 3f, 3f), 9f, -2.5f, 2, 0  ));
  public static final DeferredItem<ModHammerItem> GOLDEN_HAMMER_LVL_2 = ITEMS.register("golden_hammer_lvl_2", () -> new ModHammerItem(
    materialTool(Tiers.GOLD, 3f, 3f), 3f, -1.8f, 2, 0  ));
  public static final DeferredItem<ModHoeItem> GOLDEN_BIG_HOE_LVL_2 = ITEMS.register("golden_big_hoe_lvl_2", () -> new ModHoeItem(
    materialTool(Tiers.GOLD, 3f, 3f), 1f, -0.5f, 2, 0  ));

  public static final DeferredItem<ModBigOmniToolItem> GOLDEN_BIG_OMNI_TOOL = ITEMS.register("golden_big_omni_tool", () -> new ModBigOmniToolItem(
    materialTool(Tiers.GOLD, 4f, 2f), 6f, -3f, 1, 0));
  public static final DeferredItem<ModOmniToolItem> GOLDEN_OMNI_TOOL = ITEMS.register("golden_omni_tool", () -> new ModOmniToolItem(
    materialTool(Tiers.GOLD, 2f, 2f), 5f, -2f));

  public static final DeferredItem<ModSwordItem> GOLDEN_BROADSWORD = ITEMS.register("golden_broadsword", () -> new ModSwordItem(
    materialTool(Tiers.GOLD, 2f, 0f), 8, -3.5f));
  public static final DeferredItem<ModSwordItem> GOLDEN_DAGGER = ITEMS.register("golden_dagger", () -> new ModSwordItem(
    materialTool(Tiers.GOLD, 0.5f, 0f), 0, -1.5f));

  // DIAMOND TOOLS
  public static final DeferredItem<ModShovelItem> DIAMOND_BIG_SHOVEL = ITEMS.register("diamond_big_shovel", () -> new ModShovelItem(
    materialTool(Tiers.DIAMOND, 3.5f, 1f), 2f, -2.8f, 1, 0));
  public static final DeferredItem<ModCleaverItem> DIAMOND_CLEAVER = ITEMS.register("diamond_cleaver", () -> new ModCleaverItem(
    materialTool(Tiers.DIAMOND, 3.5f, 1f), 7f, -3.5f, 1, 0));
  public static final DeferredItem<ModHammerItem> DIAMOND_HAMMER = ITEMS.register("diamond_hammer", () -> new ModHammerItem(
    materialTool(Tiers.DIAMOND, 3.5f, 1f), 2f, -2.8f, 1, 0));
  public static final DeferredItem<ModHoeItem> DIAMOND_BIG_HOE = ITEMS.register("diamond_big_hoe", () -> new ModHoeItem(
    materialTool(Tiers.DIAMOND, 3.5f, 1f), -2f, 0f, 1, 0));

  public static final DeferredItem<ModShovelItem> DIAMOND_BIG_SHOVEL_LVL_2 = ITEMS.register("diamond_big_shovel_lvl_2", () -> new ModShovelItem(
    materialTool(Tiers.DIAMOND, 4.5f, 1.5f), 2f, -2.8f, 2, 0));
  public static final DeferredItem<ModCleaverItem> DIAMOND_CLEAVER_LVL_2 = ITEMS.register("diamond_cleaver_lvl_2", () -> new ModCleaverItem(
    materialTool(Tiers.DIAMOND, 4.5f, 1.5f), 8f, -3.7f, 2, 0));
  public static final DeferredItem<ModHammerItem> DIAMOND_HAMMER_LVL_2 = ITEMS.register("diamond_hammer_lvl_2", () -> new ModHammerItem(
    materialTool(Tiers.DIAMOND, 4.5f, 1.5f), 2f, -2.8f, 2, 0));
  public static final DeferredItem<ModHoeItem> DIAMOND_BIG_HOE_LVL_2 = ITEMS.register("diamond_big_hoe_lvl_2", () -> new ModHoeItem(
    materialTool(Tiers.DIAMOND, 4.5f, 1.5f), -1f, 0f, 2, 0));

  public static final DeferredItem<ModShovelItem> DIAMOND_BIG_SHOVEL_LVL_3 = ITEMS.register("diamond_big_shovel_lvl_3", () -> new ModShovelItem(
    materialTool(Tiers.DIAMOND, 5.5f, 2f), 2f, -2.8f, 2, 2));
  public static final DeferredItem<ModCleaverItem> DIAMOND_CLEAVER_LVL_3 = ITEMS.register("diamond_cleaver_lvl_3", () -> new ModCleaverItem(
    materialTool(Tiers.DIAMOND, 5.5f, 2f), 10f, -3.8f, 2, 2));
  public static final DeferredItem<ModHammerItem> DIAMOND_HAMMER_LVL_3 = ITEMS.register("diamond_hammer_lvl_3", () -> new ModHammerItem(
    materialTool(Tiers.DIAMOND, 5.5f, 2f), 2f, -2.6f, 2, 2));
  public static final DeferredItem<ModHoeItem> DIAMOND_BIG_HOE_LVL_3 = ITEMS.register("diamond_big_hoe_lvl_3", () -> new ModHoeItem(
    materialTool(Tiers.DIAMOND, 5.5f, 2f), -1f, 0f, 2, 2));

  public static final DeferredItem<ModBigOmniToolItem> DIAMOND_BIG_OMNI_TOOL = ITEMS.register("diamond_big_omni_tool", () -> new ModBigOmniToolItem(
    materialTool(Tiers.DIAMOND, 4f, 2f), 6f, -3f, 1, 0));
  public static final DeferredItem<ModOmniToolItem> DIAMOND_OMNI_TOOL = ITEMS.register("diamond_omni_tool", () -> new ModOmniToolItem(
    materialTool(Tiers.DIAMOND, 3.5f, 1f), 5f, -2f));

  public static final DeferredItem<ModSwordItem> DIAMOND_BROADSWORD = ITEMS.register("diamond_broadsword", () -> new ModSwordItem(
    materialTool(Tiers.DIAMOND, 2f, 0f), 8, -3.5f));
  public static final DeferredItem<ModSwordItem> DIAMOND_DAGGER = ITEMS.register("diamond_dagger", () -> new ModSwordItem(
    materialTool(Tiers.DIAMOND, 0.5f, 0f), 0, -1.5f));

  // NETHERITE TOOLS
  public static final DeferredItem<ModShovelItem> NETHERITE_BIG_SHOVEL = ITEMS.register("netherite_big_shovel", () -> new ModShovelItem(
    materialTool(Tiers.NETHERITE, 3.5f, 1f), 2f, -2.8f, 1, 0));
  public static final DeferredItem<ModCleaverItem> NETHERITE_CLEAVER = ITEMS.register("netherite_cleaver", () -> new ModCleaverItem(
    materialTool(Tiers.NETHERITE, 3.5f, 1f), 8f, -3.5f, 1, 0));
  public static final DeferredItem<ModHammerItem> NETHERITE_HAMMER = ITEMS.register("netherite_hammer", () -> new ModHammerItem(
    materialTool(Tiers.NETHERITE, 3.5f, 1f), 2f, -2.8f, 1, 0));
  public static final DeferredItem<ModHoeItem> NETHERITE_BIG_HOE = ITEMS.register("netherite_big_hoe", () -> new ModHoeItem(
    materialTool(Tiers.NETHERITE, 3.5f, 1f), -3f, 0f, 1, 0));

  public static final DeferredItem<ModShovelItem> NETHERITE_BIG_SHOVEL_LVL_2 = ITEMS.register("netherite_big_shovel_lvl_2", () -> new ModShovelItem(
    materialTool(Tiers.NETHERITE, 4.5f, 1.5f), 2f, -2.8f, 2, 2));
  public static final DeferredItem<ModCleaverItem> NETHERITE_CLEAVER_LVL_2 = ITEMS.register("netherite_cleaver_lvl_2", () -> new ModCleaverItem(
    materialTool(Tiers.NETHERITE, 4.5f, 1.5f), 9f, -3.7f, 2, 2));
  public static final DeferredItem<ModHammerItem> NETHERITE_HAMMER_LVL_2 = ITEMS.register("netherite_hammer_lvl_2", () -> new ModHammerItem(
    materialTool(Tiers.NETHERITE, 4.5f, 1.5f), 2f, -2.8f, 2, 2));
  public static final DeferredItem<ModHoeItem> NETHERITE_BIG_HOE_LVL_2 = ITEMS.register("netherite_big_hoe_lvl_2", () -> new ModHoeItem(
    materialTool(Tiers.NETHERITE, 4.5f, 1.5f), -2f, 0f, 2, 2));

  public static final DeferredItem<ModShovelItem> NETHERITE_BIG_SHOVEL_LVL_3 = ITEMS.register("netherite_big_shovel_lvl_3", () -> new ModShovelItem(
    materialTool(Tiers.NETHERITE, 5.5f, 2f), 2f, -2.8f, 3, 2));
  public static final DeferredItem<ModCleaverItem> NETHERITE_CLEAVER_LVL_3 = ITEMS.register("netherite_cleaver_lvl_3", () -> new ModCleaverItem(
    materialTool(Tiers.NETHERITE, 5.5f, 2f), 10f, -3.8f, 3, 2));
  public static final DeferredItem<ModHammerItem> NETHERITE_HAMMER_LVL_3 = ITEMS.register("netherite_hammer_lvl_3", () -> new ModHammerItem(
    materialTool(Tiers.NETHERITE, 5.5f, 2f), 2f, -2.6f, 3, 2));
  public static final DeferredItem<ModHoeItem> NETHERITE_BIG_HOE_LVL_3 = ITEMS.register("netherite_big_hoe_lvl_3", () -> new ModHoeItem(
    materialTool(Tiers.NETHERITE, 5.5f, 2f), -1f, 0f, 3, 2));

  public static final DeferredItem<ModBigOmniToolItem> NETHERITE_BIG_OMNI_TOOL = ITEMS.register("netherite_big_omni_tool", () -> new ModBigOmniToolItem(
    materialTool(Tiers.NETHERITE, 4f, 2f), 6f, -3f, 1, 0));
  public static final DeferredItem<ModOmniToolItem> NETHERITE_OMNI_TOOL = ITEMS.register("netherite_omni_tool", () -> new ModOmniToolItem(
    materialTool(Tiers.NETHERITE, 3.5f, 1f), 5f, -2f));

  public static final DeferredItem<ModSwordItem> NETHERITE_BROADSWORD = ITEMS.register("netherite_broadsword", () -> new ModSwordItem(
    materialTool(Tiers.NETHERITE, 2f, 0f), 8, -3.5f));
  public static final DeferredItem<ModSwordItem> NETHERITE_DAGGER = ITEMS.register("netherite_dagger", () -> new ModSwordItem(
    materialTool(Tiers.NETHERITE, 0.5f, 0f), 0, -1.5f));

  private ModItems() {
  }
}
