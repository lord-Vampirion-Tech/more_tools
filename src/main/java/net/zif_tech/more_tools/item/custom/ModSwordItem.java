package net.zif_tech.more_tools.item.custom;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;

public class ModSwordItem extends SwordItem {
  public ModSwordItem(Tier tier, int attackDamage, float attackSpeed) {
    super(tier, new Item.Properties().attributes(
      SwordItem.createAttributes(tier, attackDamage, attackSpeed)
    ));
  }
}
