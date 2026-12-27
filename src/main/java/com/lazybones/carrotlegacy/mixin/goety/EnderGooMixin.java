package com.lazybones.carrotlegacy.mixin.goety;

import com.lazybones.carrotlegacy.compat.goety.GoetyOwnerResolver;
import com.lazybones.carrotlegacy.init.ModAttributes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/**
 * 末影黏液（EnderGoo，爆破聚晶仆从）命中伤害按来源分流放大：
 * 玩家直接施法乘乙·聚晶效果强化 {@link ModAttributes#GOETY_SPELL_POWER}；
 * 仆从发射回溯主人后乘仆从伤害倍率 {@link ModAttributes#GOETY_SERVANT_POWER}。
 * 出口在 {@code onHitEntity(m_5790_)}，方法内两处 hurt 同值分支，统一乘倍率。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.entities.projectiles.EnderGoo")
public abstract class EnderGooMixin {

    private static final Logger LOGGER = LoggerFactory.getLogger("CarrotLegacy Mixin");
    private static int hitCount = 0;

    @ModifyArg(
            method = "onHitEntity",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/Entity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"
            ),
            index = 1
    )
    private float carrotlegacy$boostServantPower(float damage) {
        Projectile self = (Projectile) (Object) this;
        Entity raw = self.getOwner();
        LivingEntity owner = GoetyOwnerResolver.resolvePlayer(raw);
        if (owner instanceof Player player) {
            boolean fromServant = GoetyOwnerResolver.isServant(raw);
            var attr = fromServant ? ModAttributes.GOETY_SERVANT_POWER : ModAttributes.GOETY_SPELL_POWER;
            double power = player.getAttributeValue(attr.get());
            if (hitCount < 5) {
                hitCount++;
                LOGGER.info("[carrotlegacy] EnderGoo hit player={} servant={} baseDamage={} power={} boosted={}",
                        player.getName().getString(), fromServant, damage, power, (float) (damage * power));
            }
            return (float) (damage * power);
        }
        return damage;
    }
}
