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
 * 魔力剑聚晶（SwordProjectile，灾厄学派）飞剑命中伤害按乙·聚晶效果强化倍率放大。
 * 出口在 {@code onHitEntity(m_5790_)}，hurt 接收器为 {@link Entity}；owner 走 {@link Projectile#getOwner()}。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.entities.projectiles.SwordProjectile")
public abstract class SwordProjectileMixin {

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
        Entity owner = self.getOwner();
        if (owner instanceof Player player) {
            double power = player.getAttributeValue(ModAttributes.GOETY_SPELL_POWER.get());
            double magic = player.getAttributeValue(ModAttributes.GENERIC_MAGIC_DAMAGE_PERCENT.get());
            double boosted = damage * power * magic;
            if (hitCount < 5) {
                hitCount++;
                LOGGER.info("[carrotlegacy] SwordProjectile hit player={} baseDamage={} spellPower={} magic={} boosted={}",
                        player.getName().getString(), damage, power, magic, boosted);
            }
            return (float) boosted;
        }
        return damage;
    }
}
