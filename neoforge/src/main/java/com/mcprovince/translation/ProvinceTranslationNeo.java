package com.mcprovince.translation;

import net.neoforged.fml.common.Mod;

/**
 * 翻译包的入口壳。
 *
 * <p>NeoForge 的 {@code javafml} 只认带 {@code @Mod} 注解的类，纯资源包也必须有一个，
 * 否则 jar 会被当成「没有任何模组」的垃圾文件跳过。这个类不注册任何东西，
 * 语言文件由 Province Neo 的 {@code Lang} 通过 {@code ModResources} 直接读取。
 */
@Mod(ProvinceTranslationNeo.MOD_ID)
public final class ProvinceTranslationNeo {
    public static final String MOD_ID = "province_translation_neo";

    public ProvinceTranslationNeo() {
    }
}
