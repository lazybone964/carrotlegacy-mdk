package com.lazybones.carrotlegacy.util;

import com.electronwill.nightconfig.core.file.CommentedFileConfig;
import com.electronwill.nightconfig.toml.TomlFormat;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraftforge.fml.loading.FMLPaths;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

/**
 * 胡萝卜永久属性加成数值的配置文件（TOML）。
 * <p>
 * 文件路径：{@code config/carrotlegacy-bonuses.toml}
 * <p>
 * 每一项形如 {@code 修饰符名称 = 数值}，键名即 {@link AttributeModifier#getName()}；
 * 配置文件中不存在的键会自动补上默认值。修改数值后可用 {@code /carrotlegacy reload} 热重载（需 OP）。
 */
public final class CarrotConfig {

    private static final Path FILE = FMLPaths.CONFIGDIR.get().resolve("carrotlegacy-bonuses.toml");

    private static CommentedFileConfig config;

    private CarrotConfig() {
    }

    private static CommentedFileConfig config() {
        if (config == null) {
            config = CommentedFileConfig.builder(FILE, TomlFormat.instance())
                    .preserveInsertionOrder()
                    .build();
            if (Files.exists(FILE)) {
                config.load();
            }
        }
        return config;
    }

    /** 读取某个修饰符的数值，配置文件中没有则返回默认值 */
    public static double value(String key, double defaultValue) {
        Object raw = config().get(key);
        if (raw instanceof Number number) {
            return number.doubleValue();
        }
        return defaultValue;
    }

    /** 构造属性修饰符，数值取自配置文件 */
    public static AttributeModifier mod(UUID id, String name, double defaultValue, AttributeModifier.Operation operation) {
        return new AttributeModifier(id, name, value(name, defaultValue), operation);
    }

    /** 记录一个修饰符：缺失时写入默认值，并标注中文注释（胡萝卜名 + 属性名） */
    public static void put(String carrotName, String attributeName, AttributeModifier modifier) {
        String key = modifier.getName();
        CommentedFileConfig cfg = config();
        if (!cfg.contains(key)) {
            cfg.set(key, modifier.getAmount());
        } else if (isResistLabel(attributeName)) {
            // 减伤类属性已统一为「减免比例」语义，旧配置里的负值（旧写法）转成正数写回
            Object raw = cfg.get(key);
            if (raw instanceof Number number && number.doubleValue() < 0.0D) {
                cfg.set(key, Math.abs(number.doubleValue()));
            }
        }
        cfg.setComment(key, carrotName + "：" + attributeName);
    }

    private static boolean isResistLabel(String attributeName) {
        return attributeName != null && (attributeName.contains("减免") || attributeName.contains("抗性"));
    }

    /** 补一个独立配置项（不属于胡萝卜属性表） */
    public static void putIfMissing(String key, double defaultValue, String comment) {
        CommentedFileConfig cfg = config();
        if (!cfg.contains(key)) {
            cfg.set(key, defaultValue);
        }
        cfg.setComment(key, comment);
    }

    /** 保存到磁盘 */
    public static void save() {
        config().save();
    }

    /** 从磁盘重新读取 */
    public static void reload() {
        config().load();
    }

    public static Path file() {
        return FILE;
    }
}
