package net.zif_tech.more_tools.item.custom;

import net.minecraft.world.item.ItemStack;

public interface ModAreaToolItem {
  int getSize(ItemStack stack);
  int getDeep(ItemStack stack);
}
