package com.skritch.villagermarket;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.screen.ScreenHandler;

import java.util.ArrayList;
import java.util.List;

public class MarketScreenHandler extends ScreenHandler {
    private final List<String> lines;

    // Client constructor (reads from opening packet)
    public MarketScreenHandler(int syncId, PlayerInventory inv, PacketByteBuf buf) {
        super(VillagerMarketFabric.MARKET_SCREEN_HANDLER, syncId);
        int n = buf.readVarInt();
        List<String> tmp = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            tmp.add(buf.readString(32767));
        }
        this.lines = tmp;
    }

    // Server constructor
    public MarketScreenHandler(int syncId, PlayerInventory inv, List<String> lines) {
        super(VillagerMarketFabric.MARKET_SCREEN_HANDLER, syncId);
        this.lines = lines;
    }

    public List<String> getLines() {
        return lines;
    }

    @Override
    public boolean canUse(PlayerEntity player) {
        return true;
    }
}
