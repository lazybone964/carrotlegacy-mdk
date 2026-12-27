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
 * 水鞭聚晶（GulfTentacleSpell）召唤的触手 GulfTentacle 刺击伤害按乙·聚晶效果强化倍率放大。
 * 触手由法杖法术临时召唤、owner 经 {@code Owned.getTrueOwner()} 解析，
 * 出口为 goety 自有方法 {@code damageEntities(Set<LivingEntity>)}，hurt 接收器 LivingEntity。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.entities.neutral.GulfTentacle")
public abstract class GulfTentacleMixin {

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
        Owned self = (Owned) (Object) this;
        LivingEntity owner = self.getTrueOwner();
        String ownerType = owner == null ? "null" : owner.getClass().getName();
        boolean isPlayer = owner instanceof Player;
        if (hitCount < 5) {
            hitCount++;
            LOGGER.info("[carrotlegacy] GulfTentacle hurt baseDamage={} owner={} isPlayer={}", damage, ownerType, isPlayer);
        }
        if (isPlayer) {
            Player player = (Player) owner;
            double power = player.getAttributeValue(ModAttributes.GOETY_SPELL_POWER.get());
            if (hitCount <= 5) {
                LOGGER.info("[carrotlegacy] GulfTentacle boost player={} power={} boosted={}",
                        player.getName().getString(), power, (float) (damage * power));
            }
            return (float) (damage * power);
        }
        return damage;
    }
}
