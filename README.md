# Mythic Realm（神话之境）

NeoForge 1.21.1 的大型内容模组工程骨架。当前是一个**可编译、可进游戏**的垂直切片：矿脉 → 原矿 → 冶炼 → 压缩块 → 配方闭环。

## 依赖版本

| 项目 | 版本 |
|---|---|
| Minecraft | 1.21.1 |
| NeoForge | 21.1.268 |
| JDK | 21 |
| Gradle | 8.10.2 |

## 两种构建方式

### 1. 云端构建（推荐，学校/无代理环境也能用）

推代码到 `main` 分支，GitHub Actions 自动构建：

1. 打开 https://github.com/mushroom-1231/mythicrealm/actions
2. 点最新一条成功的 work‍flow run
3. 页面底部 **Artifacts** 里下载 `mythicrealm-jar`，解压得到 `mythicrealm-0.1.0.jar`

构建结果会写回仓库的 `ci/last-build.md`（含报错前 200 行日志），编译报错直接看这个文件。

### 2. 本地构建（需要能访问 maven.neoforged.net）

```powershell
$env:JAVA_HOME='C:\Program Files\Java\jdk-21.0.10'
.\gradlew build          # 产物在 build/libs/
.\gradlew runClient      # 进游戏调试
.\gradlew runData        # 生成 JSON
```

> 国内网络访问不了官方源时会卡在 `createMinecraftArtifacts`。`settings.gradle` 里已经做了分流：检测到 `CI` 环境变量就走官方源，否则走 bmclapi 镜像（镜像只覆盖主包，本地仍可能失败）。

## 安装测试

把 jar 丢进 `mods` 文件夹（需要先装 NeoForge 21.1.268），进游戏后：

- 创造模式物品栅里多一个「神话之境」页签
- 主世界地下 -48 到 48 层会生成密银矿石（y 轴越低越常见）
- 用铁镐以上挖，掉粗密银 + 2~5 点经验
- 粗密银烧成密银锰，9 锰 ↔ 1 密银块

## 目录结构

```
src/main/java/com/mythicrealm/
├── MythicRealm.java              主入口
├── Config.java                   配置项
├── registry/
│   ├── ModBlocks.java            方块注册
│   ├── ModItems.java             物品 / 方块物品注册
│   └── ModCreativeTabs.java      创造模式物品栅
└── datagen/                      数据生成器（写 Java，生成 JSON）
    ├── DataGenerators.java       数据生成入口
    ├── ModBlockStateProvider.java  方块模型 + 状态
    ├── ModItemModelProvider.java   物品模型
    ├── ModBlockTags.java           挖掘工具标签
    ├── ModLootTables.java          掉落表
    ├── ModRecipes.java             配方
    ├── ModLangEn.java              英文语言
    └── ModLangZh.java              中文语言

src/main/resources/
├── META-INF/neoforge.mods.toml   模组元数据
├── pack.mcmeta
├── assets/mythicrealm/textures/  贴图（由 tools/textures.b64 在 CI 里还原）
└── data/mythicrealm/
    ├── worldgen/configured_feature/  矿脉形状
    ├── worldgen/placed_feature/      生成规则
    └── neoforge/biome_modifier/      注入生物群系
```

## 加一个新内容的固定流程

1. `ModBlocks` / `ModItems` 里注册
2. `ModCreativeTabs` 里放进物品栅
3. `ModLootTables` 里加掉落（漏了会挖了不掉东西）
4. `ModBlockTags` 里加挖掘工具和等级（漏了会挖不动或被木镐挖穿）
5. 放贴图到 `assets/mythicrealm/textures/block|item/`
6. `ModLangEn` / `ModLangZh` 加名字
7. push 等 CI，或本地跑 `gradlew runData`
8. 进游戏验证

## 踩过的坑

- `BlockTagsProvider` 在 1.21.1 里位于 `net.neoforged.neoforge.common.data`，不在 `net.minecraft.data.tags`
- JDK 21 不自带 `javax.annotation.Nullable`，别随手 import
- 新方块不写战利品表 = 挖了什么都不掉
- 贴图放错目录不会报错，只会显示紫黑格子

## 改名

全局替换 `mythicrealm` → 你的 modid，`com.mythicrealm` → 你的包名，并同步 `gradle.properties`。此时改成本最低。
