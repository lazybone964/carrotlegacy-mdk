package com.lazybones.carrotlegacy.compat.goety;

import com.Polarice3.Goety.common.entities.neutral.Owned;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

/**
 * goety 投射物/仆从伤害出口的主人回溯工具。
 * <p>
 * 投射物构造时 owner 存的可能是玩家直接施法，也可能是仆从实体（Owned/Summoned 子类）。
 * 现有各投射物 Mixin 原先只认 {@code owner instanceof Player}；仆从发射的投射物 owner 是仆从，
 * 回溯不到玩家而漏乘倍率。这里统一补一层：owner 非玩家时，若是 goety {@link Owned} 仆从，
 * 再调 {@code getTrueOwner()} 回溯到真正的主人；解析不到返回 {@code null}。
 */
public final class GoetyOwnerResolver {

    private GoetyOwnerResolver() {
    }

    /**
     * 把伤害来源实体回溯到主人：玩家直接返回；仆从走 {@link Owned#getTrueOwner()}；其余返回 null。
     */
    public static LivingEntity resolvePlayer(Entity owner) {
        if (owner instanceof Player player) {
            return player;
        }
        if (owner instanceof Owned owned) {
            return owned.getTrueOwner();
        }
        return null;
    }

    /**
     * 原始发射者是否为 goety 仆从（{@link Owned} 子类）。
     * 用于区分法术流玩家直接施法（乘 SPELL_POWER）与仆从发射（回溯玩家后乘 SERVANT_POWER）。
     */
    public static boolean isServant(Entity owner) {
        return owner instanceof Owned;
    }
}
