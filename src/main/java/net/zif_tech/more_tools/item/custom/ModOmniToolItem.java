package net.zif_tech.more_tools.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.tags.BlockTags;

public class ModOmniToolItem extends DiggerItem {
    private final Tier tier;

    public ModOmniToolItem(Tier tier, float attackDamage, float attackSpeed) {
        super(tier, BlockTags.MINEABLE_WITH_PICKAXE,
            new Item.Properties().attributes(DiggerItem.createAttributes(tier, attackDamage, attackSpeed)));
        this.tier = tier;
    }

    @Override
    public boolean isCorrectToolForDrops(ItemStack stack, BlockState state) {
        return true;
    }

    @Override
    public float getDestroySpeed(ItemStack stack, BlockState state) {
        return tier.getSpeed();
    }
}
