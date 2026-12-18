# Province Neo 1.1.0 · NeoForge

[Project home](https://github.com/KaibuchiShuuki/ProvinceNeo) · [Report an issue](https://github.com/KaibuchiShuuki/ProvinceNeo/issues)

[简体中文](README.md) · [English](README_EN.md) · [Changelog](CHANGELOG-1.1.0+1.21.1-neoforge.md)

Put only `ProvinceNeo-1.1.0+1.21.1.jar` in `mods` for this mod. Remove any older copy first. Use the matching NeoForge build of each map mod. Open Xaero’s World Map and press **P** to edit or **R** to toggle the layer. Install Minimap for minimap overlays.

## Tested dependencies

| Minecraft | Java | NeoForge | World Map | Minimap |
|---|---|---|---|---|
| 1.21 | 21 | 21.0.167 | 1.47.0 | 26.6.0 |
| 1.21.1 | 21 | 21.1.268 | 1.47.0 | 26.6.0 |

Built for 1.21.1 and also compatible with 1.21. Keeps the NeoForge client events, translation lookup and province_neo ID. The 26.2 port stays on its existing release.

[Player guide](GUIDE_EN.md) · [Test results](VALIDATION.md)

## Build

Use the Gradle wrapper in this directory with JDK 21 and an installed 1.21.1 / 21.1.268 instance. Set MINECRAFT_HOME to the game root or pass -PmcRoot. Use -PmcVersion for a custom instance name.

`./gradlew.bat build --offline "-PmcRoot=<.minecraft>" "-PmcVersion=<instance>"`

## 1.1.0

- Cache region paths, skip offscreen edges and extend a brush or eraser stroke incrementally. Saved boundaries and the precision controls stay intact.
- Each row keeps settings, add child and reorder. Region settings group names, level and color. Deleting a region and its descendants requires confirmation. Undo is in the tree footer.
- Remove water scans surface water inside the region. Change the threshold in Settings. By default, only bodies larger than 10,000 square blocks qualify. Track progress or cancel, then confirm to clip all descendants in one undoable edit. Unknown cells stay in place.
- Hover over Export map to choose Current view, Whole map or Custom area.
- Optional translation pack 1.1.0.0 matches Province 1.1.0. Use one file per loader.

Optional languages · Put `ProvinceTranslationNeo-1.1.0.0.jar` in `mods` alongside this 1.1.0 file. The same pack covers every supported Minecraft version on this loader.
