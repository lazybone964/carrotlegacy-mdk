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
 * 治疗聚晶（SoulHealSpell）给自身/盟友的治疗量按乙·聚晶效果强化倍率放大。
 * 出口为 {@code LivingEntity.heal(float)} 三处：SpellResult 内自身与盟友循环、以及盟友 lambda。
 * 治疗量为 heal 第 1 参（index=0）。owner 是入参 caster，HEAD 存入 ThreadLocal，TAIL 清理；
 * lambda 在 SpellResult 内同步执行，CARRIER 仍有效。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.magic.spells.SoulHealSpell")
public abstract class SoulHealSpellMixin {

    private static final Logger LOGGER = LoggerFactory.getLogger("CarrotLegacy Mixin");
    private static final ThreadLocal<LivingEntity> CARRIER = new ThreadLocal<>();
    private static int hitCount = 0;

    @Inject(method = "SpellResult", at = @At("HEAD"))
    private void carrotlegacy$captureCaster(ServerLevel level, LivingEntity caster, ItemStack stack, SpellStat stat, CallbackInfo ci) {
        CARRIER.set(caster);
    }

    @Inject(method = "SpellResult", at = @At("TAIL"))
    private void carrotlegacy$releaseCaster(ServerLevel level, LivingEntity caster, ItemStack stack, SpellStat stat, CallbackInfo ci) {
        CARRIER.remove();
    }

    @ModifyArg(
            method = "SpellResult",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;heal(F)V"
            ),
            index = 0
    )
    private float carrotlegacy$boostHeal(float heal) {
        LivingEntity owner = CARRIER.get();
        if (owner instanceof Player player) {
            double power = player.getAttributeValue(ModAttributes.GOETY_SPELL_POWER.get());
            float boosted = (float) Math.floor(heal * power);
            float result = Math.max(heal, boosted);
            if (hitCount < 5) {
                hitCount++;
                LOGGER.info("[carrotlegacy] SoulHealSpell heal={} power={} boosted={}", heal, power, result);
            }
            return result;
        }
        return heal;
    }

    @ModifyArg(
            method = "lambda$SpellResult$1",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;heal(F)V"
            ),
            index = 0
    )
    private float carrotlegacy$boostHealLambda(float heal) {
        return carrotlegacy$boostHeal(heal);
    }
}
