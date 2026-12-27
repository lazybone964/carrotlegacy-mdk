package com.lazybones.carrotlegacy.mixin.goety;

import com.Polarice3.Goety.common.entities.projectiles.AcidPool;
import com.lazybones.carrotlegacy.compat.goety.GoetyOwnerResolver;
import com.lazybones.carrotlegacy.init.ModAttributes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/**
 * 酸池（AcidPool，骇人聚晶仆从）陷阱伤害按来源分流放大：
 * 玩家直接施法乘乙·聚晶效果强化 {@link ModAttributes#GOETY_SPELL_POWER}；
 * 仆从召唤回溯主人后乘仆从伤害倍率 {@link ModAttributes#GOETY_SERVANT_POWER}。
 * 出口在 {@code poolTick()}，方法内两处 hurt（酸蚀源 + 通用源），统一乘倍率。
 * 陷阱 owner 存的是召唤它的仆从实体（Summoned 链），经 resolver 回溯到主人。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.entities.projectiles.AcidPool")
public abstract class AcidPoolMixin {

    private static final Logger LOGGER = LoggerFactory.getLogger("CarrotLegacy Mixin");
    private static int hitCount = 0;

    @ModifyArg(
            method = "poolTick",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"
            ),
            index = 1
    )
    private float carrotlegacy$boostServantPower(float damage) {
        AcidPool self = (AcidPool) (Object) this;
        Entity raw = self.getOwner();
        LivingEntity owner = GoetyOwnerResolver.resolvePlayer(raw);
        String rawType = raw == null ? "null" : raw.getClass().getName();
        boolean fromServant = GoetyOwnerResolver.isServant(raw);
        String resolvedType = owner == null ? "null" : owner.getClass().getName();
        if (hitCount < 5) {
            hitCount++;
            LOGGER.info("[carrotlegacy] AcidPool hurt baseDamage={} raw={} servant={} resolved={}", damage, rawType, fromServant, resolvedType);
        }
        if (owner instanceof Player player) {
            var attr = fromServant ? ModAttributes.GOETY_SERVANT_POWER : ModAttributes.GOETY_SPELL_POWER;
            double power = player.getAttributeValue(attr.get());
            if (hitCount <= 5) {
                LOGGER.info("[carrotlegacy] AcidPool boost player={} power={} boosted={}",
                        player.getName().getString(), power, (float) (damage * power));
            }
            return (float) (damage * power);
        }
        return damage;
    }
}
