package net.zif_tech.more_tools;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.common.NeoForge;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(MoreTools.MOD_ID)
public final class MoreTools {
    public static final String MOD_ID = "more_tools";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public MoreTools(IEventBus modEventBus, ModContainer modContainer) {
        LOGGER.info("More Tools is loading.");

        NeoForge.EVENT_BUS.register(this);
    }
}
