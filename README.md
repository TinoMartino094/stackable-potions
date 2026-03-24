# Stackable Potions

![License](https://img.shields.io/github/license/TinoMartino/stackable-potions)
![Minecraft](https://img.shields.io/badge/Minecraft-26.1-blue)
![Fabric](https://img.shields.io/badge/Fabric-0.144.0-gold)

A lightweight, server-side Minecraft mod that allows potions to be stacked up to **16** in a single slot. This mod is designed for survival efficiency and server performance, requiring no client-side installation.

## Current Features

- **Stackable Potions:** Increases the maximum stack size of all potions (Water Bottles, Mundane, Thick, Awkward, and all effect potions) to 16.
- **Retroactive Patching:** Automatically fixes existing potions in player inventories upon login.
- **Clean Mixin Integration:** Intercepts inventory updates to ensure all new potions (from crafting, chests, or drops) become stackable immediately.
- **Server-Side Only:** Pure server-side implementation. Vanilla clients can join without needing the mod.

## How to Use

1. **Install:** Simply drop the `.jar` file into your server's `mods` folder.
2. **Play:** Once the server starts, all potions will naturally stack up to 16.
3. **Compatibility:** Works seamlessly with vanilla clients and most other Fabric mods.

## License

This project is licensed under the **MIT License**. See the [LICENSE](LICENSE) file for details.

---

*This mod was developed with AI assistance for rapid iteration and code quality.*
