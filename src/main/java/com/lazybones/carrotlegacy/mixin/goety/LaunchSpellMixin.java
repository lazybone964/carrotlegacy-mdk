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
 * 发射聚晶（LaunchSpell）把施法者弹射出去的位移冲量按乙·聚晶效果强化倍率放大。
 * 出口为 {@code SpellResult} 内 {@code LivingEntity.setDeltaMovement(DDD)}，三分量均为方向×冲量，
 * 乘乙即放大弹射距离/速度；分量带正负，不做保底钳制。
 * owner 是入参 caster，HEAD 存入 ThreadLocal，TAIL 清理。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.magic.spells.wind.LaunchSpell")
public abstract class LaunchSpellMixin {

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

    private double carrotlegacy$boostMotion(double motion) {
        LivingEntity owner = CARRIER.get();
        if (owner instanceof Player player) {
            double power = player.getAttributeValue(ModAttributes.GOETY_SPELL_POWER.get());
            double boosted = motion * power;
            if (hitCount < 5) {
                hitCount++;
                LOGGER.info("[carrotlegacy] LaunchSpell motion={} power={} boosted={}", motion, power, boosted);
            }
            return boosted;
        }
        return motion;
    }

    @ModifyArg(
            method = "SpellResult",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;setDeltaMovement(DDD)V"
            ),
            index = 0
    )
    private double carrotlegacy$boostX(double x) {
        return carrotlegacy$boostMotion(x);
    }

    @ModifyArg(
            method = "SpellResult",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;setDeltaMovement(DDD)V"
            ),
            index = 1
    )
    private double carrotlegacy$boostY(double y) {
        return carrotlegacy$boostMotion(y);
    }

    @ModifyArg(
            method = "SpellResult",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;setDeltaMovement(DDD)V"
            ),
            index = 2
    )
    private double carrotlegacy$boostZ(double z) {
        return carrotlegacy$boostMotion(z);
    }
}
