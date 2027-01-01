package dev.pulseaura.client;
import net.minecraft.client.gui.Click;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.List;

public final class ClickGuiScreen extends Screen {
    private static final int CHERRY = 0xFFE63963;
    private static final int BACKGROUND = 0xF0121218;
    private static final int CARD = 0xFF1D1D25;
    private static final int MUTED = 0xFF96939D;
    private static final String[] TABS = {"Visuals", "HUD", "Utilities"};
    private int tab;
    private int panelX;
    private int panelY;
    private int panelW;
    private int panelH;

    public ClickGuiScreen() {
        super(Text.literal("PulseAura"));
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, width, height, 0x9907070A);
        panelW = Math.min(430, width - 24);
        panelH = Math.min(310, height - 24);
        panelX = (width - panelW) / 2;
        panelY = (height - panelH) / 2;

        context.fill(panelX, panelY, panelX + panelW, panelY + panelH, BACKGROUND);
        context.fill(panelX, panelY, panelX + panelW, panelY + 1, CHERRY);
        context.fill(panelX, panelY + 1, panelX + 1, panelY + panelH, CHERRY);
        context.fill(panelX + panelW - 1, panelY + 1, panelX + panelW, panelY + panelH, 0xFF292832);
        context.fill(panelX + 1, panelY + panelH - 1, panelX + panelW - 1, panelY + panelH, 0xFF292832);

        drawLogo(context, panelX + 16, panelY + 16);
        context.drawTextWithShadow(textRenderer, Text.literal("PulseAura"), panelX + 45, panelY + 13, 0xFFF5F2F4);
        context.drawTextWithShadow(textRenderer, Text.literal("CLIENT  /  1.21.11"), panelX + 45, panelY + 25, MUTED);

        int tabX = panelX + 16;
        int tabY = panelY + 48;
        for (int i = 0; i < TABS.length; i++) {
            int bx = tabX + i * 112;
            int color = i == tab ? 0xFF30202A : CARD;
            context.fill(bx, tabY, bx + 104, tabY + 22, color);
            if (i == tab) context.fill(bx, tabY + 20, bx + 104, tabY + 22, CHERRY);
            context.drawTextWithShadow(textRenderer, Text.literal(TABS[i]), bx + 10, tabY + 7,
                    i == tab ? 0xFFFFE7ED : MUTED);
        }

        List<Feature> features = FeatureRegistry.in(TABS[tab]);
        int startY = tabY + 34;
        int rowH = 25;
        int visible = Math.max(0, (panelY + panelH - startY - 12) / rowH);
        for (int i = 0; i < Math.min(features.size(), visible); i++) {
            Feature feature = features.get(i);
            int ry = startY + i * rowH;
            context.fill(panelX + 16, ry, panelX + panelW - 16, ry + 21, CARD);
        context.drawTextWithShadow(textRenderer, Text.literal(feature.name), panelX + 25, ry + 7,
            feature.enabled() ? 0xFFF6EAF0 : 0xFFB6B2BB);

            String right = feature.enabled() ? feature.modeName() : "OFF";
            int rightWidth = textRenderer.getWidth(right);
            int tx = panelX + panelW - 26 - rightWidth;
            context.drawTextWithShadow(textRenderer, Text.literal(right), tx, ry + 7,
                    feature.enabled() ? CHERRY : MUTED);
            if (feature.enabled()) {
                context.fill(panelX + panelW - 22, ry + 7, panelX + panelW - 19, ry + 15, CHERRY);
            }
        }

        context.drawTextWithShadow(textRenderer, Text.literal("LMB toggle  •  RMB mode  •  ESC close"),
                panelX + 16, panelY + panelH - 12, MUTED);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        double mouseX = click.x();
        double mouseY = click.y();
        int button = click.button();

        int tabY = panelY + 48;
        if (mouseY >= tabY && mouseY < tabY + 22) {
            int index = (int) ((mouseX - (panelX + 16)) / 112);
            if (index >= 0 && index < TABS.length && mouseX < panelX + 16 + TABS.length * 112) {
                tab = index;
                return true;
            }
        }

        int startY = tabY + 34;
        int row = (int) ((mouseY - startY) / 25);
        List<Feature> features = FeatureRegistry.in(TABS[tab]);
        if (mouseX >= panelX + 16 && mouseX <= panelX + panelW - 16
                && row >= 0 && row < features.size()
                && mouseY >= startY && mouseY < startY + features.size() * 25) {
            Feature feature = features.get(row);
            if (button == 0) feature.toggle();
            else if (button == 1) feature.nextMode();
            else return super.mouseClicked(click, doubled);
            return true;
        }
           return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        int keyCode = input.key();
        if (keyCode == org.lwjgl.glfw.GLFW.GLFW_KEY_ESCAPE) {
            this.close();
            return true;
        }
        return super.keyPressed(input);
    }


    private static void drawLogo(DrawContext context, int x, int y) {
        context.fill(x, y + 7, x + 3, y + 11, CHERRY);
        context.fill(x + 3, y + 4, x + 6, y + 14, CHERRY);
        context.fill(x + 6, y, x + 9, y + 18, CHERRY);
        context.fill(x + 9, y + 5, x + 12, y + 13, CHERRY);
        context.fill(x + 12, y + 7, x + 15, y + 11, CHERRY);
        context.fill(x + 15, y + 4, x + 18, y + 14, CHERRY);
        context.fill(x + 18, y + 7, x + 21, y + 11, CHERRY);
    }
}
