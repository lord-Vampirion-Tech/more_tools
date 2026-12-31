package net.zif_tech.more_tools.item.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.zif_tech.more_tools.util.ModComponents;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ModBigOmniToolItem extends ModOmniToolItem implements ModAreaToolItem {
    private final int size;
    private final int deep;

    public ModBigOmniToolItem(Tier tier, float attackDamage, float attackSpeed, int size, int deep) {
        super(tier, attackDamage, attackSpeed,
            new Item.Properties()
                .component(ModComponents.SIZE, size)
                .component(ModComponents.DEEP, deep)
                .attributes(net.minecraft.world.item.DiggerItem.createAttributes(tier, attackDamage, attackSpeed)));
        this.size = size;
        this.deep = deep;
    }

    @Override
    public int getSize(ItemStack stack) {
        return stack.getOrDefault(ModComponents.SIZE, size);
    }

    @Override
    public int getDeep(ItemStack stack) {
        return stack.getOrDefault(ModComponents.DEEP, deep);
    }

    @Override
    public boolean shouldBreakArea() {
        return true;
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, Item.@NotNull TooltipContext context,
                               @NotNull List<Component> tooltip, @NotNull TooltipFlag flag) {
        appendAreaTooltip(stack, tooltip);
        super.appendHoverText(stack, context, tooltip, flag);
    }
}
