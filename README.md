# Simple Barrels

Barrels that hold lots of a single item. Right click to put items in, left click to take a stack out, sneak left click for one.

Minecraft 1.20.1 (Forge and Fabric), 1.21.1 (NeoForge and Fabric), and 26.1 to 26.4 (NeoForge and Fabric).

Also adds barrels for Biomes O' Plenty, Regions Unexplored and Nature's Spirit woods when those mods are installed.

The dolly comes from Workshop Core, which is bundled with this mod.

## Building

One [Stonecutter](https://stonecutter.kikugie.dev/) project builds every version. Versions and dependencies live in `stonecutter.properties.toml`. Code that differs between versions or loaders is marked with `//? if` comments in `src/main/java`.

Build one target with `./gradlew :26.1.2-neoforge:build`. The targets are `1.20.1-fabric`, `1.20.1-forge`, `1.21.1-fabric`, `1.21.1-neoforge`, `26.1.2-fabric`, `26.1.2-neoforge`, `26.2-fabric`, `26.2-neoforge`, `26.3-fabric`, `26.3-neoforge`, `26.4-fabric` and `26.4-neoforge`. Build them one at a time. `-Pversion=...` overrides the mod version for test jars.

Resources live per era in `src/eras/26.1` (also used by 26.2, 26.3 and 26.4), `src/eras/1.21.1` and `src/eras/1.20.1`. Loader metadata templates are in `src/main/resources`.

Barrel json files are made by `python3 tools/gen_resources.py 26`, `python3 tools/gen_resources_1.21.1.py` and `python3 tools/gen_resources_1.20.1.py`, run from the repo root. Each writes its era folder, plus a `ModdedWoods` class in `tools/generated/` to merge into `src/main/java` by hand.
