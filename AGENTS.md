# Province Translation — 工作约定

两个加载器线，一个语言包。游戏侧逻辑全在 [Province](https://github.com/KaibuchiShuuki/Province) 本体里，
改动前先读 `fabric/README.md` 的「How it works / Writing your own language pack」两节，那里写了 id、键名、回退规则。

## 目录

```
mc-province-translation/
├── AGENTS.md              本文件
├── README.md              仓库导航（中英）
├── RELEASE-BODY.md        GitHub Release 正文的源文件，Fabric 线
├── LICENSE                MIT
├── logo.png               300×300，README 与 Release 用
├── fabric/                Fabric 线：一个 jar 通吃 1.20.1–26.3
│   ├── README.md          原理、id、键名规则、构建
│   ├── build.gradle       纯 resources 打包，processResources 展开版本号
│   ├── gradle.properties  translation_version=0.2.4.0
│   ├── src/main/resources/
│   │   ├── fabric.mod.json
│   │   └── assets/mc-province/{icon.png, lang/6 份}
│   └── 0.2.4.0/           ProvinceTranslation-0.2.4.0.jar + changelog
└── neoforge/
    ├── 26.2/              NeoForge 线：钉在 Minecraft 26.2 / NeoForge 26.2.0.95
    └── 1.21.1/            NeoForge 线：钉在 Minecraft 1.21.1 / NeoForge 21.1.268
        两条线目录结构相同，下面以其中一条为例：
        ├── README.md
        ├── build.gradle   纯 java 插件，compileOnly 加载器 jar 只为 @Mod
        ├── gradle.properties  translation_version=0.2.4.0
        ├── src/main/java/com/mcprovince/translation/ProvinceTranslationNeo.java
        ├── src/main/resources/{META-INF/neoforge.mods.toml, assets/mc-province/…}
        └── 0.2.4.0/       ProvinceTranslationNeo-0.2.4.0.jar + changelog
```

## 硬规则

1. **两个 id，别搞混**。Fabric 版必须是 `province-translation`（本体用 `FabricLoader.isModLoaded` 判断它，
   换 id 会让「跟随系统」和设置里的 ? 按钮都不出现）。NeoForge 版必须是 `province_translation_neo`
   （NeoForge 的 ID 规则不接受连字符；本体用 `ModList.isLoaded` 查它）。
2. **不要放 `zh_cn.json` 或 `en_us.json`**。这两份在 Province 本体 jar 里，翻译包再放一份会和 classpath 抢同名资源，
   谁先被读到看加载顺序。
3. **键名照抄本体，一个不许改、只许缺**。缺的键本体回退英文，改名就等于那条永远显示英文。
4. 新语种要先在 Province 本体给 `Language` 加枚举项（`resolve()` 里也要给 base code 映射），
   否则语言选择框里没有它，翻译包写了也没入口。两条线各改一份本体。
5. **八份语言文件**（本体 2 + 这里 6）键数必须一致，当前 **293 键**；本体加键要同步补这里，漏了就是回退英文。
   NeoForge 版两条线各一份：`neoforge/{26.2,1.21.1}/src/main/resources/assets/mc-province/lang/`，内容应与 Fabric 版逐字节相同。
6. 写中文/日文/韩文文件只能用 `write` 工具或 Python 以 UTF-8 写出；
   **不要用 `Set-Content`**（默认 ANSI，会把非 ASCII 写成 GBK 乱码）。
7. **构建必须进到各自的工程目录**：
   ```powershell
   Push-Location D:\DSH\mc-province-translation\fabric
   .\gradlew.bat build --offline -q

   Push-Location D:\DSH\mc-province-translation\neoforge\26.2
   .\gradlew.bat build --console=plain --offline

   Push-Location D:\DSH\mc-province-translation\neoforge\1.21.1
   .\gradlew.bat build --console=plain --offline
   ```
   在仓库根调用会失败。
8. **版本号三段**：跟 Province 的 `0.2.4` 加自己的 `0`，即 `0.2.4.0`。
   jar 名分别是 `ProvinceTranslation-<版本>.jar` 与 `ProvinceTranslationNeo-<版本>.jar`。
9. **NeoForge 线不引入 NeoForge Gradle 插件**。这台机器连不上 `maven.neoforged.net`，
   唯一依赖是从已装好的游戏里取的加载器 jar，它只提供 `net.neoforged.fml.common.Mod`：
   26.2 用 `libraries\net\neoforged\fancymodloader\loader\11.0.16\loader-11.0.16.jar`，
   1.21.1 用 `libraries\net\neoforged\fancymodloader\loader\4.0.45\loader-4.0.45.jar`。换机器就改 `build.gradle` 里那条路径。
10. **NeoForge 版纯资源也得有 `@Mod` 类**：`javafml` 不认没有入口点的模组，`ModFileParser` 会直接报错。
    1.21.1 的 `neoforge.mods.toml` 还要显式写 `modLoader="javafml"` 与 `loaderVersion`（fancymodloader 4.x 没有默认值），toolchain 必须是 Java 21。
    那个类保持空壳，只放 `MOD_ID`。
11. **`neoforge.mods.toml` 的 `version` 是 `${version}` 占位**，由 `processResources` 的 `expand` 填。
    不要写成固定值，也不要把 expand 扩到 png 上（只 `filesMatching('META-INF/neoforge.mods.toml')`）。

## 发布流程

1. 改 `gradle.properties` 的 `translation_version`，进目录构建。
2. 产物复制到对应 `<版本>/`（Fabric：`fabric/0.2.4.0/`；NeoForge：`neoforge/26.2/0.2.4.0/`、`neoforge/1.21.1/0.2.4.0/`），
   同时更新那个目录里的 `CHANGELOG-<版本>.md`。
3. Fabric 线：`RELEASE-BODY.md` 改好，push 代码，再建/改 Release；NeoForge 线目前随本体一起发，正文里带一句即可。
4. 附件上传时文件名里的 `+` 要 URL 编码，否则会被当成空格。

## GitHub API 坑

- Release 正文中文变问号：发送时编码坏了，不是页面渲染问题。用 Python
  `json.dumps({"body": text}, ensure_ascii=False)` 写 UTF-8 文件，再
  `curl.exe -X PATCH -H "Content-Type: application/json; charset=utf-8" --data-binary "@body.json"`。
  `Invoke-RestMethod -Body` 传内联 JSON 会 400；pwsh 也不支持 bash 的 `<<<`。
- 正文里直接写纯文件名，GitHub 可能把 `ProvinceTranslation-0.2.4.0.jar` 这种路径渲染成链接；
  想让它安静地显示就套反引号。
- 图片要用绝对地址：`https://raw.githubusercontent.com/KaibuchiShuuki/Province-Translation/main/logo.png`。
  README 里相对路径能显示，Release 页面不行。
- 侧栏仓库排序按最近 push，改不了；想让它别老顶在最前面，就少往这个仓库 push。
