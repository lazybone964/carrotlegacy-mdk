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
 * 风爆聚晶（WindBlastSpell）对非友军的击退冲量按乙·聚晶效果强化倍率放大。
 * 出口为 {@code SpellResult} 内 {@code MobUtil.knockBack(Entity target, Entity caster, DDD)}，
 * 三冲量参为第 3/4/5 参（index=2/3/4）；挂到目标身上的减速/冰冻等效果为 2 参固定等级构造，不放大。
 * owner 是入参 caster，HEAD 存入 ThreadLocal，TAIL 清理。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.magic.spells.wind.WindBlastSpell")
public abstract class WindBlastSpellMixin {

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

    private double carrotlegacy$boostKnockback(double motion) {
        LivingEntity owner = CARRIER.get();
        if (owner instanceof Player player) {
            double power = player.getAttributeValue(ModAttributes.GOETY_SPELL_POWER.get());
            double boosted = motion * power;
            if (hitCount < 5) {
                hitCount++;
                LOGGER.info("[carrotlegacy] WindBlastSpell knockback={} power={} boosted={}", motion, power, boosted);
            }
            return boosted;
        }
        return motion;
    }

    @ModifyArg(
            method = "SpellResult",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/Polarice3/Goety/utils/MobUtil;knockBack(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;DDD)V"
            ),
            index = 2
    )
    private double carrotlegacy$boostX(double x) {
        return carrotlegacy$boostKnockback(x);
    }

    @ModifyArg(
            method = "SpellResult",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/Polarice3/Goety/utils/MobUtil;knockBack(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;DDD)V"
            ),
            index = 3
    )
    private double carrotlegacy$boostY(double y) {
        return carrotlegacy$boostKnockback(y);
    }

    @ModifyArg(
            method = "SpellResult",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/Polarice3/Goety/utils/MobUtil;knockBack(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;DDD)V"
            ),
            index = 4
    )
    private double carrotlegacy$boostZ(double z) {
        return carrotlegacy$boostKnockback(z);
    }
}
