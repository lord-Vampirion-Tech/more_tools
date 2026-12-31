package net.zif_tech.more_tools.item.custom;

import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;
import net.zif_tech.more_tools.util.ModComponents;

public class ModHammerItem extends PickaxeItem {

  public ModHammerItem(
    Tier tier,
    float attackDamage,
    float attackSpeed,
    int size,
    int deep
  ) {
    super(
      tier,
      new Item.Properties()
        .component(ModComponents.SIZE.get(), size)
        .component(ModComponents.DEEP.get(), deep)
        .attributes(DiggerItem.createAttributes(tier, attackDamage, attackSpeed))
    );
  }
}
