package net.zif_tech.more_tools.item.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;

import java.util.List;

public interface ModAreaToolItem {
    int getSize(ItemStack stack);

    int getDeep(ItemStack stack);

    default boolean shouldBreakArea() {
        return false;
    }

    default boolean shouldUseArea() {
        return false;
    }

    default boolean canUseAreaOn(UseOnContext context) {
        return false;
    }

    default List<BlockPos> getAreaPositions(BlockPos origin, Direction face, ItemStack stack) {
        return ModAreaShape.get(origin, face, getSize(stack), getDeep(stack));
    }

    default void appendAreaTooltip(ItemStack stack, List<Component> tooltip) {
        int width = getSize(stack) * 2 + 1;
        int depth = getDeep(stack) + 1;
        tooltip.add(Component.translatable("item.more_tools.area", width, width, depth)
            .withStyle(ChatFormatting.GOLD));
    }
}
