package com.lazybones.carrotlegacy.mixin;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixins;
import org.spongepowered.asm.mixin.connect.IMixinConnector;

/**
 * Forge 1.20.1 的 Mixin 注册入口。
 * <p>
 * Forge 不像 NeoForge 那样从 mods.toml 读取 {@code [[mixins]]} 段；它通过 jar 清单
 * （MANIFEST.MF）里的 {@code MixinConnector} 条目定位到本类，实例化后调用 {@link #connect()}，
 * 再由 {@link Mixins#addConfigurations(String...)} 把我们的 mixin 配置加入引导。
 * <p>
 * 软依赖判断仍由 {@link GoetyMixinConfigPlugin#shouldApplyMixin} 在配置加载阶段完成：
 * 未安装 goety 时整组 goety Mixin 全部跳过。
 */
public class CarrotLegacyMixinConnector implements IMixinConnector {

    private static final Logger LOGGER = LoggerFactory.getLogger("CarrotLegacy Mixin");

    public static final String MIXIN_CONFIG = "carrotlegacy.mixins.json";

    @Override
    public void connect() {
        LOGGER.info("[carrotlegacy] MixinConnector.connect() adding {}", MIXIN_CONFIG);
        Mixins.addConfigurations(MIXIN_CONFIG);
    }
}
