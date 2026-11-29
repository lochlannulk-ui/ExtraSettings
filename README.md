# ExtraSettings

Minecraft **1.21.11** Fabric client-side mod.

## Features
- Press **`~`** (tilde / grave accent) to open the settings GUI
- Toggle:
  - Show Nametags
  - Show Coordinates (HUD)
  - Big Red Potion Particles (for invisible effects)
  - Mute Minecart Sounds
  - Mute TNT Sounds

## Building
```bash
./gradlew build
```
The jar will be in `build/libs/`.

## Installing
Put the jar in your `.minecraft/mods` folder with Fabric Loader + Fabric API for 1.21.11.

## Notes
This is a starting point. The GUI + config + coordinates HUD work fully.  
The more advanced features (forced nametags, custom particles, sound muting) need additional mixins which can be added next.
