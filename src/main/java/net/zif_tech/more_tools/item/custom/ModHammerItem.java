package net.zif_tech.more_tools.item.custom;

import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.zif_tech.more_tools.util.ModComponents;

import java.util.List;

public class ModHammerItem extends PickaxeItem implements ModAreaToolItem {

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
                        .component(ModComponents.SIZE, size)
                        .component(ModComponents.DEEP, deep)
                        .attributes(DiggerItem.createAttributes(tier, attackDamage, attackSpeed))
        );
    }

    @Override
    public boolean shouldBreakArea() {
        return true;
    }

    @Override
    public int getSize(ItemStack stack) {
        return stack.getOrDefault(ModComponents.SIZE, 0);
    }

    @Override
    public int getDeep(ItemStack stack) {
        return stack.getOrDefault(ModComponents.DEEP, 0);
    }

    @Override
    public void appendHoverText(
            ItemStack stack,
            Item.TooltipContext context,
            List<net.minecraft.network.chat.Component> tooltip,
            TooltipFlag flag
    ) {
        appendAreaTooltip(stack, tooltip);
        super.appendHoverText(stack, context, tooltip, flag);
    }
}
