package net.zif_tech.more_tools.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.zif_tech.more_tools.MoreTools;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MoreTools.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MORE_TOOLS =
            TABS.register("more_tools_group", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.more_tools.more_tools_group"))
                    .icon(() -> new ItemStack(ModItems.DIAMOND_HAMMER.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.STONE_BIG_SHOVEL.get());
                        output.accept(ModItems.STONE_CLEAVER.get());
                        output.accept(ModItems.STONE_HAMMER.get());
                        output.accept(ModItems.STONE_BIG_HOE.get());
                        output.accept(ModItems.STONE_OMNI_TOOL.get());
                        output.accept(ModItems.STONE_BROADSWORD.get());
                        output.accept(ModItems.STONE_DAGGER.get());
                        output.accept(ModItems.IRON_BIG_SHOVEL.get());
                        output.accept(ModItems.IRON_CLEAVER.get());
                        output.accept(ModItems.IRON_HAMMER.get());
                        output.accept(ModItems.IRON_BIG_HOE.get());
                        output.accept(ModItems.IRON_BIG_SHOVEL_LVL_2.get());
                        output.accept(ModItems.IRON_CLEAVER_LVL_2.get());
                        output.accept(ModItems.IRON_HAMMER_LVL_2.get());
                        output.accept(ModItems.IRON_BIG_HOE_LVL_2.get());
                        output.accept(ModItems.IRON_BIG_OMNI_TOOL.get());
                        output.accept(ModItems.IRON_OMNI_TOOL.get());
                        output.accept(ModItems.IRON_BROADSWORD.get());
                        output.accept(ModItems.IRON_DAGGER.get());
                        output.accept(ModItems.GOLDEN_BIG_SHOVEL.get());
                        output.accept(ModItems.GOLDEN_CLEAVER.get());
                        output.accept(ModItems.GOLDEN_HAMMER.get());
                        output.accept(ModItems.GOLDEN_BIG_HOE.get());
                        output.accept(ModItems.GOLDEN_BIG_SHOVEL_LVL_2.get());
                        output.accept(ModItems.GOLDEN_CLEAVER_LVL_2.get());
                        output.accept(ModItems.GOLDEN_HAMMER_LVL_2.get());
                        output.accept(ModItems.GOLDEN_BIG_HOE_LVL_2.get());
                        output.accept(ModItems.GOLDEN_BIG_OMNI_TOOL.get());
                        output.accept(ModItems.GOLDEN_OMNI_TOOL.get());
                        output.accept(ModItems.GOLDEN_BROADSWORD.get());
                        output.accept(ModItems.GOLDEN_DAGGER.get());
                        output.accept(ModItems.DIAMOND_BIG_SHOVEL.get());
                        output.accept(ModItems.DIAMOND_CLEAVER.get());
                        output.accept(ModItems.DIAMOND_HAMMER.get());
                        output.accept(ModItems.DIAMOND_BIG_HOE.get());
                        output.accept(ModItems.DIAMOND_BIG_SHOVEL_LVL_2.get());
                        output.accept(ModItems.DIAMOND_CLEAVER_LVL_2.get());
                        output.accept(ModItems.DIAMOND_HAMMER_LVL_2.get());
                        output.accept(ModItems.DIAMOND_BIG_HOE_LVL_2.get());
                        output.accept(ModItems.DIAMOND_BIG_SHOVEL_LVL_3.get());
                        output.accept(ModItems.DIAMOND_CLEAVER_LVL_3.get());
                        output.accept(ModItems.DIAMOND_HAMMER_LVL_3.get());
                        output.accept(ModItems.DIAMOND_BIG_HOE_LVL_3.get());
                        output.accept(ModItems.DIAMOND_BIG_OMNI_TOOL.get());
                        output.accept(ModItems.DIAMOND_OMNI_TOOL.get());
                        output.accept(ModItems.DIAMOND_BROADSWORD.get());
                        output.accept(ModItems.DIAMOND_DAGGER.get());
                        output.accept(ModItems.NETHERITE_BIG_SHOVEL.get());
                        output.accept(ModItems.NETHERITE_CLEAVER.get());
                        output.accept(ModItems.NETHERITE_HAMMER.get());
                        output.accept(ModItems.NETHERITE_BIG_HOE.get());
                        output.accept(ModItems.NETHERITE_BIG_SHOVEL_LVL_2.get());
                        output.accept(ModItems.NETHERITE_CLEAVER_LVL_2.get());
                        output.accept(ModItems.NETHERITE_HAMMER_LVL_2.get());
                        output.accept(ModItems.NETHERITE_BIG_HOE_LVL_2.get());
                        output.accept(ModItems.NETHERITE_BIG_SHOVEL_LVL_3.get());
                        output.accept(ModItems.NETHERITE_CLEAVER_LVL_3.get());
                        output.accept(ModItems.NETHERITE_HAMMER_LVL_3.get());
                        output.accept(ModItems.NETHERITE_BIG_HOE_LVL_3.get());
                        output.accept(ModItems.NETHERITE_BIG_OMNI_TOOL.get());
                        output.accept(ModItems.NETHERITE_OMNI_TOOL.get());
                        output.accept(ModItems.NETHERITE_BROADSWORD.get());
                        output.accept(ModItems.NETHERITE_DAGGER.get());
                    })
                    .build());

    private ModCreativeTabs() {
    }
}
