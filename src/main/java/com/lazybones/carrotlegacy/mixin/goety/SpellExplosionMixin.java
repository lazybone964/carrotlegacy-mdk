package com.lazybones.carrotlegacy.mixin.goety;

import com.lazybones.carrotlegacy.compat.goety.SpellExplosionCarrier;
import com.lazybones.carrotlegacy.init.ModAttributes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.damagesource.DamageSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * goety 爆炸类 {@code SpellExplosion} 的统一伤害出口：覆盖霜冻新星、炎爆等基于爆炸范围的法术。
 * 真正 hurt 在基类 {@code explodeHurt(Entity, DamageSource, double, double, double, double, float)} 内。
 * owner 从伤害源 {@link DamageSource#getEntity()} 兜底取（与构造爆炸时传入的来源实体一致），
 * 存入 {@link SpellExplosionCarrier#CARRIER} 供 boost 处理器读取；非玩家（仆从/敌人）原样返回。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.utils.SpellExplosion")
public abstract class SpellExplosionMixin {

    private static final Logger LOGGER = LoggerFactory.getLogger("CarrotLegacy Mixin");
    private static int hitCount = 0;

    @Inject(method = "explodeHurt", at = @At("HEAD"))
    private void carrotlegacy$captureSource(Entity target, DamageSource source, double x, double y, double z, double radius, float damage, CallbackInfo ci) {
        Entity sourceEntity = source.getEntity();
        if (sourceEntity instanceof LivingEntity living) {
            SpellExplosionCarrier.CARRIER.set(living);
        }
    }

    @Inject(method = "explodeHurt", at = @At("TAIL"))
    private void carrotlegacy$releaseSource(Entity target, DamageSource source, double x, double y, double z, double radius, float damage, CallbackInfo ci) {
        SpellExplosionCarrier.CARRIER.remove();
    }

    @ModifyArg(
            method = "explodeHurt",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/Entity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"
            ),
            index = 1
    )
    private float carrotlegacy$boostSpellPower(float damage) {
        LivingEntity owner = SpellExplosionCarrier.CARRIER.get();
        String ownerType = owner == null ? "null" : owner.getClass().getName();
        boolean isPlayer = owner instanceof Player;
        if (hitCount < 5) {
            hitCount++;
            LOGGER.info("[carrotlegacy] SpellExplosion hurt baseDamage={} owner={} isPlayer={}", damage, ownerType, isPlayer);
        }
        if (isPlayer) {
            Player player = (Player) owner;
            double power = player.getAttributeValue(ModAttributes.GOETY_SPELL_POWER.get());
            if (hitCount <= 5) {
                LOGGER.info("[carrotlegacy] SpellExplosion boost player={} power={} boosted={}",
                        player.getName().getString(), power, (float) (damage * power));
            }
            return (float) (damage * power);
        }
        return damage;
    }
}
