package com.lazybones.carrotlegacy.mixin.goety;

import com.Polarice3.Goety.common.magic.spells.storm.BoltingSpell.BoltingDashTask;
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
 * 冲刺冲刺任务（BoltingDashTask，冲刺聚晶）碰撞伤害按乙·聚晶效果强化倍率放大。
 * 出口在 {@code tickTask()} 内；owner 由任务自带 {@code ownerUUID + level} 经
 * {@code level.getEntity(UUID)} 解析，解析不到或非 LivingEntity 则原样返回。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.magic.spells.storm.BoltingSpell$BoltingDashTask")
public abstract class BoltingDashTaskMixin {

    private static final Logger LOGGER = LoggerFactory.getLogger("CarrotLegacy Mixin");
    private static int hitCount = 0;

    @ModifyArg(
            method = "tickTask",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"
            ),
            index = 1
    )
    private float carrotlegacy$boostSpellPower(float damage) {
        BoltingDashTask self = (BoltingDashTask) (Object) this;
        LivingEntity owner = null;
        Entity ownerEntity = self.level.getEntity(self.owner);
        if (ownerEntity instanceof LivingEntity) {
            owner = (LivingEntity) ownerEntity;
        }
        String ownerType = owner == null ? "null" : owner.getClass().getName();
        boolean isPlayer = owner instanceof Player;
        if (hitCount < 5) {
            hitCount++;
            LOGGER.info("[carrotlegacy] BoltingDashTask hurt baseDamage={} owner={} isPlayer={}", damage, ownerType, isPlayer);
        }
        if (isPlayer) {
            Player player = (Player) owner;
            double power = player.getAttributeValue(ModAttributes.GOETY_SPELL_POWER.get());
            if (hitCount <= 5) {
                LOGGER.info("[carrotlegacy] BoltingDashTask boost player={} power={} boosted={}",
                        player.getName().getString(), power, (float) (damage * power));
            }
            return (float) (damage * power);
        }
        return damage;
    }
}
