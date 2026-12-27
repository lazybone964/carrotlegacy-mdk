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
 * 黏泞聚晶（SlimeServant，史莱姆系仆从）近战伤害按主人身上的自建仆从伤害倍率
 * {@link ModAttributes#GOETY_SERVANT_POWER} 放大。
 * <p>
 * 该仆从覆写了标准攻击流程，由实体自身 {@code dealDamage(LivingEntity)} 内联调用
 * {@code target.hurt}。this 即仆从本体，按 {@code Owned.getTrueOwner()} 回溯；
 * 回溯不到玩家不乘倍率。同族 CryptSlimeServant / MagmaCubeServant /
 * TropicalSlimeServant 继承本类出口。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.entities.ally.SlimeServant")
public abstract class SlimeServantDealDamageMixin {

    private static final Logger LOGGER = LoggerFactory.getLogger("CarrotLegacy Mixin");
    private static int hitCount = 0;

    @ModifyArg(
            method = "dealDamage",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"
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
                LOGGER.info("[carrotlegacy] SlimeServantDealDamage hurt player={} baseDamage={} power={} boosted={}",
                        player.getName().getString(), damage, power, (float) (damage * power));
            }
            return (float) (damage * power);
        }
        return damage;
    }
}
