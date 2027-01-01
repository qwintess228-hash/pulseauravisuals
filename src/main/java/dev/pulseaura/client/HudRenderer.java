package dev.pulseaura.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.Text;

public final class HudRenderer {
    private static final int CHERRY = 0xFFE63963;
    private static final int PANEL = 0xD91B1B22;
    private static final int WHITE = 0xFFF3F1F4;

    private HudRenderer() {}

    public static void render(DrawContext context, MinecraftClient client, boolean labelsOpen) {
        int x = 8;
        int y = 8;
        if (enabled("Watermark")) {
            int fps = client.getCurrentFps();
            int ping = ping(client);
            String title = "PulseAura  |  " + fps + " FPS  |  " + ping + " ms";
            context.fill(x - 4, y - 3, x + client.textRenderer.getWidth(title) + 5, y + 13, PANEL);
            drawPulse(context, x, y + 4);
            context.drawTextWithShadow(client.textRenderer, Text.literal(title), x + 14, y, WHITE);
        }

        if (enabled("Armor HUD") && client.player != null) {
            String armor = "Armor  " + client.player.getArmor();
            context.fill(x - 4, y + 20, x + client.textRenderer.getWidth(armor) + 5, y + 36, PANEL);
            context.drawTextWithShadow(client.textRenderer, Text.literal(armor), x, y + 23, WHITE);
        }

        if (enabled("Cooldowns")) {
            String cooldown = "Cooldowns  " + (client.player == null ? "—" :
                    (client.player.getAttackCooldownProgress(0.0f) >= 0.99f ? "Ready" : "Charging"));
            context.drawTextWithShadow(client.textRenderer, Text.literal(cooldown), x, y + 42, WHITE);
        }

        if (enabled("Potions") && client.player != null) {
            int count = client.player.getStatusEffects().size();
            context.drawTextWithShadow(client.textRenderer, Text.literal("Effects  " + count), x, y + 54, WHITE);
        }

        if (enabled("Hit Counter")) {
            context.drawTextWithShadow(client.textRenderer, Text.literal("Hits  0"), x, y + 66, WHITE);
        }

        if (enabled("Target HUD") && client.targetedEntity != null) {
            String target = client.targetedEntity.getName().getString();
            context.fill(x - 4, y + 80, x + client.textRenderer.getWidth(target) + 12, y + 97, PANEL);
            context.drawTextWithShadow(client.textRenderer, Text.literal(target), x, y + 83, CHERRY);
        }

        if (enabled("Low HP") && client.player != null && client.player.getHealth() <= 8.0f) {
            int alpha = client.player.getHealth() <= 4.0f ? 0x75 : 0x35;
            int tint = (alpha << 24) | 0x00E63963;
            int w = client.getWindow().getScaledWidth();
            int h = client.getWindow().getScaledHeight();
            context.fill(0, 0, w, 7, tint);
            context.fill(0, h - 7, w, h, tint);
            context.fill(0, 0, 7, h, tint);
            context.fill(w - 7, 0, w, h, tint);
        }

        if (labelsOpen) {
            int ly = client.getWindow().getScaledHeight() / 2 + 12;
            context.fill(8, ly - 4, 150, ly + 16, PANEL);
            context.drawTextWithShadow(client.textRenderer, Text.literal("PulseAura labels"), 14, ly, CHERRY);
            context.drawTextWithShadow(client.textRenderer, Text.literal("Right Alt: hide"), 14, ly + 9, WHITE);
        }
    }

    private static boolean enabled(String name) {
        Feature feature = FeatureRegistry.find(name);
        return feature != null && feature.enabled();
    }

    private static int ping(MinecraftClient client) {
        if (client.getNetworkHandler() == null || client.player == null) return 0;
        PlayerListEntry entry = client.getNetworkHandler().getPlayerListEntry(client.player.getUuid());
        return entry == null ? 0 : entry.getLatency();
    }

    private static void drawPulse(DrawContext context, int x, int y) {
        context.fill(x, y + 1, x + 2, y + 4, CHERRY);
        context.fill(x + 2, y - 1, x + 4, y + 6, CHERRY);
        context.fill(x + 4, y - 4, x + 6, y + 9, CHERRY);
        context.fill(x + 6, y + 1, x + 8, y + 4, CHERRY);
        context.fill(x + 8, y - 2, x + 10, y + 7, CHERRY);
        context.fill(x + 10, y + 1, x + 12, y + 4, CHERRY);
    }
}
