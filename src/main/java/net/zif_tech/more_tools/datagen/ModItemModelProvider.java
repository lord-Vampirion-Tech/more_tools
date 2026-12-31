package net.zif_tech.more_tools.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.zif_tech.more_tools.MoreTools;
import net.zif_tech.more_tools.item.ModItems;

public final class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, MoreTools.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        ModItems.ITEMS.getEntries().forEach(item -> {
            String path = item.getId().getPath();
            String material = path.substring(0, path.indexOf('_'));
            withExistingParent(path, mcLoc("item/handheld"))
                    .texture("layer0", ResourceLocation.fromNamespaceAndPath(
                            MoreTools.MOD_ID, "item/" + material + "/" + path));
        });
    }
}
