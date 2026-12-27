package com.lazybones.carrotlegacy.mixin.goety;

import com.Polarice3.Goety.common.entities.projectiles.MasterFangs;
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
 * 尖牙盛宴聚晶（MasterFangs，灾厄学派）大师獠牙伤害按乙·聚晶效果强化倍率放大。
 * 该类覆写了 {@code dealDamageTo(LivingEntity)}，基类 {@link FangsMixin} 不会传播到本类，
 * 故独立挂载；owner 继承 {@link MasterFangs#getOwner()}。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.entities.projectiles.MasterFangs")
public abstract class MasterFangsMixin {

    private static final Logger LOGGER = LoggerFactory.getLogger("CarrotLegacy Mixin");
    private static int hitCount = 0;

    @ModifyArg(
            method = "dealDamageTo",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"
            ),
            index = 1
    )
    private float carrotlegacy$boostSpellPower(float damage) {
        MasterFangs self = (MasterFangs) (Object) this;
        LivingEntity owner = self.getOwner();
        if (owner instanceof Player player) {
            double power = player.getAttributeValue(ModAttributes.GOETY_SPELL_POWER.get());
            if (hitCount < 5) {
                hitCount++;
                LOGGER.info("[carrotlegacy] MasterFangs hit player={} baseDamage={} power={} boosted={}",
                        player.getName().getString(), damage, power, (float) (damage * power));
            }
            return (float) (damage * power);
        }
        return damage;
    }
}
