# Winter Client (starter build)

A client-side Fabric mod starter for Minecraft Java 1.21.11.

## Included in this first build
- Right Shift opens/closes the Winter Client menu.
- Original dark/icy-blue settings interface with category tabs.
- Toggle Sprint.
- FPS HUD.
- Coordinates HUD.
- Settings saved to `config/winterclient.json`.

## Not included yet
The Keystrokes entry is currently a labelled placeholder and is not enabled as a working feature. Additional HUD widgets, draggable HUD editing, search, profiles, particles, and advanced optimizations are planned for later iterations.

## Build on Windows
1. Install a Java 21 JDK.
2. Install Gradle 8.14 or newer.
3. Open this folder in a terminal.
4. Run `gradle build`.
5. The remapped mod JAR will be in `build/libs/`.

Copy the non-`-dev` JAR into `.minecraft/mods` and launch Minecraft 1.21.11 with Fabric Loader and Fabric API 0.141.6+1.21.11.

## Notes
This environment could not download Gradle or Fabric dependencies, so the project has not been compiled or runtime-tested here. Do not treat this source archive as a verified JAR. Performance gains depend on hardware, settings, and the rest of the modpack; no fixed FPS increase can be promised.
