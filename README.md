<p align="center">
  <img src="banner.png" alt="NetherUpdate Banner" width="760"/>
</p>

# 🔥 NetherUpdate (Minecraft 1.16 Backport)

[![CurseForge](https://img.shields.io/badge/CurseForge-NetherUpdate-F16436?style=for-the-badge&logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/netherite-1-7-10-1-12-1-14)
[![Modrinth](https://img.shields.io/badge/Modrinth-NetherUpdate-00AF5C?style=for-the-badge&logo=modrinth&logoColor=white)](https://modrinth.com/mod/netherupdate-netherite)
[![Requires](https://img.shields.io/badge/Requires-FrostBackportLib%201.0.1+-3B82F6?style=for-the-badge)](https://github.com/FrostBreker/FrostBackportLib)

**NetherUpdate** (`netherite`) brings the **Minecraft 1.16 _Nether Update_** to classic versions of Minecraft Forge (**1.12.2** & **1.7.10**) with full feature parity, official 1.16.5 textures & *Pigstep* audio, and automatic cross-mod synergies via the **FrostBackport Ecosystem**.

---

## 📦 Supported Versions

| Minecraft | Latest Version | Loader | Java | Required Library | Status |
| :--- | :---: | :--- | :---: | :---: | :---: |
| **1.12.2** | `2.0.1` | Forge 14.23.5 (rec. `2860`) | 8 | `FrostBackportLib 1.0.1+` | ✅ Supported |
| **1.7.10** | `2.0.1` | Forge 10.13.4 (rec. `1614`) | 8 | `FrostBackportLib 1.0.1+` | ✅ Supported |

---

## ✨ Highlights

- **Netherite Tier (Fireproof!)**: Ancient Debris worldgen (`Y=8–22` & `Y=23–119`), Netherite Scrap/Ingot/Block, full Netherite Tools & 3D Armor (lava/fire indestructible, `+10%` knockback resistance per piece).
- **Crimson & Warped Forests**: Expansive Nether biome regions, Nylium (bonemeal + Netherrack drop), Huge Fungi + Shroomlights, axe-strippable Stems/Hyphae, Planks, Stairs, Slabs, Doors, Trapdoors, Fences, Gates, Plates, Buttons, Weeping & Twisting Vines.
- **Blackstone, Basalt & Utility**: Blackstone/Polished/Bricks/Gilded (+ Stairs, Slabs, Walls), Basalt/Polished, Nether Gold Ore, Soul Soil/Torch/Lantern, Crying Obsidian, chargeable **Respawn Anchor**, **Lodestone** (compass binding), **Target** (arrow-triggered Redstone), **Chain**, **Soul Speed** (I–III), and official **Pigstep** Music Disc.
- **All 5 1.16 Mobs & Structures (`1.12.2` & `1.7.10`)**: **Piglin** (gold neutrality + bartering), **Piglin Brute**, **Hoglin**, **Zoglin**, and **Strider** (lava-walking & rideable with Warped Fungus on a Stick), plus **Ruined Portals** & **Bastion Remnants**.
- **FrostBackport Ecosystem Synergies**: Automatically unlocks **Netherite Upgrade**, **Netherite 3D Armor Trim**, and **Crimson/Warped Hanging Signs** inside **[OneTwentyBackport](https://github.com/FrostBreker/OneTwentyBackport)** (`1.12.2`)!

---

## 🔗 FrostBackport Ecosystem

| Mod | Backports | Repository |
| :--- | :--- | :--- |
| **FrostBackportLib** *(Required)* | Shared APIs, tags & config | [FrostBreker/FrostBackportLib](https://github.com/FrostBreker/FrostBackportLib) |
| **OneTwentyOneBackport** | Minecraft 1.21 *Tricky Trials* | [FrostBreker/OneTwentyOneBackport](https://github.com/FrostBreker/OneTwentyOneBackport) |
| **OneTwentyBackport** | Minecraft 1.20 *Trails & Tales* | [FrostBreker/OneTwentyBackport](https://github.com/FrostBreker/OneTwentyBackport) |
| **CavesAndCliffsBackport** | Minecraft 1.17 & 1.18 *Caves & Cliffs* | [FrostBreker/CavesAndCliffsBackport](https://github.com/FrostBreker/CavesAndCliffsBackport) |
| **NetherUpdate** *(this repo)* | Minecraft 1.16 *Nether Update* | [FrostBreker/NetherUpdate-Backport-Mod](https://github.com/FrostBreker/NetherUpdate-Backport-Mod) |

---

## 🛠️ Building from Source

First install **FrostBackportLib** locally (`./gradlew publishToMavenLocal`), then:

```bash
# 1.12.2 Forge (Java 8 toolchain)
cd 1.12.2-forge && ./gradlew build

# 1.7.10 Forge (RetroFuturaGradle, Java 8 toolchain)
cd 1.7.10-forge && ./gradlew build
```

---

## 📄 License

All Rights Reserved — © 2026 **FrostBreker**. See [LICENSE](LICENSE) for details.
