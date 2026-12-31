package net.zif_tech.more_tools.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.zif_tech.more_tools.MoreTools;
import net.zif_tech.more_tools.item.ModItems;
import net.zif_tech.more_tools.util.ModTags;

import java.util.concurrent.CompletableFuture;

public final class ModItemTagProvider extends ItemTagsProvider {

    public ModItemTagProvider(PackOutput output,
                              CompletableFuture<HolderLookup.Provider> lookupProvider,
                              CompletableFuture<TagLookup<Block>> blockTags,
                              ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, MoreTools.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ModTags.Items.BIG_SHOVELS)
                .add(ModItems.STONE_BIG_SHOVEL.get())
                .add(ModItems.IRON_BIG_SHOVEL.get(), ModItems.IRON_BIG_SHOVEL_LVL_2.get())
                .add(ModItems.GOLDEN_BIG_SHOVEL.get())
                .add(ModItems.DIAMOND_BIG_SHOVEL.get(), ModItems.DIAMOND_BIG_SHOVEL_LVL_2.get(),
                        ModItems.DIAMOND_BIG_SHOVEL_LVL_3.get())
                .add(ModItems.NETHERITE_BIG_SHOVEL.get(), ModItems.NETHERITE_BIG_SHOVEL_LVL_2.get(),
                        ModItems.NETHERITE_BIG_SHOVEL_LVL_3.get());

        tag(ModTags.Items.BIG_AXES)
                .add(ModItems.STONE_CLEAVER.get())
                .add(ModItems.IRON_CLEAVER.get(), ModItems.IRON_CLEAVER_LVL_2.get())
                .add(ModItems.GOLDEN_CLEAVER.get(), ModItems.GOLDEN_CLEAVER_LVL_2.get())
                .add(ModItems.DIAMOND_CLEAVER.get(), ModItems.DIAMOND_CLEAVER_LVL_2.get(),
                        ModItems.DIAMOND_CLEAVER_LVL_3.get())
                .add(ModItems.NETHERITE_CLEAVER.get(), ModItems.NETHERITE_CLEAVER_LVL_2.get(),
                        ModItems.NETHERITE_CLEAVER_LVL_3.get());

        tag(ModTags.Items.BIG_PICKAXES)
                .add(ModItems.STONE_HAMMER.get())
                .add(ModItems.IRON_HAMMER.get(), ModItems.IRON_HAMMER_LVL_2.get())
                .add(ModItems.GOLDEN_HAMMER.get(), ModItems.GOLDEN_HAMMER_LVL_2.get())
                .add(ModItems.DIAMOND_HAMMER.get(), ModItems.DIAMOND_HAMMER_LVL_2.get(),
                        ModItems.DIAMOND_HAMMER_LVL_3.get())
                .add(ModItems.NETHERITE_HAMMER.get(), ModItems.NETHERITE_HAMMER_LVL_2.get(),
                        ModItems.NETHERITE_HAMMER_LVL_3.get());

        tag(ModTags.Items.BIG_HOES)
                .add(ModItems.STONE_BIG_HOE.get())
                .add(ModItems.IRON_BIG_HOE.get(), ModItems.IRON_BIG_HOE_LVL_2.get())
                .add(ModItems.GOLDEN_BIG_HOE.get(), ModItems.GOLDEN_BIG_HOE_LVL_2.get())
                .add(ModItems.DIAMOND_BIG_HOE.get(), ModItems.DIAMOND_BIG_HOE_LVL_2.get(),
                        ModItems.DIAMOND_BIG_HOE_LVL_3.get())
                .add(ModItems.NETHERITE_BIG_HOE.get(), ModItems.NETHERITE_BIG_HOE_LVL_2.get(),
                        ModItems.NETHERITE_BIG_HOE_LVL_3.get());

        tag(ModTags.Items.BIG_SWORDS)
                .add(ModItems.STONE_BROADSWORD.get())
                .add(ModItems.IRON_BROADSWORD.get())
                .add(ModItems.GOLDEN_BROADSWORD.get())
                .add(ModItems.DIAMOND_BROADSWORD.get())
                .add(ModItems.NETHERITE_BROADSWORD.get());

        tag(ModTags.Items.SMALL_SWORDS)
                .add(ModItems.STONE_DAGGER.get())
                .add(ModItems.IRON_DAGGER.get())
                .add(ModItems.GOLDEN_DAGGER.get())
                .add(ModItems.DIAMOND_DAGGER.get())
                .add(ModItems.NETHERITE_DAGGER.get());

        tag(ModTags.Items.OMNI_TOOLS)
                .add(ModItems.STONE_OMNI_TOOL.get())
                .add(ModItems.IRON_OMNI_TOOL.get(), ModItems.IRON_BIG_OMNI_TOOL.get())
                .add(ModItems.GOLDEN_OMNI_TOOL.get(), ModItems.GOLDEN_BIG_OMNI_TOOL.get())
                .add(ModItems.DIAMOND_OMNI_TOOL.get(), ModItems.DIAMOND_BIG_OMNI_TOOL.get())
                .add(ModItems.NETHERITE_OMNI_TOOL.get(), ModItems.NETHERITE_BIG_OMNI_TOOL.get());

        tag(ModTags.Items.BIG_TOOLS)
                .addTag(ModTags.Items.BIG_SHOVELS)
                .addTag(ModTags.Items.BIG_AXES)
                .addTag(ModTags.Items.BIG_PICKAXES)
                .addTag(ModTags.Items.BIG_HOES)
                .addTag(ModTags.Items.BIG_SWORDS);

        tag(ItemTags.MINING_ENCHANTABLE)
                .addTag(ModTags.Items.OMNI_TOOLS)
                .addTag(ModTags.Items.BIG_TOOLS);

        tag(ItemTags.SHARP_WEAPON_ENCHANTABLE)
                .addTag(ModTags.Items.OMNI_TOOLS);

        tag(ItemTags.DURABILITY_ENCHANTABLE)
                .addTag(ModTags.Items.OMNI_TOOLS)
                .addTag(ModTags.Items.BIG_TOOLS);
    }
}
