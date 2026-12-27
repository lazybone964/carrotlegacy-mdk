package com.lazybones.carrotlegacy.mixin.goety;

import com.lazybones.carrotlegacy.init.ModAttributes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/**
 * 起泡泡泡（BouncyBubble，起泡聚晶）命中伤害按乙·聚晶效果强化倍率放大。
 * 出口在命中回调 onHit（m_6532_）内，owner 走 {@link Projectile#getOwner()}。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.entities.projectiles.BouncyBubble")
public abstract class BouncyBubbleMixin {

    private static final Logger LOGGER = LoggerFactory.getLogger("CarrotLegacy Mixin");
    private static int hitCount = 0;

    @ModifyArg(
            method = "m_6532_",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/Entity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"
            ),
            index = 1
    )
    private float carrotlegacy$boostSpellPower(float damage) {
        Projectile self = (Projectile) (Object) this;
        Entity owner = self.getOwner();
        if (owner instanceof Player player) {
            double power = player.getAttributeValue(ModAttributes.GOETY_SPELL_POWER.get());
            if (hitCount < 5) {
                hitCount++;
                LOGGER.info("[carrotlegacy] BouncyBubble hit player={} baseDamage={} power={} boosted={}",
                        player.getName().getString(), damage, power, (float) (damage * power));
            }
            return (float) (damage * power);
        }
        return damage;
    }
}
