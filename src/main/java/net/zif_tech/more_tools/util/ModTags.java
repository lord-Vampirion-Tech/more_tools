package net.zif_tech.more_tools.util;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.zif_tech.more_tools.MoreTools;

public class ModTags {

  public static class Blocks {
    public static final TagKey<Block> MULTI_TOOL_MINEABLE = createTag("multi_tool_mineable");
//        public static final TagKey<Block> INCORRECT_FOR_COPPER_TOOL = createTag("incorrect_for_copper_tool");

    private static TagKey<Block> createTag(String name) {
      return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(MoreTools.MOD_ID, name));
    }
  }

  public static class Items {
    public static final TagKey<Item> BIG_SHOVELS = createTag("big_shovels");
    public static final TagKey<Item> BIG_AXES = createTag("big_axes");
    public static final TagKey<Item> BIG_PICKAXES = createTag("bix_pickaxes");
    public static final TagKey<Item> BIG_HOES = createTag("big_hoes");
    public static final TagKey<Item> BIG_SWORDS = createTag("big_swords");
    public static final TagKey<Item> SMALL_SWORDS = createTag("small_swords");

    public static final TagKey<Item> BIG_TOOLS = createTag("big_tools");
    public static final TagKey<Item> OMNI_TOOLS = createTag("omni_tools");

    private static TagKey<Item> createTag(String name) {
      return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(MoreTools.MOD_ID, name));
    }
  }
}
