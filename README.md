# Duststalker

A hostile desert mob for Minecraft Java 26.3 using Fabric.

## Implemented in the repository
- Hostile entity registration and desert-biome spawn entries.
- High-difficulty stats: 60 health, 10 attack damage, 6 armour.
- Melee pursuit and cooldown-based leap attacks.
- A custom six-cuboid model reconstructed from the supplied Blockbench OBJ.
- Semi-transparent rendering, with a ten-second fully visible reveal after damage.
- One random vanilla item drop on death; air and command blocks are excluded.
- The supplied 128x128 texture is stored as base64 source and decoded into the resource tree during the Gradle build.

## Build
Requires Java 25 and Gradle 9.6.

```bash
gradle build
```

The JAR is written to `build/libs/` after a successful build. The project has not yet passed a verified CI build, so treat this as work in progress until the first successful build and an in-game test.
