0.2.4.0 — Province Translation Neo, one jar for both NeoForge lines

**New**

- **Six interface languages for Province Neo**: Traditional Chinese, French, Russian, Spanish, Japanese and Korean.
- **One jar, both NeoForge lines.** The same file works on 1.21.1 (NeoForge 21.1.268) and 26.2 (NeoForge 26.2.0.95) — there is no per-version code in it to fork.

**Changed**

- **Compiled to Java 21** (class file 65) instead of 25. Java 21 loads 65, Java 25 loads 65 too; the reverse is not true, so this is what lets one file serve both lines.
- **`neoforge.mods.toml` now declares `modLoader="javafml"` and `loaderVersion="[4,)"`.** fancymodloader 4.x (1.21.1) has no defaults, and 11.x (26.2) satisfies the same range.
- **Merged the 1.21.1 and 26.2 projects** into `neoforge/`; the old `neoforge/26.2/` and `neoforge/1.21.1/` layouts are gone.

**Notes**

- Requires Province Neo 0.2.4 or newer (`province_neo`), on either NeoForge line.
- Without the pack, Province Neo offers Simplified Chinese and English only.
- Do not install it together with the Fabric pack: that one is `province-translation`, a different mod id.

**Files:** ProvinceTranslationNeo-0.2.4.0.jar

---

0.2.4.0 —— Province Translation Neo，一只 jar 通吃两条 NeoForge 线

**新增**

- **为 Province Neo 提供六种界面语言**：繁体中文、法语、俄语、西班牙语、日语、韩语。
- **一只 jar，两条 NeoForge 线通用**。同一个文件在 1.21.1（NeoForge 21.1.268）和 26.2（NeoForge 26.2.0.95）上都能用——里面没有需要按版本分叉的代码。

**变更**

- **编译目标改成 Java 21**（class 65），不再是 25。Java 21 能加载 65，Java 25 也能加载 65；反过来不行，这正是「一只文件通吃两条线」的前提。
- **`neoforge.mods.toml` 现在显式写 `modLoader="javafml"` 与 `loaderVersion="[4,)"`**。fancymodloader 4.x（1.21.1）没有默认值，11.x（26.2）也落在同一个范围里。
- **把 1.21.1 与 26.2 两个工程合并到 `neoforge/` 根**；原来的 `neoforge/26.2/`、`neoforge/1.21.1/` 两级目录撤掉了。

**说明**

- 需要 Province Neo 0.2.4 或更高版本（`province_neo`），两条 NeoForge 线都行。
- 不装这个包时，Province Neo 只提供简体中文和英文。
- 别和 Fabric 的翻译包一起装：那个是 `province-translation`，另一个 mod id。

**文件：** ProvinceTranslationNeo-0.2.4.0.jar
