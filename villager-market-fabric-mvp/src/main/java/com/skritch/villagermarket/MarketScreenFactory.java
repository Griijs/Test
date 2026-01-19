package com.skritch.villagermarket;

import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.text.Text;

import org.jetbrains.annotations.Nullable;

import java.util.List;

public class MarketScreenFactory implements ExtendedScreenHandlerFactory {
    private final List<String> lines;

    public MarketScreenFactory(List<String> lines) {
        this.lines = lines;
    }

    @Override
    public Text getDisplayName() {
        return Text.translatable("block.villagermarket_fabric.villager_market");
    }

    @Override
    public void writeScreenOpeningData(PlayerEntity player, PacketByteBuf buf) {
        buf.writeVarInt(lines.size());
        for (String s : lines) {
            buf.writeString(s, 32767);
        }
    }

    @Override
    public ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
        return new MarketScreenHandler(syncId, playerInventory, lines);
    }

    @Override
    public @Nullable Object getScreenOpeningData(PlayerEntity player) {
        return null;
    }
}
