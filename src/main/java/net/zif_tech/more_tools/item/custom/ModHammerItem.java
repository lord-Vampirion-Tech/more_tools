package net.zif_tech.more_tools.item.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.zif_tech.more_tools.util.ModComponents;

import java.util.List;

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

    public int getSize(ItemStack stack) {
        return stack.getOrDefault(ModComponents.SIZE.get(), 0);
    }

    public int getDeep(ItemStack stack) {
        return stack.getOrDefault(ModComponents.DEEP.get(), 0);
    }

    @Override
    public void appendHoverText(
            ItemStack stack,
            Item.TooltipContext context,
            List<Component> tooltip,
            TooltipFlag flag
    ) {
        int width = getSize(stack) * 2 + 1;
        int depth = getDeep(stack) + 1;

        tooltip.add(
                Component.translatable("item.more_tools.size", width, depth)
                        .withStyle(ChatFormatting.GOLD)
        );

        super.appendHoverText(stack, context, tooltip, flag);
    }
}
