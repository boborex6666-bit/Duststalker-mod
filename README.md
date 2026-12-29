# Duststalker

A hostile desert mob for Minecraft Java 26.3 using Fabric.

## Features
- Spawns naturally in desert and badlands biomes.
- Semi-transparent while idle; becomes fully visible for 10 seconds after taking damage.
- Uses melee pursuit and a cooldown-based leap attack.
- High-difficulty stats: 60 health, 10 attack damage, and 6 armour.
- Drops one random vanilla item on death, excluding air and command blocks.
- Uses the supplied texture with a six-cuboid model reconstructed from the supplied OBJ.

## Build
Requires Java 25 and Gradle 9.6.

```bash
gradle build
```

The mod JAR is written to `build/libs/duststalker-0.1.0.jar`. The GitHub Actions build has passed. It has not yet been tested in a live Minecraft client, so please report any in-game issues.

## Installation
1. Install Fabric Loader for Minecraft 26.3.
2. Install the matching Fabric API.
3. Put `duststalker-0.1.0.jar` in your Minecraft `mods` folder.
4. Launch the Fabric 26.3 profile.
