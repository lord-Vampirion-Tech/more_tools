package net.zif_tech.more_tools.util;

import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;

public final class ModToolMaterials implements Tier {

  private final Tier baseTier;
  private final int durability;
  private final float miningSpeed;

  private ModToolMaterials(Tier baseTier, float durabilityMultiplier, float miningSpeedBonus) {
    this.baseTier = baseTier;
    this.durability = (int) (baseTier.getUses() * durabilityMultiplier);
    this.miningSpeed = baseTier.getSpeed() + miningSpeedBonus;
  }

  public static Tier CUSTOM(Tier baseTier, float durabilityMultiplier, float miningSpeedBonus) {
    return new ModToolMaterials(baseTier, durabilityMultiplier, miningSpeedBonus);
  }

  public static Tier CUSTOM(Tier baseTier, float durabilityMultiplier) {
    return CUSTOM(baseTier, durabilityMultiplier, 0);
  }

  @Override
  public int getUses() {
    return durability;
  }

  @Override
  public float getSpeed() {
    return miningSpeed;
  }

  @Override
  public float getAttackDamageBonus() {
    return baseTier.getAttackDamageBonus();
  }

  @Override
  public @NotNull TagKey<Block> getIncorrectBlocksForDrops() {
    return baseTier.getIncorrectBlocksForDrops();
  }

  @Override
  public int getEnchantmentValue() {
    return baseTier.getEnchantmentValue();
  }

  @Override
  public @NotNull Ingredient getRepairIngredient() {
    return baseTier.getRepairIngredient();
  }
}