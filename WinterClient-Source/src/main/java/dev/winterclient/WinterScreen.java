package dev.winterclient;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class WinterScreen extends Screen {
    private int selectedTab = 0;
    private static final String[] TABS = {"ALL MODS", "MOVEMENT", "HUD", "VISUALS"};

    public WinterScreen() {
        super(Text.literal("Winter Client"));
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        this.renderBackground(ctx);

        int panelW = Math.min(650, this.width - 40);
        int panelH = Math.min(390, this.height - 40);
        int left = (this.width - panelW) / 2;
        int top = (this.height - panelH) / 2;

        // Frosted dark panel with icy accent rails.
        ctx.fill(left, top, left + panelW, top + panelH, 0xF20A1422);
        ctx.fill(left, top, left + panelW, top + 3, 0xFF55D8FF);
        ctx.fill(left, top + 3, left + 150, top + panelH, 0xB20E2033);
        ctx.fill(left + 150, top + 3, left + 151, top + panelH, 0x6655D8FF);

        ctx.drawText(this.textRenderer, Text.literal("❄ WINTER CLIENT"),
                left + 20, top + 17, 0xFFBDEFFF, false);
        ctx.drawText(this.textRenderer, Text.literal("CLIENT SETTINGS  •  v0.1.0"),
                left + 20, top + 32, 0xFF7F9FB5, false);

        for (int i = 0; i < TABS.length; i++) {
            int ty = top + 66 + i * 31;
            boolean active = selectedTab == i;
            if (active) {
                ctx.fill(left + 10, ty - 5, left + 140, ty + 18, 0xAA176080);
                ctx.fill(left + 10, ty - 5, left + 13, ty + 18, 0xFF65DFFF);
            }
            ctx.drawText(this.textRenderer, Text.literal(TABS[i]),
                    left + 22, ty, active ? 0xFFFFFFFF : 0xFF91A9BA, false);
        }

        int contentX = left + 172;
        int contentY = top + 68;
        ctx.drawText(this.textRenderer, Text.literal(tabTitle()),
                contentX, contentY - 5, 0xFFFFFFFF, false);
        ctx.drawText(this.textRenderer,
                Text.literal("Click a switch to enable or disable a feature."),
                contentX, contentY + 13, 0xFF91A9BA, false);

        int rowY = contentY + 45;
        if (selectedTab == 0 || selectedTab == 1) {
            drawToggle(ctx, contentX, rowY, "Toggle Sprint",
                    "Keeps sprint active while you move.", WinterClient.CONFIG.toggleSprint, mouseX, mouseY);
            rowY += 53;
        }
        if (selectedTab == 0 || selectedTab == 2) {
            drawToggle(ctx, contentX, rowY, "FPS Counter",
                    "Shows your current frames per second.", WinterClient.CONFIG.showFps, mouseX, mouseY);
            rowY += 53;
            drawToggle(ctx, contentX, rowY, "Coordinates",
                    "Shows your current XYZ position.", WinterClient.CONFIG.showCoordinates, mouseX, mouseY);
            rowY += 53;
            drawToggle(ctx, contentX, rowY, "Keystrokes",
                    "Coming in a future update.", WinterClient.CONFIG.showKeystrokes, mouseX, mouseY);
        }

        ctx.drawText(this.textRenderer,
                Text.literal("RIGHT SHIFT  •  CLOSE MENU"),
                left + 20, top + panelH - 22, 0xFF6E8DA5, false);

        super.render(ctx, mouseX, mouseY, delta);
    }

    private String tabTitle() {
        return switch (selectedTab) {
            case 1 -> "MOVEMENT";
            case 2 -> "HUD";
            case 3 -> "VISUALS";
            default -> "FEATURES";
        };
    }

    private void drawToggle(DrawContext ctx, int x, int y, String title, String subtitle,
                            boolean enabled, int mouseX, int mouseY) {
        int w = Math.min(440, this.width / 2 - 30);
        boolean hovered = mouseX >= x && mouseX <= x + w && mouseY >= y - 8 && mouseY <= y + 34;
        ctx.fill(x, y - 8, x + w, y + 36, hovered ? 0xCC1B3549 : 0xAA122638);
        ctx.drawText(this.textRenderer, Text.literal(title), x + 12, y, 0xFFF0FAFF, false);
        ctx.drawText(this.textRenderer, Text.literal(subtitle), x + 12, y + 15, 0xFF8DA8BA, false);
        int sx = x + w - 48;
        int sy = y + 3;
        ctx.fill(sx, sy, sx + 34, sy + 16, enabled ? 0xFF27A9D0 : 0xFF405565);
        ctx.fill(enabled ? sx + 19 : sx + 2, sy + 2, enabled ? sx + 32 : sx + 15, sy + 14,
                0xFFFFFFFF);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);

        int panelW = Math.min(650, this.width - 40);
        int panelH = Math.min(390, this.height - 40);
        int left = (this.width - panelW) / 2;
        int top = (this.height - panelH) / 2;

        for (int i = 0; i < TABS.length; i++) {
            int ty = top + 66 + i * 31;
            if (mouseX >= left + 10 && mouseX <= left + 145 && mouseY >= ty - 7 && mouseY <= ty + 21) {
                selectedTab = i;
                return true;
            }
        }

        int x = left + 172;
        int y = top + 68 + 45;
        if (selectedTab == 0 || selectedTab == 1) {
            if (insideRow(mouseX, mouseY, x, y)) {
                WinterClient.CONFIG.toggleSprint = !WinterClient.CONFIG.toggleSprint;
                WinterClient.CONFIG.save();
                return true;
            }
            y += 53;
        }
        if (selectedTab == 0 || selectedTab == 2) {
            if (insideRow(mouseX, mouseY, x, y)) {
                WinterClient.CONFIG.showFps = !WinterClient.CONFIG.showFps;
                WinterClient.CONFIG.save();
                return true;
            }
            y += 53;
            if (insideRow(mouseX, mouseY, x, y)) {
                WinterClient.CONFIG.showCoordinates = !WinterClient.CONFIG.showCoordinates;
                WinterClient.CONFIG.save();
                return true;
            }
            y += 53;
            if (insideRow(mouseX, mouseY, x, y)) {
                WinterClient.CONFIG.showKeystrokes = !WinterClient.CONFIG.showKeystrokes;
                WinterClient.CONFIG.save();
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    private boolean insideRow(double mx, double my, int x, int y) {
        int w = Math.min(440, this.width / 2 - 30);
        return mx >= x && mx <= x + w && my >= y - 8 && my <= y + 36;
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
