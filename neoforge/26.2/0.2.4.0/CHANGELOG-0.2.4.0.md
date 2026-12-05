0.2.4.0 — first NeoForge release

**New**

- **Six interface languages for Province Neo**: Traditional Chinese, French, Russian, Spanish, Japanese and Korean.
- **One jar, no configuration.** Drop it in `mods` next to Province Neo. It is still a pure resource pack — the only code in it is an empty `@Mod` class, because NeoForge's `javafml` loader will not take a mod that has no entry point.
- **"Follow the system" works here too.** Province Neo asks `ModList` whether `province_translation_neo` is loaded; with the pack installed the language row gains a follow-the-system entry.

**Notes**

- Requires Province Neo 0.2.4 or newer (`province_neo [0.2.4,)`).
- This jar targets Minecraft 26.2 / NeoForge 26.2.0.95 and lives in its own Gradle project. The Fabric pack is still one file for every version; this one is not, because NeoForge pins the loader.
- Language files are read by Province Neo through `ModList` + `IModFile.getContents()`, so each mod's own class loader no longer matters.

**Files:** ProvinceTranslationNeo-0.2.4.0.jar

---

0.2.4.0 —— 作为 Province Translation 的第一个 NeoForge 版本

**新增**

- **为 Province Neo 提供六种界面语言**：繁体中文、法语、俄语、西班牙语、日语、韩语。
- **一个 jar，不用配置**。和 Province Neo 一起丢进 `mods` 就行。它仍然是纯资源包——里面唯一的代码是一个空的 `@Mod` 类，因为 NeoForge 的 `javafml` 不认没有入口点的模组。
- **「跟随系统」同样可用**。Province Neo 通过 `ModList` 判断 `province_translation_neo` 在不在；装了这个包，语言栏就多出「跟随系统」一项。

**说明**

- 需要 Province Neo 0.2.4 或更高版本（`province_neo [0.2.4,)`）。
- 这只 jar 面向 Minecraft 26.2 / NeoForge 26.2.0.95，有自己的 Gradle 工程。Fabric 那边一个文件通吃所有版本，这边不行，因为 NeoForge 把加载器版本钉死了。
- 语言文件由 Province Neo 通过 `ModList` + `IModFile.getContents()` 读取，不再依赖各模组自己的类加载器。

**文件：** ProvinceTranslationNeo-0.2.4.0.jar
