package net.zif_tech.more_tools.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.zif_tech.more_tools.item.ModItems;
import net.zif_tech.more_tools.util.ModComponents;

import java.util.Objects;

public final class ModDataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator) {
        ModComponents.initialize();
        Objects.requireNonNull(ModItems.STONE_BIG_SHOVEL);

        FabricDataGenerator.Pack pack = generator.createPack();
        pack.addProvider(ModItemModelProvider::new);
        pack.addProvider(output -> new ModLanguageProvider(output, "en_us", generator.getRegistries()));
        pack.addProvider(output -> new ModLanguageProvider(output, "ru_ru", generator.getRegistries()));
        pack.addProvider(ModItemTagProvider::new);
        pack.addProvider(ModRecipeProvider::new);
    }
}
