package dev.winterclient;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class ClientConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("winterclient.json");

    public boolean toggleSprint = false;
    public boolean showFps = true;
    public boolean showCoordinates = false;
    public boolean showKeystrokes = false;

    public void load() {
        if (!Files.exists(FILE)) {
            save();
            return;
        }
        try {
            ClientConfig loaded = GSON.fromJson(Files.readString(FILE), ClientConfig.class);
            if (loaded != null) {
                toggleSprint = loaded.toggleSprint;
                showFps = loaded.showFps;
                showCoordinates = loaded.showCoordinates;
                showKeystrokes = loaded.showKeystrokes;
            }
        } catch (Exception ignored) {
            // Keep safe defaults if the user's config is malformed.
        }
    }

    public void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, GSON.toJson(this));
        } catch (IOException ignored) {
            // A config write failure should not crash the game.
        }
    }
}
