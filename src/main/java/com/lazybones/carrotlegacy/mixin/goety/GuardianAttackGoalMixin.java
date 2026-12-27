package com.lazybones.carrotlegacy.mixin.goety;

import com.Polarice3.Goety.common.entities.ally.GuardianServant;
import com.lazybones.carrotlegacy.init.ModAttributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/**
 * 守卫聚晶（GuardianServant，守卫系仆从）伤害按主人身上的自建仆从伤害倍率
 * {@link ModAttributes#GOETY_SERVANT_POWER} 放大。
 * <p>
 * 该仆从由攻击 Goal {@code GuardianServant$GuardianAttackGoal#tickTask} 内联结算两段伤害：
 * 一段魔法射线（DamageSources.m_269104_），一段近战仆从攻击（getServantAttack），
 * 两处都乘仆从倍率。主人由 Goal 持有的私有字段 {@code guardian} 回溯；
 * 回溯不到玩家不乘倍率。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.entities.ally.GuardianServant$GuardianAttackGoal")
public abstract class GuardianAttackGoalMixin {

    private static final Logger LOGGER = LoggerFactory.getLogger("CarrotLegacy Mixin");
    private static int hitCount = 0;

    @Shadow
    private GuardianServant guardian;

    @ModifyArg(
            method = "tickTask",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"
            ),
            index = 1
    )
    private float carrotlegacy$boostServantPower(float damage) {
        LivingEntity owner = guardian.getTrueOwner();
        if (owner instanceof Player player) {
            double power = player.getAttributeValue(ModAttributes.GOETY_SERVANT_POWER.get());
            if (hitCount < 5) {
                hitCount++;
                LOGGER.info("[carrotlegacy] GuardianAttackGoal hurt player={} baseDamage={} power={} boosted={}",
                        player.getName().getString(), damage, power, (float) (damage * power));
            }
            return (float) (damage * power);
        }
        return damage;
    }
}
