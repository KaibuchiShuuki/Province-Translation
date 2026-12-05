# Province Translation Neo (NeoForge 26.2)

<img src="../../logo.png" alt="Province Translation" width="120" align="right">

> **English** is below, [中文在 §中文](#中文) — both halves describe the same mod.
> 本文件英文在前、中文在后（[跳到中文](#中文)），两半讲的是同一个模组。

The NeoForge build of [Province Translation](../fabric/README.md): the same six interface languages — 繁體中文, Français, Русский, Español, 日本語, 한국어 — for [Province Neo](https://github.com/KaibuchiShuuki/Province) on Minecraft 26.2.

这是 [Province Translation](../fabric/README.md) 的 NeoForge 版：同样的六种界面语言——繁體中文、Français、Русский、Español、日本語、한국어——给 Minecraft 26.2 上的 [Province Neo](https://github.com/KaibuchiShuuki/Province)。

---

## Install

1. NeoForge 26.2.0.95 (or newer on the 26.2 line), Java 25.
2. Drop `ProvinceNeo-0.2.4+26.2.jar` and `ProvinceTranslationNeo-0.2.4.0.jar` into `mods`.
3. Pick a language in Province Neo's settings. The six appear only while this pack is installed.

**Dependencies:** `province_neo >= 0.2.4` is declared as required in `META-INF/neoforge.mods.toml`, side CLIENT.

## What is different from the Fabric pack

| | Fabric | NeoForge |
| --- | --- | --- |
| Mod id | `province-translation` | `province_translation_neo` (NeoForge ids reject hyphens) |
| Entry point | none, pure resources | empty `@Mod` class — `javafml` refuses a mod without one |
| Jar | `ProvinceTranslation-0.2.4.0.jar` | `ProvinceTranslationNeo-0.2.4.0.jar` |
| One file for all MC versions | yes | no, it targets 26.2 / 26.2.0.95 |
| How Province reads it | classpath resource | `ModList` + `IModFile.getContents()` |

The last row matters: NeoForge gives every mod its own class loader, so Province Neo can no longer find `assets/mc-province/lang/fr_fr.json` through its own class loader. It walks `ModList.get().getModFiles()` and opens the file from the pack's jar instead. Nothing changes on this side — the six JSON files stay exactly where they are.

## Layout

```
neoforge/26.2/
  build.gradle              plain java plugin, compileOnly the loader jar for @Mod
  gradle.properties         translation_version=0.2.4.0
  src/main/java/com/mcprovince/translation/ProvinceTranslationNeo.java
  src/main/resources/
    META-INF/neoforge.mods.toml
    assets/mc-province/icon.png
    assets/mc-province/lang/  zh_tw fr_fr ru_ru es_es ja_jp ko_kr
  0.2.4.0/                  ProvinceTranslationNeo-0.2.4.0.jar + changelog
```

## Build

```powershell
Push-Location D:\DSH\mc-province-translation\neoforge\26.2
.\gradlew.bat build --console=plain --offline
```

`build\libs\ProvinceTranslationNeo-0.2.4.0.jar`. `processResources` expands the version into `neoforge.mods.toml`; there is no `fabric.mod.json` here.

There is no NeoForge Gradle plugin in this project on purpose: `maven.neoforged.net` is unreachable from this machine, so the only external dependency is `loader-11.0.16.jar`, taken straight from the installed game (`libraries\net\neoforged\fancymodloader\loader\11.0.16\`). It supplies `net.neoforged.fml.common.Mod` and nothing else is needed.

---

## 中文

### 安装

1. NeoForge 26.2.0.95（26.2 线更新版本也行），Java 25。
2. 把 `ProvinceNeo-0.2.4+26.2.jar` 和 `ProvinceTranslationNeo-0.2.4.0.jar` 一起丢进 `mods`。
3. 在 Province Neo 的设置里选语言。这六种只有装了这个包才会出现。

**依赖：** `META-INF/neoforge.mods.toml` 里把 `province_neo >= 0.2.4` 声明成必需，side CLIENT。

### 和 Fabric 版的区别

- **模组 id** 是 `province_translation_neo`——NeoForge 的 ID 规则不认连字符。
- **多了一个空的 `@Mod` 类**：`javafml` 不接受没有入口点的模组，纯资源包也得有壳。
- **不再一个文件通吃所有版本**：这只 jar 钉在 Minecraft 26.2 / NeoForge 26.2.0.95 上。
- **读取方式变了**：NeoForge 每个模组一个类加载器，本体看不到翻译包 jar 里的资源，所以 Province Neo 改成走 `ModList` + `IModFile.getContents()` 去开文件。翻译包这边完全不用动，六份 JSON 还是原来那六份。

### 目录

```
neoforge/26.2/
  build.gradle              纯 java 插件，只为 @Mod 注解 compileOnly 加载器 jar
  gradle.properties         translation_version=0.2.4.0
  src/main/java/com/mcprovince/translation/ProvinceTranslationNeo.java
  src/main/resources/
    META-INF/neoforge.mods.toml
    assets/mc-province/icon.png
    assets/mc-province/lang/  zh_tw fr_fr ru_ru es_es ja_jp ko_kr
  0.2.4.0/                  产物 jar + changelog
```

### 构建

```powershell
Push-Location D:\DSH\mc-province-translation\neoforge\26.2
.\gradlew.bat build --console=plain --offline
```

产物 `build\libs\ProvinceTranslationNeo-0.2.4.0.jar`。`processResources` 把版本号展开进 `neoforge.mods.toml`；这里没有 `fabric.mod.json`。

这个工程故意不用 NeoForge 的 Gradle 插件：本机连不上 `maven.neoforged.net`，所以唯一的外部依赖是从已装好的游戏里取的 `loader-11.0.16.jar`（`libraries\net\neoforged\fancymodloader\loader\11.0.16\`），它只提供 `net.neoforged.fml.common.Mod` 一个注解，够用了。
