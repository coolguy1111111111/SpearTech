# Spear Tech

Spear Tech is a Meteor Client addon for Minecraft 1.21.11 focused on spear combat, movement and visualization.

The repository is intentionally small and review-friendly: the behavior is split into named modules, the Minecraft hooks are isolated in two Mixins, and there is no obfuscation or generated source.

## Modules

Spear Swap, Spear Cooldown, Spear Velocity, the Lunge Boost, Spear Reach, the range preview and the HUD work in multiplayer, though the server may limit reach and movement. One Shot only works in singleplayer. Only use this where the server allows it.

| Module | Purpose |
| --- | --- |
| Spear Swap | Selects an appropriate spear from the hotbar before an attack. |
| Lunge Boost | Adds a configurable impulse after a Lunge piercing attack. |
| Spear Reach | Adjusts entity interaction range while using a spear. |
| One Shot | Adjusts spear attack damage using a minimum or multiplier mode. |
| Spear Cooldown | Prevents attacks below a configurable attack-charge threshold. |
| Spear Velocity | Applies a configurable horizontal movement multiplier. |
| Spear Range Preview | Draws the current interaction range in-world. |
| Spear Status HUD | Shows spear charge, reach and Lunge level. |

## Code map

```text
src/main/java/babou/speartech/
├── SpearTechAddon.java        # Registration only
├── modules/                   # One Meteor module per file
├── mixin/                     # Minecraft hooks used by Reach, Damage and Lunge
├── hud/                       # Visual-only Meteor HUD element
└── util/WorldGuard.java       # Environment checks for gameplay modifiers
```

The two Mixins are deliberately small:

- `PlayerMixin` forwards `entityInteractionRange()` to `SpearReach`.
- `LivingEntityMixin` forwards attack damage to `OneShot`.

## Build

Requirements:

- JDK 21
- Gradle 9.2.0
- Internet access for Fabric/Meteor dependencies

```bash
gradle build
```

The compiled JAR is written to `build/libs/`.

## Target

- Minecraft 1.21.11
- Fabric Loader 0.18.2+
- Meteor Client 1.21.11
- Java 21

## License

GPL-3.0-only.
