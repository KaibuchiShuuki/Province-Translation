# Province Translation Neo

Extra interface languages for **Province Neo** — Traditional Chinese, French, Russian, Spanish, Japanese and Korean. Install it and Province Neo follows the game language; without it Province Neo ships with Simplified Chinese and English only.

**One jar, both NeoForge lines.** The same file works on 1.21.1 (NeoForge 21.1.268) and 26.2 (NeoForge 26.2.0.95). Nothing in it touches Minecraft classes — it is six JSON tables plus an empty `@Mod` shell — so there is no per-version code to fork.

## Requirements

| | |
| --- | --- |
| Minecraft | 1.21.1 or 26.2 |
| NeoForge | 21.1.268 / 26.2.0.95 or newer |
| Province Neo | 0.2.4 or newer (mod id `province_neo`) |
| Java | 21+ (the jar is compiled to class version 65) |

## Install

1. Put `ProvinceTranslationNeo-0.2.4.0.jar` in `mods/`.
2. Keep `ProvinceNeo-0.2.4+<mc>.jar` in the same folder.
3. In game, open Province Neo's settings and pick a language — the six extra entries only appear while this jar is loaded.

Do not install this next to the Fabric translation jar: that one is `province-translation`, a different mod id, and the two loaders never share a folder anyway.

## Build

```bat
cd /d D:\DSH\mc-province-translation\neoforge
gradlew.bat build --offline
```

Output: `build/libs/ProvinceTranslationNeo-0.2.4.0.jar`. The build only needs the NeoForge loader jar for the `@Mod` annotation — no NeoGradle, no network, no Minecraft artifacts.

## Why it can be one jar

- The class is compiled to **Java 21** (major version 65). Java 21 loads 65, and Java 25 loads 65 too; the reverse is not true, which is why the toolchain must stay at 21.
- `META-INF/neoforge.mods.toml` declares `modLoader="javafml"` and `loaderVersion="[4,)"` — fancymodloader 4.0.45 (1.21.1) and 11.0.16 (26.2) both satisfy that range.
- `@Mod` exists under the same name in both loaders. We only use `value()`; the `depends()` element added in 26.x simply takes its default.

## Layout

```
neoforge/
├── build.gradle                 # java 21, compileOnly the local loader jar
├── gradle.properties            # translation_version=0.2.4.0
├── src/main/java/com/mcprovince/translation/ProvinceTranslationNeo.java
├── src/main/resources/META-INF/neoforge.mods.toml
├── src/main/resources/assets/mc-province/{icon.png, lang/*.json}
└── 0.2.4.0/                     # released jar + changelog
```

---

# Province Translation Neo（中文）

给 **Province Neo** 补的六种界面语言：繁体中文、法语、俄语、西班牙语、日语、韩语。装了它，Province Neo 就跟随游戏语言；不装只有简中和英文。

**一只 jar，两条 NeoForge 线通用。** 同一个文件在 1.21.1（NeoForge 21.1.268）和 26.2（NeoForge 26.2.0.95）上都能用——它不碰任何 Minecraft 类，只是六份 JSON 加一个空的 `@Mod` 壳，没有需要按版本分叉的代码。

## 需要什么

| | |
| --- | --- |
| Minecraft | 1.21.1 或 26.2 |
| NeoForge | 21.1.268 / 26.2.0.95 及以上 |
| Province Neo | 0.2.4 及以上（mod id `province_neo`） |
| Java | 21+（jar 编到 class 65） |

## 安装

1. 把 `ProvinceTranslationNeo-0.2.4.0.jar` 放进 `mods/`。
2. 同目录里要有 `ProvinceNeo-0.2.4+<mc>.jar`。
3. 进游戏打开 Province Neo 的设置挑语言——多出来的那六项只在这个 jar 被加载时出现。

别和 Fabric 的翻译包（`province-translation`）混着装，那是另一个 mod id；两个加载器本来也不共用一个目录。

## 构建

```bat
cd /d D:\DSH\mc-province-translation\neoforge
gradlew.bat build --offline
```

产物：`build/libs/ProvinceTranslationNeo-0.2.4.0.jar`。构建只需要本地 NeoForge loader jar 提供 `@Mod` 注解——不需要 NeoGradle，不联网，也不需要 Minecraft 的 jar。

## 为什么能合成一只

- 类编到 **Java 21**（major 65）。Java 21 能加载 65，Java 25 也能加载 65；反过来不行，所以 toolchain 必须留在 21。
- `META-INF/neoforge.mods.toml` 写了 `modLoader="javafml"` 和 `loaderVersion="[4,)"`——fancymodloader 4.0.45（1.21.1）与 11.0.16（26.2）都在这个范围里。
- `@Mod` 在两代 loader 里同名同类。我们只写 `value()`；26.x 新加的 `depends()` 走默认值即可。

## 目录

```
neoforge/
├── build.gradle                 # Java 21，compileOnly 本地 loader jar
├── gradle.properties            # translation_version=0.2.4.0
├── src/main/java/com/mcprovince/translation/ProvinceTranslationNeo.java
├── src/main/resources/META-INF/neoforge.mods.toml
├── src/main/resources/assets/mc-province/{icon.png, lang/*.json}
└── 0.2.4.0/                     # 发布用的 jar 与 changelog
```
