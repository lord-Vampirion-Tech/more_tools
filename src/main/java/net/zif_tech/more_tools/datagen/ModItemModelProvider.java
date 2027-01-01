package net.zif_tech.more_tools.datagen;

import com.google.gson.JsonObject;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.zif_tech.more_tools.MoreTools;
import org.jetbrains.annotations.NotNull;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public final class ModItemModelProvider implements DataProvider {
    private final FabricDataOutput output;

    public ModItemModelProvider(FabricDataOutput output) {
        this.output = output;
    }

    @Override
    public @NotNull CompletableFuture<?> run(CachedOutput cache) {
        Path outputFolder = output.getOutputFolder(PackOutput.Target.RESOURCE_PACK);
        List<CompletableFuture<?>> futures = new ArrayList<>();

        for (Item item : BuiltInRegistries.ITEM) {
            ResourceLocation id = BuiltInRegistries.ITEM.getKey(item);
            if (!MoreTools.MOD_ID.equals(id.getNamespace())) {
                continue;
            }

            String path = id.getPath();
            int separator = path.indexOf('_');
            if (separator <= 0) {
                continue;
            }

            String material = path.substring(0, separator);
            JsonObject model = new JsonObject();
            model.addProperty("parent", "minecraft:item/handheld");

            JsonObject textures = new JsonObject();
            textures.addProperty("layer0", MoreTools.MOD_ID + ":item/" + material + "/" + path);
            model.add("textures", textures);

            Path modelPath = outputFolder.resolve("assets")
                    .resolve(MoreTools.MOD_ID)
                    .resolve("models/item")
                    .resolve(path + ".json");
            futures.add(DataProvider.saveStable(cache, model, modelPath));
        }

        return CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new));
    }

    @Override
    public @NotNull String getName() {
        return "More Tools Item Models";
    }
}
