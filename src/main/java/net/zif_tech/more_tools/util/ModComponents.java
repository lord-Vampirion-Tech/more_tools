package net.zif_tech.more_tools.util;

import com.mojang.serialization.Codec;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.zif_tech.more_tools.MoreTools;
import org.intellij.lang.annotations.Identifier;

import java.awt.*;
import java.util.function.Supplier;

public class ModComponents {
  public static final DeferredRegister.DataComponents COMPONENTS =
    DeferredRegister.createDataComponents(
      Registries.DATA_COMPONENT_TYPE,
      MoreTools.MOD_ID
    );

  public static final Supplier<DataComponentType<Integer>> SIZE =
    COMPONENTS.registerComponentType("size", builder -> builder
      .persistent(Codec.INT)
      .networkSynchronized(ByteBufCodecs.VAR_INT)
    );

  public static final Supplier<DataComponentType<Integer>> DEEP =
    COMPONENTS.registerComponentType("deep", builder -> builder
      .persistent(Codec.INT)
      .networkSynchronized(ByteBufCodecs.VAR_INT)
    );
}
