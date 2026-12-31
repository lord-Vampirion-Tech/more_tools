package net.zif_tech.more_tools.client;

import net.fabricmc.api.ClientModInitializer;

public final class MoreToolsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModAreaPreview.initialize();
    }
}
