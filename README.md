# Duststalker

A hostile desert mob for Minecraft Java 26.3 using Fabric.

## Implemented so far
- Registers a hostile Duststalker entity.
- Adds natural spawning in desert biomes.
- Uses a high-health, high-damage stat profile.
- Includes melee pursuit and a cooldown-based leap attack.

## Still being developed
- Custom renderer and integration of the supplied Blockbench model/texture.
- Semi-transparent idle appearance and a 10-second fully visible window after damage.
- Exactly one random vanilla item drop on death, excluding command blocks.
- A tested downloadable JAR.

## Build
Requires Java 25 and Gradle 9.6.

```bash
gradle build
```

The JAR should be written to `build/libs/` after a successful build.

## Supplied model files
The project owner supplied `duststalker.obj`, `materials.mtl`, and `texture.png`. They have been inspected, but are not yet integrated into the game renderer.
