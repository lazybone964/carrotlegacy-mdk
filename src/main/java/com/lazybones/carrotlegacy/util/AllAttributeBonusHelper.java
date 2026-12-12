package com.lazybones.carrotlegacy.util;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/**
 * 「全属性」类胡萝卜（生长 / 诸神黄昏）的公共工具。
 * <p>
 * 把同一个比例一次性加到玩家身上所有有意义的属性上：
 * <ul>
 *     <li>只处理 {@code minecraft} 与 {@code carrotlegacy} 两个命名空间，不误伤其它模组的自定义属性；</li>
 *     <li>排除原版里数值越大越吃亏的属性：重力、摔落伤害倍率、燃烧时长、体型；</li>
 *     <li>属性基础值为 0 的（各类减免、吸血、原版护甲/幸运/击退抗性等）用加法，其余用乘法倍率；</li>
 *     <li>玩家身上没有该属性实例时直接跳过（例如跳跃强度只有马才有）。</li>
 * </ul>
 */
public final class AllAttributeBonusHelper {

    /**
     * 需要排除的原版属性（按注册名判断）。
     * 这几个属性都是「数值越大越吃亏」的：重力、摔落伤害倍率、燃烧时长、体型。
     * 1.20.1 里它们大多还不存在（1.20.5 才加入），用名字判断可以同时兼容以后的版本。
     */
    private static final Set<String> EXCLUDED_PATHS = Set.of(
            "generic.gravity",
            "generic.fall_damage_multiplier",
            "generic.burning_time",
            "generic.scale");

    private AllAttributeBonusHelper() {
    }

    /** 参与「全属性」加成的属性清单（已排除负面属性与其它模组属性） */
    public static List<Attribute> candidates() {
        List<Attribute> list = new ArrayList<>();
        for (Attribute attr : ForgeRegistries.ATTRIBUTES.getValues()) {
            ResourceLocation key = ForgeRegistries.ATTRIBUTES.getKey(attr);
            if (key == null) {
                continue;
            }
            String namespace = key.getNamespace();
            if (!"minecraft".equals(namespace) && !"carrotlegacy".equals(namespace)) {
                continue;
            }
            if (EXCLUDED_PATHS.contains(key.getPath())) {
                continue;
            }
            list.add(attr);
        }
        return list;
    }

    /**
     * 先清掉该 UUID 上的旧加成，再按当前比例重新加一遍。
     * 生长胡萝卜重复食用时就是靠这个实现“覆盖”。
     *
     * @param ratio 加成比例，0.5 表示 +50%
     */
    public static void apply(Player player, UUID id, String modifierName, double ratio) {
        clear(player, id);
        if (ratio <= 0.0D) {
            return;
        }
        for (Attribute attr : candidates()) {
            AttributeInstance instance = player.getAttribute(attr);
            if (instance == null) {
                continue;
            }
            AttributeModifier.Operation operation = attr.getDefaultValue() == 0.0D
                    ? AttributeModifier.Operation.ADDITION
                    : AttributeModifier.Operation.MULTIPLY_BASE;
            instance.addTransientModifier(new AttributeModifier(id, modifierName, ratio, operation));
        }
    }

    /** 移除该 UUID 在所有属性上的加成 */
    public static void clear(Player player, UUID id) {
        for (Attribute attr : candidates()) {
            AttributeInstance instance = player.getAttribute(attr);
            if (instance != null) {
                instance.removeModifier(id);
            }
        }
    }
}