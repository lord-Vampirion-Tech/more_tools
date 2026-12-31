package net.zif_tech.more_tools.datagen;

import net.neoforged.neoforge.data.event.GatherDataEvent;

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
    }

    private ModDataGenerator() {
    }
}
