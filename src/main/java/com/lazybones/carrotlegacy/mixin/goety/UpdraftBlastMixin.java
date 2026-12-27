package com.lazybones.carrotlegacy.mixin.goety;

import com.Polarice3.Goety.common.entities.util.UpdraftBlast;
import com.lazybones.carrotlegacy.init.ModAttributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/**
 * 上升气流聚晶（UpdraftSpell）召唤的风团 UpdraftBlast 卷击伤害按乙·聚晶效果强化倍率放大。
 * 出口在重写的 {@code tick(m_8119_)} 内遍历 AABB 实体；owner 经实体自带 {@code getOwner()} 解析，
 * hurt 接收器 LivingEntity。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.entities.util.UpdraftBlast")
public abstract class UpdraftBlastMixin {

    private static final Logger LOGGER = LoggerFactory.getLogger("CarrotLegacy Mixin");
    private static int hitCount = 0;

    @ModifyArg(
            method = "tick",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"
            ),
            index = 1
    )
    private float carrotlegacy$boostSpellPower(float damage) {
        UpdraftBlast self = (UpdraftBlast) (Object) this;
        LivingEntity owner = self.getOwner();
        String ownerType = owner == null ? "null" : owner.getClass().getName();
        boolean isPlayer = owner instanceof Player;
        if (hitCount < 5) {
            hitCount++;
            LOGGER.info("[carrotlegacy] UpdraftBlast hurt baseDamage={} owner={} isPlayer={}", damage, ownerType, isPlayer);
        }
        if (isPlayer) {
            Player player = (Player) owner;
            double power = player.getAttributeValue(ModAttributes.GOETY_SPELL_POWER.get());
            if (hitCount <= 5) {
                LOGGER.info("[carrotlegacy] UpdraftBlast boost player={} power={} boosted={}",
                        player.getName().getString(), power, (float) (damage * power));
            }
            return (float) (damage * power);
        }
        return damage;
    }
}
