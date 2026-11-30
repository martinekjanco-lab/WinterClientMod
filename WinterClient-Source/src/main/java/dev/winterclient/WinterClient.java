package dev.winterclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class WinterClient implements ClientModInitializer {
    public static final String MOD_ID = "winterclient";
    public static final ClientConfig CONFIG = new ClientConfig();

    private static KeyBinding openMenuKey;

    @Override
    public void onInitializeClient() {
        CONFIG.load();

        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.winterclient.open_menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.winterclient"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.wasPressed()) {
                if (client.currentScreen instanceof WinterScreen) {
                    client.setScreen(null);
                } else if (client.currentScreen == null) {
                    client.setScreen(new WinterScreen());
                }
            }

            if (client.player != null && client.options != null) {
                if (CONFIG.toggleSprint) {
                    client.options.sprintKey.setPressed(true);
                }
            }
        });

        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.options.hudHidden) return;

            int x = 8;
            int y = 8;
            if (CONFIG.showFps) {
                drawContext.drawText(client.textRenderer,
                        Text.literal("FPS " + client.getCurrentFps()),
                        x, y, 0xFF9BE7FF, true);
                y += 12;
            }
            if (CONFIG.showCoordinates) {
                String coords = String.format("XYZ %.1f / %.1f / %.1f",
                        client.player.getX(), client.player.getY(), client.player.getZ());
                drawContext.drawText(client.textRenderer, Text.literal(coords),
                        x, y, 0xFFEAF8FF, true);
            }
        });
    }
}
