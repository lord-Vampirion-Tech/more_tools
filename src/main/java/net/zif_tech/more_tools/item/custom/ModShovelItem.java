package net.zif_tech.more_tools.item.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.zif_tech.more_tools.util.ModComponents;

import java.util.List;

public class ModShovelItem extends ShovelItem implements ModAreaToolItem {

    public ModShovelItem(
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

    @Override
    public int getSize(ItemStack stack) {
        return stack.getOrDefault(ModComponents.SIZE.get(), 0);
    }

    @Override
    public int getDeep(ItemStack stack) {
        return stack.getOrDefault(ModComponents.DEEP.get(), 0);
    }

    @Override
    public boolean shouldBreakArea() {
        return true;
    }

    @Override
    public boolean shouldUseArea() {
        return true;
    }

    @Override
    public void appendHoverText(
        ItemStack stack,
        Item.TooltipContext context,
        List<Component> tooltip,
        TooltipFlag flag
    ) {
        appendAreaTooltip(stack, tooltip);
        super.appendHoverText(stack, context, tooltip, flag);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        return ModCustomItem.useArea(context, areaContext -> super.useOn(areaContext));
    }
}
