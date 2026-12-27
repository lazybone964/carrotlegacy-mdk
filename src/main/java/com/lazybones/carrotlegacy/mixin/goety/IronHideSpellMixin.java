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
 * 铁皮聚晶（IronHideSpell）给自己施加的铁皮(IRON_HIDE)效果等级按乙·聚晶效果强化倍率放大。
 * 只放大效果强度（amplifier 等级），时长不乘乙。
 * 出口为 {@code SpellResult} 内 {@code MobEffectInstance.<init>(effect, duration, amplifier, hideParticles, showIcon, ambient)}，
 * amplifier 为第 3 参（index=2）。owner 是入参 caster，HEAD 存入 ThreadLocal，TAIL 清理。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.magic.spells.IronHideSpell")
public abstract class IronHideSpellMixin {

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
                    target = "Lnet/minecraft/world/effect/MobEffectInstance;<init>(Lnet/minecraft/world/effect/MobEffect;IIZZZ)V"
            ),
            index = 2
    )
    private int carrotlegacy$boostAmplifier(int amplifier) {
        LivingEntity owner = CARRIER.get();
        if (owner instanceof Player player) {
            double power = player.getAttributeValue(ModAttributes.GOETY_SPELL_POWER.get());
            int boosted = (int) Math.floor(amplifier * power);
            int result = Math.max(amplifier, boosted);
            if (hitCount < 5) {
                hitCount++;
                LOGGER.info("[carrotlegacy] IronHideSpell amplifier={} power={} boosted={}", amplifier, power, result);
            }
            return result;
        }
        return amplifier;
    }
}
