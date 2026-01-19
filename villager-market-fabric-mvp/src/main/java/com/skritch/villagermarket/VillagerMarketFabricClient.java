package com.skritch.villagermarket;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screen.ingame.HandledScreens;

public class VillagerMarketFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HandledScreens.register(VillagerMarketFabric.MARKET_SCREEN_HANDLER, MarketScreen::new);
    }
}
