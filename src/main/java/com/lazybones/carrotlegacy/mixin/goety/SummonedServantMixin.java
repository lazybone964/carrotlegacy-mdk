package com.lazybones.carrotlegacy.mixin.goety;

import com.Polarice3.Goety.common.entities.neutral.Owned;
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
 * goety 常驻仆从（继承 {@code Summoned} 的绝大多数仆从：骷髅、僵尸、幽魂、小鬼、傀儡、末影小类等）
 * 近战伤害，按主人身上的自建仆从伤害倍率 {@link ModAttributes#GOETY_SERVANT_POWER} 放大。
 * <p>
 * 出口：{@code Summoned.doHurtTarget(float, Entity)} 内对目标调用
 * {@code target.hurt(servantAttack, damage)}。{@code Summoned} 覆写了 {@code doHurtTarget}，
 * 基类 {@link OwnedServantMixin} 织入不到本类，故单独挂。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.entities.ally.Summoned")
public abstract class SummonedServantMixin {

    private static final Logger LOGGER = LoggerFactory.getLogger("CarrotLegacy Mixin");
    private static int hitCount = 0;

    @ModifyArg(
            method = "doHurtTarget",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/Entity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"
            ),
            index = 1
    )
    private float carrotlegacy$boostServantPower(float damage) {
        Owned self = (Owned) (Object) this;
        LivingEntity owner = self.getTrueOwner();
        if (owner instanceof Player player) {
            double power = player.getAttributeValue(ModAttributes.GOETY_SERVANT_POWER.get());
            if (hitCount < 5) {
                hitCount++;
                LOGGER.info("[carrotlegacy] SummonedServant hurt player={} baseDamage={} power={} boosted={}",
                        player.getName().getString(), damage, power, (float) (damage * power));
            }
            return (float) (damage * power);
        }
        return damage;
    }
}
