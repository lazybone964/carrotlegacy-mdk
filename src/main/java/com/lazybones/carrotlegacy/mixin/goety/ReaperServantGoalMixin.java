package com.lazybones.carrotlegacy.mixin.goety;

import com.Polarice3.Goety.common.entities.neutral.AbstractReaper;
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
 * 收割聚晶（AbstractReaper，收割系仆从）近战伤害按主人身上的自建仆从伤害倍率
 * {@link ModAttributes#GOETY_SERVANT_POWER} 放大。
 * <p>
 * 该仆从没有走 {@code Owned.doHurtTarget} 标准出口，而是由近战 Goal
 * {@code AbstractReaper$MeleeGoal#attackMobs} 内联调用 {@code target.hurt}。
 * 主人由 Goal 持有的私有字段 {@code reaper} 回溯；回溯不到玩家（自然生成、boss AI
 * 召唤等）不乘倍率。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.entities.neutral.AbstractReaper$MeleeGoal")
public abstract class ReaperServantGoalMixin {

    private static final Logger LOGGER = LoggerFactory.getLogger("CarrotLegacy Mixin");
    private static int hitCount = 0;

    @Shadow
    private AbstractReaper reaper;

    @ModifyArg(
            method = "attackMobs",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"
            ),
            index = 1
    )
    private float carrotlegacy$boostServantPower(float damage) {
        LivingEntity owner = reaper.getTrueOwner();
        if (owner instanceof Player player) {
            double power = player.getAttributeValue(ModAttributes.GOETY_SERVANT_POWER.get());
            if (hitCount < 5) {
                hitCount++;
                LOGGER.info("[carrotlegacy] ReaperServantGoal hurt player={} baseDamage={} power={} boosted={}",
                        player.getName().getString(), damage, power, (float) (damage * power));
            }
            return (float) (damage * power);
        }
        return damage;
    }
}
