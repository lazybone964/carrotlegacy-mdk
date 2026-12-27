package com.lazybones.carrotlegacy.compat.goety;

import net.minecraft.world.entity.LivingEntity;

/**
 * 爆炸法术施法者载体。
 * 必须放在 Mixin 配置包（com.lazybones.carrotlegacy.mixin.goety）之外的普通类里：
 * Mixin 框架禁止目标类直接引用 mixin 包下的非 Mixin 类；同时静态字段不能写在 Mixin 类上（会被合并进目标类，非 private 校验拒绝）。
 */
public final class SpellExplosionCarrier {

    private SpellExplosionCarrier() {
    }

    public static final ThreadLocal<LivingEntity> CARRIER = new ThreadLocal<>();
}
