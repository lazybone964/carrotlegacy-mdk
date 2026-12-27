package com.lazybones.carrotlegacy.mixin.goety;

import com.Polarice3.Goety.common.entities.projectiles.GroundProjectile;
import com.lazybones.carrotlegacy.compat.goety.GoetyOwnerResolver;
import com.lazybones.carrotlegacy.init.ModAttributes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/**
 * 幽灵火聚晶（IceBouquet，死灵学派）地面冰花穿刺伤害倍率分流。
 * 出口在私有方法 {@code dealDamageTo(LivingEntity)}，两处 hurt 同值分支，统一乘倍率。
 * owner 走 {@link GroundProjectile#getOwner()}：玩家直接施法乘乙·聚晶强化；仆从发射回溯主人后乘仆从倍率。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.entities.projectiles.IceBouquet")
public abstract class IceBouquetMixin {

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
        GroundProjectile self = (GroundProjectile) (Object) this;
        Entity raw = self.getOwner();
        LivingEntity owner = GoetyOwnerResolver.resolvePlayer(raw);
        if (owner instanceof Player player) {
            boolean fromServant = GoetyOwnerResolver.isServant(raw);
            var attr = fromServant ? ModAttributes.GOETY_SERVANT_POWER : ModAttributes.GOETY_SPELL_POWER;
            double power = player.getAttributeValue(attr.get());
            if (hitCount < 5) {
                hitCount++;
                LOGGER.info("[carrotlegacy] IceBouquet hit player={} servant={} baseDamage={} power={} boosted={}",
                        player.getName().getString(), fromServant, damage, power, (float) (damage * power));
            }
            return (float) (damage * power);
        }
        return damage;
    }
}
