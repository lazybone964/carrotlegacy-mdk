package com.lazybones.carrotlegacy.mixin;

import org.objectweb.asm.tree.ClassNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.Collections;
import java.util.List;
import java.util.Set;

/**
 * goety 联动 Mixin 的条件开关。
 * <p>
 * 业务代码里的 {@code if (isGoetyLoaded())} 判断拦不住 Mixin：Mixin 配置在 mod 启动最早期
 * 就被处理器扫描。这里在 {@link #shouldApplyMixin} 里直接判断 goety 是否加载，
 * 未安装 goety 时整组 goety Mixin 全部跳过、不注入，从而实现软依赖。
 * <p>
 * 判断方式：Mixin 插件运行早于 {@code CompatManager.init()}，且此时 {@code ModList} 往往
 * 尚未填充、{@code isLoaded} 返回 false，因此不能查 ModList。也不能 {@code Class.forName}
 * 探测——那会提前 defineClass，把 rs_integration 等其它 mod 注入该类/实体父类链的 Mixin
 * 挤到 "target loaded too early" 崩溃。这里照搬本环境 rs_integration 联动插件的做法：
 * 只通过 {@link ClassLoader#getResource} 检查类条目是否存在，不加载类。
 */
public class GoetyMixinConfigPlugin implements IMixinConfigPlugin {

    private static final Logger LOGGER = LoggerFactory.getLogger("CarrotLegacy Mixin");

    /** goety 纯工具类标记，继承 Object，不继承任何实体类。 */
    private static final String GOETY_MARKER_CLASS = "com.Polarice3.Goety.utils.SEHelper";

    @Override
    public void onLoad(String mixinPackage) {
        LOGGER.info("[carrotlegacy] goety mixin config onLoad, package={}", mixinPackage);
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        boolean present = classPresent(GOETY_MARKER_CLASS);
        LOGGER.info("[carrotlegacy] shouldApplyMixin target={} mixin={} goetyPresent={}",
                targetClassName, mixinClassName, present);
        return present;
    }

    /**
     * 只查类资源条目是否存在，{@code getResource} 不会 defineClass、不触发类加载。
     */
    private static boolean classPresent(String className) {
        String resource = className.replace('.', '/') + ".class";
        ClassLoader cl = GoetyMixinConfigPlugin.class.getClassLoader();
        return cl != null && cl.getResource(resource) != null;
    }

    @Override
    public void acceptTargets(Set<String> targets, Set<String> mixins) {
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClassNode, String mixinClassName, IMixinInfo mixinInfo) {
    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClassNode, String mixinClassName, IMixinInfo mixinInfo) {
    }

    @Override
    public List<String> getMixins() {
        return Collections.emptyList();
    }
}
