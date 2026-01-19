package com.skritch.villagermarket;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;

import java.util.List;

public class MarketScreen extends HandledScreen<MarketScreenHandler> {
    private int scroll;

    public MarketScreen(MarketScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, inventory, title);
        this.backgroundWidth = 176;
        this.backgroundHeight = 166;
    }

    @Override
    protected void init() {
        super.init();
        this.scroll = 0;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        int delta = (int) Math.signum(-verticalAmount);
        int maxScroll = Math.max(0, handler.getLines().size() - visibleLines());
        scroll = clamp(scroll + delta, 0, maxScroll);
        return true;
    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        // Keep it minimal: dark panel
        int x = this.x;
        int y = this.y;
        context.fill(x, y, x + backgroundWidth, y + backgroundHeight, 0xAA000000);
        context.fill(x + 6, y + 18, x + backgroundWidth - 6, y + backgroundHeight - 6, 0x66000000);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);

        // Title
        context.drawText(this.textRenderer, this.title, this.x + 8, this.y + 6, 0xFFFFFF, false);

        // Lines
        List<String> lines = handler.getLines();
        int start = scroll;
        int end = Math.min(lines.size(), start + visibleLines());

        int lineY = this.y + 20;
        for (int i = start; i < end; i++) {
            context.drawText(this.textRenderer, lines.get(i), this.x + 8, lineY, 0xE0E0E0, false);
            lineY += 10;
        }

        // Simple footer hint
        context.drawText(this.textRenderer, Text.literal("Scroll to view more"), this.x + 8, this.y + backgroundHeight - 12, 0xAAAAAA, false);

        this.drawMouseoverTooltip(context, mouseX, mouseY);
    }

    @Override
    protected void drawForeground(DrawContext context, int mouseX, int mouseY) {
        // We draw everything in render() for simplicity.
    }

    private int visibleLines() {
        return 12;
    }

    private static int clamp(int v, int min, int max) {
        return Math.max(min, Math.min(max, v));
    }
}
