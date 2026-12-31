package net.zif_tech.more_tools.item.custom;

import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;

public class ModHammerItem extends PickaxeItem {

    public ModHammerItem(
            Tier tier,
            float attackDamage,
            float attackSpeed,
            Item.Properties properties
    ) {
        super(
                tier,
                properties.attributes(
                        DiggerItem.createAttributes(tier, attackDamage, attackSpeed)
                )
        );
    }
}
