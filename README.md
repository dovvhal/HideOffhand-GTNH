# HideOffhandGTNH

A lightweight client-side Minecraft 1.7.10 mod for **GregTech: New Horizons (GTNH)** that hides the offhand item/hand rendering provided by Backhand.

## Requirements
- **Minecraft:** 1.7.10
- **Modpack / Environment:** GregTech: New Horizons (GTNH)
- **Dependencies:** UniMixins, Backhand (included in modern GTNH)

## Installation
1. Download the latest `hideoffhandingtnh-*.jar` from the [Releases](../../releases) page.
2. Place the `.jar` file into your instance's `mods` folder:
   - *Prism Launcher:* Right-click your GTNH instance → **Edit** → **Mods** → **Add file** (or open the `.minecraft/mods` folder directly).
3. Launch the game.

## Building from Source
This repository contains only the mod source code (`src/`) without the full Gradle build environment. To compile it yourself:
1. Set up a workspace using the [GTNewHorizons/ExampleMod1.7.10](https://github.com/GTNewHorizons/ExampleMod1.7.10) template.
2. Copy the `src/` folder from this repository into your workspace (replacing the example source files).
3. Update `modId` / `modName` in `gradle.properties` to match `hideoffhandingtnh`.
4. Run `./gradlew build`.

## Credits
Built using the [GTNewHorizons/ExampleMod1.7.10](https://github.com/GTNewHorizons/ExampleMod1.7.10) template (originally forked from [SinTh0r4s/ExampleMod1.7.10](https://github.com/SinTh0r4s/ExampleMod1.7.10)).

## License
Licensed under the [MIT License](LICENSE).