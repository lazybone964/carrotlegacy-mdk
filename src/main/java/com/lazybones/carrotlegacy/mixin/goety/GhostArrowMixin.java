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
 * 幽魂箭（GhostArrow，骨质聚晶仆从）走原版 {@link AbstractArrow} 命中结算，未重写命中方法，
 * 故挂在原生 AbstractArrow 的命中 hurt 上，仅对 GhostArrow 生效，其余箭原样放行。
 * 来源分流：玩家直接施法乘乙·聚晶效果强化 {@link ModAttributes#GOETY_SPELL_POWER}；
 * 仆从发射回溯主人后乘仆从伤害倍率 {@link ModAttributes#GOETY_SERVANT_POWER}。
 */
@Pseudo
@Mixin(targets = "net.minecraft.world.entity.projectile.AbstractArrow")
public abstract class GhostArrowMixin {

    private static final Logger LOGGER = LoggerFactory.getLogger("CarrotLegacy Mixin");
    private static int hitCount = 0;
    private static final String GHOST_ARROW = "com.Polarice3.Goety.common.entities.projectiles.GhostArrow";

    @ModifyArg(
            method = "onHitEntity",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/Entity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"
            ),
            index = 1
    )
    private float carrotlegacy$boostServantPower(float damage) {
        Object self = this;
        if (!GHOST_ARROW.equals(self.getClass().getName())) {
            return damage;
        }
        Projectile arrow = (Projectile) self;
        Entity raw = arrow.getOwner();
        LivingEntity owner = GoetyOwnerResolver.resolvePlayer(raw);
        if (owner instanceof Player player) {
            boolean fromServant = GoetyOwnerResolver.isServant(raw);
            var attr = fromServant ? ModAttributes.GOETY_SERVANT_POWER : ModAttributes.GOETY_SPELL_POWER;
            double power = player.getAttributeValue(attr.get());
            if (hitCount < 5) {
                hitCount++;
                LOGGER.info("[carrotlegacy] GhostArrow hit player={} servant={} baseDamage={} power={} boosted={}",
                        player.getName().getString(), fromServant, damage, power, (float) (damage * power));
            }
            return (float) (damage * power);
        }
        return damage;
    }
}
