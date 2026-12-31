package net.zif_tech.more_tools.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.zif_tech.more_tools.util.ModComponents;

import java.util.List;

public class ModShovelItem extends ShovelItem implements ModAreaToolItem {
  public ModShovelItem(Tier tier, float attackDamage, float attackSpeed, int size, int deep) {
    super(tier, attackDamage, attackSpeed, new Item.Properties()
      .component(ModComponents.SIZE.get(), size)
      .component(ModComponents.DEEP.get(), deep));
  }
  @Override public int getSize(ItemStack stack) { return stack.getOrDefault(ModComponents.SIZE.get(), 0); }
  @Override public int getDeep(ItemStack stack) { return stack.getOrDefault(ModComponents.DEEP.get(), 0); }

  @Override
  public void appendHoverText(ItemStack stack, Item.TooltipContext context,
                              List<Component> tooltip, TooltipFlag flag) {
    int width = getSize(stack) * 2 + 1;
    int depth = getDeep(stack) + 1;
    tooltip.add(Component.translatable("item.more_tools.size", width, depth)
      .withStyle(ChatFormatting.GOLD));
    super.appendHoverText(stack, context, tooltip, flag);
  }

  @Override
  public InteractionResult useOn(UseOnContext context) {
    ItemStack stack = context.getItemInHand();
    int size = Math.max(0, getSize(stack));
    BlockPos origin = context.getClickedPos();
    Direction face = context.getClickedFace();
    Direction left = getLeft(face);
    Direction up = face.getAxis() == Direction.Axis.Y ? Direction.NORTH : Direction.UP;
    BlockPos center = face.getAxis() != Direction.Axis.Y && size > 0 ? origin.above(size - 1) : origin;
    boolean used = false;
    for (int leftOffset = -size; leftOffset <= size; leftOffset++) {
      for (int upOffset = -size; upOffset <= size; upOffset++) {
        BlockPos target = center.relative(left, leftOffset).relative(up, upOffset);
        BlockHitResult hit = new BlockHitResult(Vec3.atCenterOf(target), face, target, false);
        InteractionResult result = super.useOn(new UseOnContext(context.getPlayer(), context.getHand(), hit));
        used |= result.consumesAction();
      }
    }
    return used ? InteractionResult.sidedSuccess(context.getLevel().isClientSide()) : InteractionResult.PASS;
  }

  private static Direction getLeft(Direction face) {
    return switch (face) {
      case NORTH, UP, DOWN -> Direction.WEST;
      case SOUTH -> Direction.EAST;
      case EAST -> Direction.NORTH;
      case WEST -> Direction.SOUTH;
    };
  }
}
