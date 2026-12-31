package net.zif_tech.more_tools.item;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public final class ModCreativeTabs {
    public static final CreativeModeTab MORE_TOOLS =
            Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
                    ResourceLocation.fromNamespaceAndPath("more_tools", "more_tools_group"),
                    FabricItemGroup.builder()
                    .title(Component.translatable("itemGroup.more_tools.more_tools_group"))
                    .icon(() -> new ItemStack(ModItems.DIAMOND_HAMMER))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.STONE_BIG_SHOVEL);
                        output.accept(ModItems.STONE_CLEAVER);
                        output.accept(ModItems.STONE_HAMMER);
                        output.accept(ModItems.STONE_BIG_HOE);
                        output.accept(ModItems.STONE_OMNI_TOOL);
                        output.accept(ModItems.STONE_BROADSWORD);
                        output.accept(ModItems.STONE_DAGGER);
                        output.accept(ModItems.IRON_BIG_SHOVEL);
                        output.accept(ModItems.IRON_CLEAVER);
                        output.accept(ModItems.IRON_HAMMER);
                        output.accept(ModItems.IRON_BIG_HOE);
                        output.accept(ModItems.IRON_BIG_SHOVEL_LVL_2);
                        output.accept(ModItems.IRON_CLEAVER_LVL_2);
                        output.accept(ModItems.IRON_HAMMER_LVL_2);
                        output.accept(ModItems.IRON_BIG_HOE_LVL_2);
                        output.accept(ModItems.IRON_BIG_OMNI_TOOL);
                        output.accept(ModItems.IRON_OMNI_TOOL);
                        output.accept(ModItems.IRON_BROADSWORD);
                        output.accept(ModItems.IRON_DAGGER);
                        output.accept(ModItems.GOLDEN_BIG_SHOVEL);
                        output.accept(ModItems.GOLDEN_CLEAVER);
                        output.accept(ModItems.GOLDEN_HAMMER);
                        output.accept(ModItems.GOLDEN_BIG_HOE);
                        output.accept(ModItems.GOLDEN_BIG_SHOVEL_LVL_2);
                        output.accept(ModItems.GOLDEN_CLEAVER_LVL_2);
                        output.accept(ModItems.GOLDEN_HAMMER_LVL_2);
                        output.accept(ModItems.GOLDEN_BIG_HOE_LVL_2);
                        output.accept(ModItems.GOLDEN_BIG_OMNI_TOOL);
                        output.accept(ModItems.GOLDEN_OMNI_TOOL);
                        output.accept(ModItems.GOLDEN_BROADSWORD);
                        output.accept(ModItems.GOLDEN_DAGGER);
                        output.accept(ModItems.DIAMOND_BIG_SHOVEL);
                        output.accept(ModItems.DIAMOND_CLEAVER);
                        output.accept(ModItems.DIAMOND_HAMMER);
                        output.accept(ModItems.DIAMOND_BIG_HOE);
                        output.accept(ModItems.DIAMOND_BIG_SHOVEL_LVL_2);
                        output.accept(ModItems.DIAMOND_CLEAVER_LVL_2);
                        output.accept(ModItems.DIAMOND_HAMMER_LVL_2);
                        output.accept(ModItems.DIAMOND_BIG_HOE_LVL_2);
                        output.accept(ModItems.DIAMOND_BIG_SHOVEL_LVL_3);
                        output.accept(ModItems.DIAMOND_CLEAVER_LVL_3);
                        output.accept(ModItems.DIAMOND_HAMMER_LVL_3);
                        output.accept(ModItems.DIAMOND_BIG_HOE_LVL_3);
                        output.accept(ModItems.DIAMOND_BIG_OMNI_TOOL);
                        output.accept(ModItems.DIAMOND_OMNI_TOOL);
                        output.accept(ModItems.DIAMOND_BROADSWORD);
                        output.accept(ModItems.DIAMOND_DAGGER);
                        output.accept(ModItems.NETHERITE_BIG_SHOVEL);
                        output.accept(ModItems.NETHERITE_CLEAVER);
                        output.accept(ModItems.NETHERITE_HAMMER);
                        output.accept(ModItems.NETHERITE_BIG_HOE);
                        output.accept(ModItems.NETHERITE_BIG_SHOVEL_LVL_2);
                        output.accept(ModItems.NETHERITE_CLEAVER_LVL_2);
                        output.accept(ModItems.NETHERITE_HAMMER_LVL_2);
                        output.accept(ModItems.NETHERITE_BIG_HOE_LVL_2);
                        output.accept(ModItems.NETHERITE_BIG_SHOVEL_LVL_3);
                        output.accept(ModItems.NETHERITE_CLEAVER_LVL_3);
                        output.accept(ModItems.NETHERITE_HAMMER_LVL_3);
                        output.accept(ModItems.NETHERITE_BIG_HOE_LVL_3);
                        output.accept(ModItems.NETHERITE_BIG_OMNI_TOOL);
                        output.accept(ModItems.NETHERITE_OMNI_TOOL);
                        output.accept(ModItems.NETHERITE_BROADSWORD);
                        output.accept(ModItems.NETHERITE_DAGGER);
                    })
                    .build());

    private ModCreativeTabs() {
    }
}
