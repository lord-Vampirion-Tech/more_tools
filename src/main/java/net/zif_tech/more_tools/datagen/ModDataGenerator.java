package net.zif_tech.more_tools.datagen;

import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.concurrent.CompletableFuture;

public final class ModDataGenerator {
    public static void gatherData(GatherDataEvent event) {
        var generator = event.getGenerator();
        var output = generator.getPackOutput();
        var existingFileHelper = event.getExistingFileHelper();

        generator.addProvider(event.includeClient(),
                new ModItemModelProvider(output, existingFileHelper));
        generator.addProvider(event.includeClient(),
                new ModLanguageProvider(output, "en_us", ModLanguageProvider.EN_US));
        generator.addProvider(event.includeClient(),
                new ModLanguageProvider(output, "ru_ru", ModLanguageProvider.RU_RU));

        generator.addProvider(event.includeServer(),
                new ModItemTagProvider(output, event.getLookupProvider(),
                        CompletableFuture.completedFuture(null), existingFileHelper));
        generator.addProvider(event.includeServer(),
                new ModRecipeProvider(output, event.getLookupProvider()));
    }

    private ModDataGenerator() {
    }
}
