package com.lazybones.carrotlegacy.mixin.goety;

import com.Polarice3.Goety.common.magic.SpellStat;
import com.lazybones.carrotlegacy.init.ModAttributes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 充能聚晶（ChargeSpell）接触伤害与链式电击伤害按乙·聚晶效果强化倍率放大。
 * 出口在 {@code touchResult} 与 {@code chainCharge} 两个方法内；owner 为各自入参 caster（第 2 参），
 * HEAD 存入 ThreadLocal，boost 读取，TAIL 清理。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.magic.spells.storm.ChargeSpell")
public abstract class ChargeSpellMixin {

    private static final Logger LOGGER = LoggerFactory.getLogger("CarrotLegacy Mixin");
    private static final ThreadLocal<LivingEntity> CARRIER = new ThreadLocal<>();
    private static int hitCount = 0;

    @Inject(method = "touchResult", at = @At("HEAD"))
    private void carrotlegacy$captureTouch(ServerLevel level, LivingEntity caster, LivingEntity target, ItemStack stack, SpellStat stat, CallbackInfo ci) {
        CARRIER.set(caster);
    }

    @Inject(method = "touchResult", at = @At("TAIL"))
    private void carrotlegacy$releaseTouch(ServerLevel level, LivingEntity caster, LivingEntity target, ItemStack stack, SpellStat stat, CallbackInfo ci) {
        CARRIER.remove();
    }

    @Inject(method = "chainCharge", at = @At("HEAD"))
    private void carrotlegacy$captureChain(ServerLevel level, LivingEntity caster, LivingEntity target, double range, CallbackInfo ci) {
        CARRIER.set(caster);
    }

    @Inject(method = "chainCharge", at = @At("TAIL"))
    private void carrotlegacy$releaseChain(ServerLevel level, LivingEntity caster, LivingEntity target, double range, CallbackInfo ci) {
        CARRIER.remove();
    }

    @ModifyArg(
            method = "touchResult",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"
            ),
            index = 1
    )
    private float carrotlegacy$boostTouch(float damage) {
        return boost(damage, "ChargeSpell.touchResult");
    }

    @ModifyArg(
            method = "chainCharge",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"
            ),
            index = 1
    )
    private float carrotlegacy$boostChain(float damage) {
        return boost(damage, "ChargeSpell.chainCharge");
    }

    private float boost(float damage, String tag) {
        LivingEntity owner = CARRIER.get();
        String ownerType = owner == null ? "null" : owner.getClass().getName();
        boolean isPlayer = owner instanceof Player;
        if (hitCount < 5) {
            hitCount++;
            LOGGER.info("[carrotlegacy] {} hurt baseDamage={} owner={} isPlayer={}", tag, damage, ownerType, isPlayer);
        }
        if (isPlayer) {
            Player player = (Player) owner;
            double power = player.getAttributeValue(ModAttributes.GOETY_SPELL_POWER.get());
            if (hitCount <= 5) {
                LOGGER.info("[carrotlegacy] {} boost player={} power={} boosted={}", tag,
                        player.getName().getString(), power, (float) (damage * power));
            }
            return (float) (damage * power);
        }
        return damage;
    }
}
