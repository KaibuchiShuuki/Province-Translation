# Province Translation

<img src="logo.png" alt="Province Translation" width="120" align="right">

> **English** is below, [中文在 §中文](#中文) — both halves say the same thing.
> 本文件英文在前、中文在后（[跳到中文](#中文)），两半讲的是同一件事。

Six extra interface languages — 繁體中文, Français, Русский, Español, 日本語, 한국어 — for [Province](https://github.com/KaibuchiShuuki/Province). One repository, two loader lines, each with its own Gradle project and its own jar.

给 [Province](https://github.com/KaibuchiShuuki/Province) 补六种界面语言——繁體中文、Français、Русский、Español、日本語、한국어。一个仓库，两条加载器线，各有自己的 Gradle 工程和 jar。

---

## What is in here

```
mc-province-translation/
  fabric/                      Fabric line, one jar for every Minecraft version
    build.gradle · gradle.properties · gradlew · gradle/ · src/
    README.md                  how it works, id, key rules, build
    0.2.4.0/                   ProvinceTranslation-0.2.4.0.jar + changelog
  neoforge/
    26.2/                      NeoForge line, pinned to Minecraft 26.2 / NeoForge 26.2.0.95
    1.21.1/                    NeoForge line, pinned to Minecraft 1.21.1 / NeoForge 21.1.268
      build.gradle · gradle.properties · gradlew · gradle/ · src/
      README.md                same six languages, different loader plumbing
      0.2.4.0/                 ProvinceTranslationNeo-0.2.4.0.jar + changelog
  AGENTS.md                    working rules for both lines
  RELEASE-BODY.md              GitHub Release body, Fabric line
  logo.png · LICENSE
```

| | Fabric | NeoForge |
| --- | --- | --- |
| Jar | `ProvinceTranslation-0.2.4.0.jar` | `ProvinceTranslationNeo-0.2.4.0.jar` |
| Mod id | `province-translation` | `province_translation_neo` |
| Needs | Province 0.2.4+ | Province Neo 0.2.4+ |
| Minecraft | 1.20.1 – 26.3, one file | 26.2 and 1.21.1, one jar each |
| Entry point | none, pure resources | empty `@Mod` class (`javafml` requires one) |

Both jars ship the same six language files at `assets/mc-province/lang/`. Neither contains `zh_cn.json` or `en_us.json` — those live in the Province jar itself.

## Install

Drop the jar next to Province in `mods`. Without it Province offers Simplified Chinese and English only; with it the language row gains the six languages and a follow-the-system entry.

## Build

```powershell
# Fabric
Push-Location D:\DSH\mc-province-translation\fabric
.\gradlew.bat build --console=plain --offline

# NeoForge
Push-Location D:\DSH\mc-province-translation\neoforge\26.2
.\gradlew.bat build --console=plain --offline

Push-Location D:\DSH\mc-province-translation\neoforge\1.21.1
.\gradlew.bat build --console=plain --offline
```

Each directory is a self-contained Gradle project — build from inside it, never from the repository root.

## Rules in one breath

`assets/mc-province/lang/*.json` only, **293 keys**, names copied from the base mod, missing keys fall back to English. Never add `zh_cn` / `en_us`. Non-ASCII text is written with the `write` tool or Python as UTF-8, never with PowerShell `Set-Content`. Details in [AGENTS.md](AGENTS.md).

---

## 中文

### 仓库结构

```
mc-province-translation/
  fabric/                      Fabric 线，一个 jar 通吃所有 Minecraft 版本
    README.md                  原理、id、键名规则、构建
    0.2.4.0/                   ProvinceTranslation-0.2.4.0.jar + changelog
  neoforge/
    26.2/                      NeoForge 线，钉在 Minecraft 26.2 / NeoForge 26.2.0.95
    1.21.1/                    NeoForge 线，钉在 Minecraft 1.21.1 / NeoForge 21.1.268
      README.md                同样六种语言，加载器接法不同
      0.2.4.0/                 ProvinceTranslationNeo-0.2.4.0.jar + changelog
  AGENTS.md                    两条线共用的工作规则
  RELEASE-BODY.md              GitHub Release 正文，Fabric 线
  logo.png · LICENSE
```

### 两条线的差别

- **jar 名**：Fabric 是 `ProvinceTranslation-0.2.4.0.jar`，NeoForge 是 `ProvinceTranslationNeo-0.2.4.0.jar`。
- **模组 id**：`province-translation` 对 `province_translation_neo`——NeoForge 的 ID 规则不认连字符，本体改成走 `ModList` 查这个新 id。
- **一个文件通吃所有版本**：Fabric 可以，NeoForge 不行——那边每只 jar 钉死在自己那条线（26.2、1.21.1）。
- **入口点**：Fabric 版是纯资源包；NeoForge 的 `javafml` 不接受没有 `@Mod` 类的模组，所以那边多一个空壳类。

两只 jar 里放的仍然是同样六份 `assets/mc-province/lang/*.json`，都没有 `zh_cn.json` / `en_us.json`——那两份在本体 jar 里。

### 安装

把 jar 和 Province 一起丢进 `mods`。不装就只有简体中文和英文；装了语言栏会多出六种语言和「跟随系统」一项。

### 构建

```powershell
# Fabric
Push-Location D:\DSH\mc-province-translation\fabric
.\gradlew.bat build --console=plain --offline

# NeoForge
Push-Location D:\DSH\mc-province-translation\neoforge\26.2
.\gradlew.bat build --console=plain --offline

Push-Location D:\DSH\mc-province-translation\neoforge\1.21.1
.\gradlew.bat build --console=plain --offline
```

两个目录各自是独立工程，必须进到目录里构建，在仓库根跑会失败。

### 一条话的规则

只放 `assets/mc-province/lang/*.json`，**293 键**，键名照抄本体，缺的键回退英文；不许出现 `zh_cn` / `en_us`；非 ASCII 文本只用 `write` 工具或 Python 以 UTF-8 写，别用 PowerShell 的 `Set-Content`。细节在 [AGENTS.md](AGENTS.md)。
