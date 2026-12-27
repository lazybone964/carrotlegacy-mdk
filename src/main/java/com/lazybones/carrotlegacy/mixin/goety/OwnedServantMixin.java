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
 * goety 常驻仆从（直接继承 {@link Owned} 的实体，如兽首、虫群、角蝇、蜘蛛卵、触手等）近战伤害，
 * 按主人身上的自建仆从伤害倍率 {@link ModAttributes#GOETY_SERVANT_POWER} 放大。
 * <p>
 * 出口：{@code Owned.doHurtTarget(float, Entity)} 内对目标调用
 * {@code target.hurt(summonAttack, damage)}。仆从 {@code getTrueOwner()} 回溯到玩家才乘倍率，
 * owner 不可解析为玩家（自然生成、boss AI 召唤等）不乘。
 * <p>
 * 注意：Mixin 不沿继承链传播。覆写了 {@code doHurtTarget} 的 {@code Summoned} 由
 * {@link SummonedServantMixin} 单独覆盖；本类只挂未覆写该方法的 Owned 子类。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.entities.neutral.Owned")
public abstract class OwnedServantMixin {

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
                LOGGER.info("[carrotlegacy] OwnedServant hurt player={} baseDamage={} power={} boosted={}",
                        player.getName().getString(), damage, power, (float) (damage * power));
            }
            return (float) (damage * power);
        }
        return damage;
    }
}
