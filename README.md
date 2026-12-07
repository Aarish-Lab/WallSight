# Dark_Venice's Wallsight (1.2.0) for Minecraft 26.3

Client-side Fabric mod with a configurable knockback guard and through-walls ESP for players, hostile mobs and containers.

## Requirements

- Minecraft Java Edition 26.3
- Fabric Loader 0.20.1 or newer
- Fabric API for Minecraft 26.3
- Java 25
- Mod Menu 21 or newer (optional)

WallSight no longer needs owo-lib. The settings screen uses native Minecraft widgets.

## Build

Run the Gradle build with Java 25:

```sh
./gradlew build
```

The jar is created at `build/libs/DarkVenice_Wallsight_26_3.jar`. The build workflow also runs the Minecraft-independent self-tests and checks the packaged jar.

## Install and configure

Place the jar and Fabric API in the Minecraft `mods` folder. Add Mod Menu if you want a configure button. Press Right Shift in-game to open settings; the key can be rebound in Controls.

The screen controls the master switch, knockback guard, player/hostile/container highlights, ESP radius, and highlight colours. Colours cycle through the built-in presets.

## Multiplayer

The knockback guard and through-walls player display may break server rules and can lead to removal from a server. Use these features only in singleplayer, your own server, or where the server rules allow them.
