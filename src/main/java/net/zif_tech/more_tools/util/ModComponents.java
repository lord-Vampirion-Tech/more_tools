package net.zif_tech.more_tools.util;

import com.mojang.serialization.Codec;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.ResourceLocation;
import net.zif_tech.more_tools.MoreTools;

public final class ModComponents {
    public static final DataComponentType<Integer> SIZE = Registry.register(
            Registries.DATA_COMPONENT_TYPE,
            ResourceLocation.fromNamespaceAndPath(MoreTools.MOD_ID, "size"),
            DataComponentType.<Integer>builder()
                    .persistent(Codec.INT)
                    .networkSynchronized(ByteBufCodecs.VAR_INT)
                    .build()
    );

    public static final DataComponentType<Integer> DEEP = Registry.register(
            Registries.DATA_COMPONENT_TYPE,
            ResourceLocation.fromNamespaceAndPath(MoreTools.MOD_ID, "deep"),
            DataComponentType.<Integer>builder()
                    .persistent(Codec.INT)
                    .networkSynchronized(ByteBufCodecs.VAR_INT)
                    .build()
    );

    private ModComponents() {
    }

    public static void initialize() {
        MoreTools.LOGGER.info("Registering {} item components", MoreTools.MOD_ID);
    }
}
