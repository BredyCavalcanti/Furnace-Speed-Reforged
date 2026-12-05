# Furnace Speed Reforged

A small Forge mod for **Minecraft 1.20.1** that adds the `/gamerule SetFurnaceSpeed` rule.

## What it does

Controls the processing speed of vanilla furnace-based blocks. The supported value is clamped between **1x and 12,800x**.

## Requirements

- Minecraft 1.20.1
- Minecraft Forge 47+
- Java 17

## Building

On Windows:

```bat
gradlew.bat build
```

The compiled mod is written to `build/libs/`.

## Project layout

- `src/main/java/` — mod and mixin source
- `src/main/resources/` — mod metadata, mixin config, and icon
- `gradle/wrapper/` — Gradle wrapper configuration

Generated Gradle and build output is intentionally excluded from version control.
