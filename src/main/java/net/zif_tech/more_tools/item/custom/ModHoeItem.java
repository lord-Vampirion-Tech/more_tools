package net.zif_tech.more_tools.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.zif_tech.more_tools.util.ModComponents;

import java.util.List;

public class ModHoeItem extends HoeItem implements ModAreaToolItem {
    public ModHoeItem(Tier tier, float attackDamage, float attackSpeed, int size, int deep) {
        super(tier, new Item.Properties()
            .component(ModComponents.SIZE.get(), size)
            .component(ModComponents.DEEP.get(), deep)
            .attributes(DiggerItem.createAttributes(tier, attackDamage, attackSpeed)));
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
    public List<BlockPos> getAreaPositions(BlockPos origin, Direction face, ItemStack stack) {
        return ModAreaShape.getHoe(origin, face, getSize(stack), getDeep(stack));
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context,
                                List<Component> tooltip, TooltipFlag flag) {
        appendAreaTooltip(stack, tooltip);
        super.appendHoverText(stack, context, tooltip, flag);
    }

    @Override
    public boolean canUseAreaOn(UseOnContext context) {
        BlockState state = context.getLevel().getBlockState(context.getClickedPos());
        if (state.getBlock() instanceof CropBlock crop) {
            return crop.isMaxAge(state);
        }
        var tillable = TILLABLES.get(state.getBlock());
        return tillable != null && tillable.getFirst().test(context);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        BlockState clickedState = context.getLevel().getBlockState(context.getClickedPos());

        // Clicking a crop selects harvest mode for the whole area.
        // Do not fall through to HoeItem tilling when the clicked crop is immature.
        if (clickedState.getBlock() instanceof CropBlock) {
            return harvestCrops(context);
        }

        return ModCustomItem.useArea(context, areaContext -> super.useOn(areaContext));
    }

    private InteractionResult harvestCrops(UseOnContext context) {
        Level level = context.getLevel();
        Player player = context.getPlayer();
        ItemStack tool = context.getItemInHand();
        if (player == null) {
            return InteractionResult.PASS;
        }

        boolean harvested = false;
        for (BlockPos pos : getAreaPositions(
            context.getClickedPos(), context.getClickedFace(), tool
        )) {
            BlockState state = level.getBlockState(pos);
            if (!(state.getBlock() instanceof CropBlock crop) || !crop.isMaxAge(state)) {
                continue;
            }

            harvested = true;
            if (level.isClientSide) {
                continue;
            }

            // Drop the mature crop's normal loot, then reset that same crop to age zero.
            Block.dropResources(state, level, pos, null, player, tool);
            BlockState replanted = crop.getStateForAge(0);
            level.setBlock(pos, replanted, Block.UPDATE_ALL);
            level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(player, replanted));
            level.playSound(null, pos, SoundEvents.CROP_BREAK, SoundSource.BLOCKS, 1.0F, 1.0F);
        }

        // Consume the interaction even if the clicked crop is not mature:
        // crop clicks must never trigger area tilling.
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
