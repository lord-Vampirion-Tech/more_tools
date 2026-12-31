package net.zif_tech.more_tools;

import net.fabricmc.api.ModInitializer;
import net.zif_tech.more_tools.item.ModCreativeTabs;
import net.zif_tech.more_tools.item.ModItems;
import net.zif_tech.more_tools.item.custom.ModCustomItem;
import net.zif_tech.more_tools.util.ModComponents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MoreTools implements ModInitializer {
    public static final String MOD_ID = "more_tools";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        // Register data components before constructing items that use them.
        ModComponents.initialize();

        // Loading these classes performs their static registry registrations.
        java.util.Objects.requireNonNull(ModItems.STONE_BIG_SHOVEL);
        java.util.Objects.requireNonNull(ModCreativeTabs.MORE_TOOLS);

        ModCustomItem.initialize();

        LOGGER.info("More Tools is loading.");
    }
}
