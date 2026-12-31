package net.zif_tech.more_tools.item.custom;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.zif_tech.more_tools.util.ModComponents;

public class ModBigOmniToolItem extends ModOmniToolItem implements ModAreaToolItem {
    public ModBigOmniToolItem(Tier tier, float attackDamage, float attackSpeed, int size, int deep) {
        super(tier, attackDamage, attackSpeed);
        // Area dimensions are stored as item components on the item definition.
        this.size = size;
        this.deep = deep;
    }

    private final int size;
    private final int deep;

    @Override public int getSize(ItemStack stack) { return stack.getOrDefault(ModComponents.SIZE.get(), size); }
    @Override public int getDeep(ItemStack stack) { return stack.getOrDefault(ModComponents.DEEP.get(), deep); }
    @Override public boolean shouldBreakArea() { return true; }
}
