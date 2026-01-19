package com.skritch.villagermarket;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.screenhandler.v1.FabricScreenHandlerTypeBuilder;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;

/**
 * Villager Market (Fabric MVP)
 *
 * This is intentionally minimal: a block that opens a screen listing nearby
 * villager trades. No trading automation yet.
 */
public class VillagerMarketFabric implements ModInitializer {
    public static final String MODID = "villagermarket_fabric";

    public static final Identifier MARKET_BLOCK_ID = id("villager_market");
    public static final Identifier MARKET_SCREEN_ID = id("villager_market");

    public static final Block MARKET_BLOCK = new MarketBlock(AbstractBlock.Settings.create().strength(2.0f));
    public static final Item MARKET_BLOCK_ITEM = new BlockItem(MARKET_BLOCK, new Item.Settings());

    public static final ScreenHandlerType<MarketScreenHandler> MARKET_SCREEN_HANDLER =
            Registry.register(
                    Registries.SCREEN_HANDLER,
                    MARKET_SCREEN_ID,
                    FabricScreenHandlerTypeBuilder.create(MarketScreenHandler::new).build()
            );

    public static Identifier id(String path) {
        return Identifier.of(MODID, path);
    }

    @Override
    public void onInitialize() {
        Registry.register(Registries.BLOCK, MARKET_BLOCK_ID, MARKET_BLOCK);
        Registry.register(Registries.ITEM, MARKET_BLOCK_ID, MARKET_BLOCK_ITEM);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> entries.add(MARKET_BLOCK_ITEM));
    }
}
