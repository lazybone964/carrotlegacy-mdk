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
 * 原力聚晶（TelekinesisSpell）随层级成长的命中伤害按乙·聚晶效果强化倍率放大。
 * 出口在 {@code SpellResult} 内 {@link LivingEntity#hurt}（成长伤害分支）；
 * 另一处固定 2.0 扼制（choke）为 Entity 接收器的固定微量伤害，不在此放大。
 * owner 是入参 caster（第 2 参），HEAD 捕获存入 ThreadLocal，TAIL 清理。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.magic.spells.TelekinesisSpell")
public abstract class TelekinesisSpellMixin {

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
                    target = "Lnet/minecraft/world/entity/LivingEntity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"
            ),
            index = 1
    )
    private float carrotlegacy$boostSpellPower(float damage) {
        LivingEntity owner = CARRIER.get();
        if (owner instanceof Player player) {
            double power = player.getAttributeValue(ModAttributes.GOETY_SPELL_POWER.get());
            if (hitCount < 5) {
                hitCount++;
                LOGGER.info("[carrotlegacy] TelekinesisSpell hurt baseDamage={} power={} boosted={}",
                        damage, power, (float) (damage * power));
            }
            return (float) (damage * power);
        }
        return damage;
    }
}
