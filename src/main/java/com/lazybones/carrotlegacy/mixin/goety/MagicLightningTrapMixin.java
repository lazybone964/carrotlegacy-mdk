package com.lazybones.carrotlegacy.mixin.goety;

import com.Polarice3.Goety.common.entities.util.AbstractTrap;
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
 * 雷暴陷阱（MagicLightningTrap，雷暴聚晶）区域命中伤害按乙·聚晶效果强化倍率放大。
 * 出口为 goety 自有方法 {@code damageEntities()}；owner 经 AbstractTrap 实现的
 * {@code OwnableEntity.getOwner()}（生产 m_269323_）解析。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.entities.util.MagicLightningTrap")
public abstract class MagicLightningTrapMixin {

    private static final Logger LOGGER = LoggerFactory.getLogger("CarrotLegacy Mixin");
    private static int hitCount = 0;

    @ModifyArg(
            method = "damageEntities",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"
            ),
            index = 1
    )
    private float carrotlegacy$boostSpellPower(float damage) {
        AbstractTrap self = (AbstractTrap) (Object) this;
        LivingEntity owner = self.getOwner();
        String ownerType = owner == null ? "null" : owner.getClass().getName();
        boolean isPlayer = owner instanceof Player;
        if (hitCount < 5) {
            hitCount++;
            LOGGER.info("[carrotlegacy] MagicLightningTrap hurt baseDamage={} owner={} isPlayer={}", damage, ownerType, isPlayer);
        }
        if (isPlayer) {
            Player player = (Player) owner;
            double power = player.getAttributeValue(ModAttributes.GOETY_SPELL_POWER.get());
            if (hitCount <= 5) {
                LOGGER.info("[carrotlegacy] MagicLightningTrap boost player={} power={} boosted={}",
                        player.getName().getString(), power, (float) (damage * power));
            }
            return (float) (damage * power);
        }
        return damage;
    }
}
