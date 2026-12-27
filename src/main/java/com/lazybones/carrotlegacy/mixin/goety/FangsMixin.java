package com.lazybones.carrotlegacy.mixin.goety;

import com.Polarice3.Goety.common.entities.projectiles.Fangs;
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
 * 撕咬聚晶（Fangs，灾厄学派）獠牙穿刺伤害按乙·聚晶效果强化倍率放大。
 * 出口在 {@code dealDamageTo(LivingEntity)}，多处 hurt 同值分支，统一乘倍率；
 * owner 走 {@link Fangs#getOwner()}。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.entities.projectiles.Fangs")
public abstract class FangsMixin {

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
        Fangs self = (Fangs) (Object) this;
        LivingEntity owner = self.getOwner();
        if (owner instanceof Player player) {
            double power = player.getAttributeValue(ModAttributes.GOETY_SPELL_POWER.get());
            if (hitCount < 5) {
                hitCount++;
                LOGGER.info("[carrotlegacy] Fangs hit player={} baseDamage={} power={} boosted={}",
                        player.getName().getString(), damage, power, (float) (damage * power));
            }
            return (float) (damage * power);
        }
        return damage;
    }
}
