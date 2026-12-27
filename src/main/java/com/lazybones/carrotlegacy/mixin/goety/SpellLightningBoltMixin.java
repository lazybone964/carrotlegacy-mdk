package com.lazybones.carrotlegacy.mixin.goety;

import com.Polarice3.Goety.common.entities.projectiles.SpellLightningBolt;
import com.lazybones.carrotlegacy.init.ModAttributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 闪电光束（SpellLightningBolt）命中伤害按乙·聚晶效果强化倍率放大。
 * 出口在重写的 tick 内遍历 AABB 实体；owner 取实体自带的 {@code getOwner()}，
 * 伤害值来自 {@code getTrueDamage()}。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.entities.projectiles.SpellLightningBolt")
public abstract class SpellLightningBoltMixin {

    private static final Logger LOGGER = LoggerFactory.getLogger("CarrotLegacy Mixin");
    private static int hitCount = 0;
    private static int diagCount = 0;

    @Inject(method = "tick", at = @At("HEAD"))
    private void carrotlegacy$diagTick(CallbackInfo ci) {
        SpellLightningBolt self = (SpellLightningBolt) (Object) this;
        LivingEntity owner = self.getOwner();
        if (diagCount < 10) {
            diagCount++;
            LOGGER.info("[carrotlegacy] SpellLightningBolt tick HEAD owner={} isPlayer={} alive={}",
                    owner == null ? "null" : owner.getClass().getName(),
                    owner instanceof Player,
                    self.isAlive());
        }
    }

    @ModifyArg(
            method = "tick",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"
            ),
            index = 1
    )
    private float carrotlegacy$boostSpellPower(float damage) {
        SpellLightningBolt self = (SpellLightningBolt) (Object) this;
        LivingEntity owner = self.getOwner();
        boolean isPlayer = owner instanceof Player;
        if (hitCount < 5) {
            hitCount++;
            LOGGER.info("[carrotlegacy] SpellLightningBolt hurt baseDamage={} owner={} isPlayer={}",
                    damage, owner == null ? "null" : owner.getClass().getName(), isPlayer);
        }
        if (isPlayer) {
            Player player = (Player) owner;
            double power = player.getAttributeValue(ModAttributes.GOETY_SPELL_POWER.get());
            float boosted = (float) (damage * power);
            if (hitCount <= 5) {
                LOGGER.info("[carrotlegacy] SpellLightningBolt boost player={} power={} base={} boosted={}",
                        player.getName().getString(), power, damage, boosted);
            }
            return boosted;
        }
        return damage;
    }
}
