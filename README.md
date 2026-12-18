# Province Neo 1.1.0 · NeoForge

[项目主页](https://github.com/KaibuchiShuuki/ProvinceNeo) · [反馈问题](https://github.com/KaibuchiShuuki/ProvinceNeo/issues)

[简体中文](README.md) · [English](README_EN.md) · [Changelog](CHANGELOG-1.1.0+1.21.1-neoforge.md)

先移出旧版本体，再把 `ProvinceNeo-1.1.0+1.21.1.jar` 放进 `mods`。同一实例只装一份本体。使用匹配的 NeoForge 和 NeoForge 版 Xaero 地图。打开世界地图后，按 **P** 切换编辑模式，按 **R** 开关区划图层。需要小地图叠层时再装 Xaero’s Minimap。

## 实测依赖

| Minecraft | Java | NeoForge | World Map | Minimap |
|---|---|---|---|---|
| 1.21 | 21 | 21.0.167 | 1.47.0 | 26.6.0 |
| 1.21.1 | 21 | 21.1.268 | 1.47.0 | 26.6.0 |

以 1.21.1 编译，兼容 1.21。保留 NeoForge 客户端事件、独立的翻译包资源读取和模组 ID province_neo。26.2 维持旧版。

[操作和数据恢复指南](GUIDE.md) · [测试记录](VALIDATION.md)

## 构建

进入本目录，使用 JDK 21 和已安装的 1.21.1 / 21.1.268 实例。MINECRAFT_HOME 指向 .minecraft，或用 -PmcRoot 传入。自定义实例名使用 -PmcVersion。

`./gradlew.bat build --offline "-PmcRoot=<.minecraft>" "-PmcVersion=<instance>"`

## 1.1.0

- 大范围区划的轮廓按版本缓存，按视野筛选线段，合并可连续绘制的直线。选区笔和选区擦只追加变化的笔迹。保留矢量边界和已有的显示精度选项。
- 区划树每行保留设置、新建下级和拖动排序。区划设置把名称、级别、配色与操作分组，删除整块区划需要再次确认，包含全部下级。撤销入口在区划树下方。
- “删除水体”按区划内的连通面积筛选地表水。总设置可调整面积阈值，默认严格大于 10,000 平方方块。进度条显示扫描和裁剪进度，可取消。确认后同步裁剪全部下级，保留缺少数据的区域。
- 将三种 PNG 导出方式合并到“导出地图”悬停菜单。支持当前视野、世界全图和指定范围。
- 可选翻译包升级至 1.1.0.0。每种加载器各用一份，匹配本体 1.1.0。

可选翻译包 · 将 `ProvinceTranslationNeo-1.1.0.0.jar` 与 1.1.0 本体一起放进 `mods`。同一加载器的所有游戏版本共用这一份。
