# Province Translation Neo (NeoForge 1.21.1)

The NeoForge build of [Province Translation](../fabric/README.md): the same six interface languages — 繁體中文, Français, Русский, Español, 日本語, 한국어 — for [Province Neo](https://github.com/KaibuchiShuuki/Province) on Minecraft 1.21.1.

这是 [Province Translation](../fabric/README.md) 的 NeoForge 1.21.1 版：同样的六种界面语言——繁體中文、Français、Русский、Español、日本語、한국어——给 Minecraft 1.21.1 上的 [Province Neo](https://github.com/KaibuchiShuuki/Province)。

## Install

1. NeoForge 21.1.268 (or newer on the 1.21.1 line), Java 21.
2. Drop `ProvinceNeo-0.2.4+1.21.1.jar` and `ProvinceTranslationNeo-0.2.4.0.jar` into `mods`.
3. Nothing to configure: Province Neo looks for `province_translation_neo` at startup and follows the game language.

The jar declares `province_neo [0.2.4,)` as a required dependency, so installing it without Province Neo stops the game at startup with a dependency error instead of quietly doing nothing.

### 安装

1. NeoForge 21.1.268（1.21.1 线更新版本也行），Java 21。
2. 把 `ProvinceNeo-0.2.4+1.21.1.jar` 和 `ProvinceTranslationNeo-0.2.4.0.jar` 一起丢进 `mods`。
3. 不用配置：Province Neo 启动时看 `province_translation_neo` 在不在，在就跟随游戏语言。

这只 jar 把 `province_neo [0.2.4,)` 声明成必需依赖，所以只装它不装本体，游戏会在启动时报依赖错误，而不是悄悄什么都不做。

## What is different from the Fabric pack

| | Fabric | NeoForge 1.21.1 |
| --- | --- | --- |
| Jar | `ProvinceTranslation-0.2.4.0.jar` | `ProvinceTranslationNeo-0.2.4.0.jar` |
| Mod id | `province-translation` | `province_translation_neo` |
| Entry point | none, pure resources | empty `@Mod` class — `javafml` refuses a mod without one |
| One file for all MC versions | yes | no, it targets 1.21.1 / NeoForge 21.1.268 |

The last two rows are the whole difference. NeoForge gives every mod its own class loader, so Province Neo can no longer find `assets/mc-province/lang/fr_fr.json` through its own class loader: on this line it walks `ModList.get().getModFiles()` and opens the file through `IModFile.findResource(...)` instead. Nothing changes on this side — the six JSON files stay exactly where they are.

`neoforge.mods.toml` also needs `modLoader="javafml"` and `loaderVersion` explicitly: fancymodloader 4.x has no defaults (the 26.2 line does).

### 和其他版本的区别

| | Fabric | NeoForge 1.21.1 |
| --- | --- | --- |
| jar | `ProvinceTranslation-0.2.4.0.jar` | `ProvinceTranslationNeo-0.2.4.0.jar` |
| 模组 ID | `province-translation` | `province_translation_neo` |
| 入口点 | 无，纯资源 | 空的 `@Mod` 类——`javafml` 不接受没有入口点的模组 |
| 一个文件通吃所有版本 | 是 | 否，钉在 1.21.1 / NeoForge 21.1.268 |

最后两行就是全部区别。NeoForge 给每个模组一个独立类加载器，Province Neo 用自己那条加载器看不到 `assets/mc-province/lang/fr_fr.json`：这条线上它遍历 `ModList.get().getModFiles()`，改用 `IModFile.findResource(...)` 打开。翻译包这边一个字都不用改，六份 JSON 原地不动。

另外 `neoforge.mods.toml` 必须显式写 `modLoader="javafml"` 和 `loaderVersion`——fancymodloader 4.x 没有默认值（26.2 那条线有）。

## Layout

```
neoforge/1.21.1/
  build.gradle              plain java plugin, compileOnly the loader jar for @Mod
  gradle.properties         translation_version · mod_id · mod_name · authors · license
  settings.gradle · gradlew · gradlew.bat · gradle/
  src/main/java/com/mcprovince/translation/ProvinceTranslationNeo.java
  src/main/resources/
    META-INF/neoforge.mods.toml
    assets/mc-province/
      icon.png
      lang/                 es_es · fr_fr · ja_jp · ko_kr · ru_ru · zh_tw
  0.2.4.0/                  ProvinceTranslationNeo-0.2.4.0.jar + changelog
```

### 目录

```
neoforge/1.21.1/
  build.gradle              纯 java 插件，只为 @Mod 注解 compileOnly 加载器 jar
  gradle.properties         translation_version · mod_id · mod_name · authors · license
  settings.gradle · gradlew · gradlew.bat · gradle/
  src/main/java/com/mcprovince/translation/ProvinceTranslationNeo.java
  src/main/resources/
    META-INF/neoforge.mods.toml
    assets/mc-province/
      icon.png
      lang/                 es_es · fr_fr · ja_jp · ko_kr · ru_ru · zh_tw
  0.2.4.0/                  ProvinceTranslationNeo-0.2.4.0.jar + changelog
```

## Build

```powershell
Push-Location D:\DSH\mc-province-translation\neoforge\1.21.1
.\gradlew.bat build --console=plain --offline
```

There is no NeoForge Gradle plugin in this project on purpose: `maven.neoforged.net` is unreachable from this machine, so the only external dependency is `loader-4.0.45.jar`, taken straight from the installed game (`libraries\net\neoforged\fancymodloader\loader\4.0.45\`). It supplies `net.neoforged.fml.common.Mod` and nothing else is needed. The toolchain is Java 21, so the `@Mod` shell's class file is version 65 — do not swap this jar with the 26.2 one, whose shell is compiled for Java 25.

### 构建

```powershell
Push-Location D:\DSH\mc-province-translation\neoforge\1.21.1
.\gradlew.bat build --console=plain --offline
```

这个工程故意不用 NeoForge 的 Gradle 插件：本机连不上 `maven.neoforged.net`，唯一的外部依赖是直接从装好的游戏里取的 `loader-4.0.45.jar`（`libraries\net\neoforged\fancymodloader\loader\4.0.45\`），只为了 `net.neoforged.fml.common.Mod` 那个注解。toolchain 是 Java 21，`@Mod` 壳的 class 版本是 65——别和 26.2 那只混用，那只的壳是 Java 25 编译的。
