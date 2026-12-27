package com.lazybones.carrotlegacy.mixin.goety;

import com.lazybones.carrotlegacy.init.ModAttributes;
import com.lazybones.carrotlegacy.compat.goety.GoetyOwnerResolver;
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
 * 蒸汽导弹（SteamMissile，蒸腾聚晶）命中伤害按乙·聚晶效果强化倍率放大。
 * 出口在 {@code onHitEntity(m_5790_)}，两处 hurt 同值分支，统一乘倍率；
 * owner 走 {@link Projectile#getOwner()}。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.entities.projectiles.SteamMissile")
public abstract class SteamMissileMixin {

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
    private float carrotlegacy$boostSpellPower(float damage) {
        Projectile self = (Projectile) (Object) this;
        Entity raw = self.getOwner();
        LivingEntity owner = GoetyOwnerResolver.resolvePlayer(raw);
        if (owner instanceof Player player) {
            boolean fromServant = GoetyOwnerResolver.isServant(raw);
            var attr = fromServant ? ModAttributes.GOETY_SERVANT_POWER : ModAttributes.GOETY_SPELL_POWER;
            double power = player.getAttributeValue(attr.get());
            if (hitCount < 5) {
                hitCount++;
                LOGGER.info("[carrotlegacy] SteamMissile hit player={} servant={} baseDamage={} power={} boosted={}",
                        player.getName().getString(), fromServant, damage, power, (float) (damage * power));
            }
            return (float) (damage * power);
        }
        return damage;
    }
}
