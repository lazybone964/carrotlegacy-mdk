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
 * 箭雨聚晶（ArrowRainSpell）召唤的每支 {@code RainArrow} 按乙·聚晶效果强化倍率放大伤害。
 * RainArrow 继承原生 Arrow、未覆写命中伤害，伤害走原版基类，挂基类会波及玩家普通箭，
 * 因此改在施法端 {@code SpellResult} 里 {@code setBaseDamage} 调用处乘倍率，只影响 goety 箭雨箭。
 * owner 是入参 caster（第 2 参），HEAD 捕获存入 ThreadLocal，boost 处理器读取，TAIL 清理。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.magic.spells.ArrowRainSpell")
public abstract class ArrowRainSpellMixin {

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
                    target = "Lcom/Polarice3/Goety/common/entities/projectiles/RainArrow;setBaseDamage(D)V"
            ),
            index = 0
    )
    private double carrotlegacy$boostArrowDamage(double damage) {
        LivingEntity owner = CARRIER.get();
        if (owner instanceof Player player) {
            double power = player.getAttributeValue(ModAttributes.GOETY_SPELL_POWER.get());
            double magic = player.getAttributeValue(ModAttributes.GENERIC_MAGIC_DAMAGE_PERCENT.get());
            double boosted = damage * power * magic;
            if (hitCount < 5) {
                hitCount++;
                LOGGER.info("[carrotlegacy] ArrowRainSpell baseDamage={} spellPower={} magic={} boosted={}",
                        damage, power, magic, boosted);
            }
            return boosted;
        }
        return damage;
    }
}
