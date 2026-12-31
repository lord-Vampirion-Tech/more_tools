package net.zif_tech.more_tools;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;
import net.zif_tech.more_tools.client.ModAreaPreview;
import net.zif_tech.more_tools.item.ModCreativeTabs;
import net.zif_tech.more_tools.item.ModItems;
import net.zif_tech.more_tools.datagen.ModDataGenerator;
import net.zif_tech.more_tools.item.custom.ModCustomItem;
import net.zif_tech.more_tools.util.ModComponents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(MoreTools.MOD_ID)
public final class MoreTools {
    public static final String MOD_ID = "more_tools";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public MoreTools(IEventBus modEventBus, ModContainer modContainer) {
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTabs.TABS.register(modEventBus);
        ModComponents.COMPONENTS.register(modEventBus);
        modEventBus.addListener(ModDataGenerator::gatherData);

        NeoForge.EVENT_BUS.addListener(ModCustomItem::onLeftClickBlock);
        NeoForge.EVENT_BUS.addListener(ModCustomItem::onPlayerLogout);
        NeoForge.EVENT_BUS.addListener(ModCustomItem::onBlockBreak);

        // В конструкторе MoreTools:
        if (FMLEnvironment.dist == Dist.CLIENT) {
            NeoForge.EVENT_BUS.addListener(ModAreaPreview::onRenderLevel);
        }

        LOGGER.info("More Tools is loading.");
    }
}
