0.2.4.0 — first NeoForge 1.21.1 release

**New**

- **Six interface languages for Province Neo on 1.21.1**: Traditional Chinese, French, Russian, Spanish, Japanese and Korean.
- **One jar, no configuration.** Drop it in `mods` next to `ProvinceNeo-0.2.4+1.21.1.jar`. It is still a pure resource pack — the only code in it is an empty `@Mod` class, because NeoForge's `javafml` loader will not take a mod that has no entry point.
- **"Follow the system" works here too.** Province Neo asks `ModList` whether `province_translation_neo` is loaded; with the pack installed the language row gains a follow-the-system entry.

**Notes**

- Requires Province Neo 0.2.4 or newer (`province_neo [0.2.4,)`).
- This jar targets Minecraft 1.21.1 / NeoForge 21.1.268 and lives in its own Gradle project. The `@Mod` shell is compiled for Java 21 (class file 65); the 26.2 pack's shell is Java 25, so the two are not interchangeable.
- Language files are read by Province Neo through `ModList` + `IModFile.findResource(...)` on this line, so each mod's own class loader no longer matters.
- `neoforge.mods.toml` sets `modLoader="javafml"` and `loaderVersion="[4,)"`, which fancymodloader 4.x requires.

**Files:** ProvinceTranslationNeo-0.2.4.0.jar

---

0.2.4.0 —— 作为 Province Translation 的第一个 NeoForge 1.21.1 版本

**新增**

- **为 1.21.1 上的 Province Neo 提供六种界面语言**：繁体中文、法语、俄语、西班牙语、日语、韩语。
- **一个 jar，不用配置**。和 `ProvinceNeo-0.2.4+1.21.1.jar` 一起丢进 `mods` 就行。它仍然是纯资源包——里面唯一的代码是一个空的 `@Mod` 类，因为 NeoForge 的 `javafml` 不认没有入口点的模组。
- **「跟随系统」同样可用**。Province Neo 通过 `ModList` 判断 `province_translation_neo` 在不在；装了这个包，语言栏就多出「跟随系统」一项。

**说明**

- 需要 Province Neo 0.2.4 或更高版本（`province_neo [0.2.4,)`）。
- 这只 jar 面向 Minecraft 1.21.1 / NeoForge 21.1.268，有自己的 Gradle 工程。`@Mod` 壳按 Java 21 编译（class 版本 65），26.2 那个包是 Java 25，两者不能互换。
- 这条线上语言文件由 Province Neo 通过 `ModList` + `IModFile.findResource(...)` 读取，不再依赖各模组自己的类加载器。
- `neoforge.mods.toml` 里显式写了 `modLoader="javafml"` 与 `loaderVersion="[4,)"`，fancymodloader 4.x 要求如此。

**文件：** ProvinceTranslationNeo-0.2.4.0.jar
