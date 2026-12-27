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
 * 旋风聚晶（WhirlwindSpell）自身拉升力与对范围内实体的推挤力按乙·聚晶效果强化倍率放大。
 * 出口两处：
 * 1. {@code MobUtil.forcePush(Entity self, DDD)} 自身拉升，三冲量参 index=1/2/3；
 * 2. {@code MobUtil.push(Entity target, DDD)} 推挤实体，三冲量参 index=1/2/3。
 * 范围（radius）不乘乙。owner 是入参 caster，HEAD 存入 ThreadLocal，TAIL 清理。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.magic.spells.wind.WhirlwindSpell")
public abstract class WhirlwindSpellMixin {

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

    private double carrotlegacy$boostPush(double motion) {
        LivingEntity owner = CARRIER.get();
        if (owner instanceof Player player) {
            double power = player.getAttributeValue(ModAttributes.GOETY_SPELL_POWER.get());
            double boosted = motion * power;
            if (hitCount < 5) {
                hitCount++;
                LOGGER.info("[carrotlegacy] WhirlwindSpell push={} power={} boosted={}", motion, power, boosted);
            }
            return boosted;
        }
        return motion;
    }

    @ModifyArg(
            method = "SpellResult",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/Polarice3/Goety/utils/MobUtil;forcePush(Lnet/minecraft/world/entity/Entity;DDD)V"
            ),
            index = 1
    )
    private double carrotlegacy$forcePushX(double x) {
        return carrotlegacy$boostPush(x);
    }

    @ModifyArg(
            method = "SpellResult",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/Polarice3/Goety/utils/MobUtil;forcePush(Lnet/minecraft/world/entity/Entity;DDD)V"
            ),
            index = 2
    )
    private double carrotlegacy$forcePushY(double y) {
        return carrotlegacy$boostPush(y);
    }

    @ModifyArg(
            method = "SpellResult",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/Polarice3/Goety/utils/MobUtil;forcePush(Lnet/minecraft/world/entity/Entity;DDD)V"
            ),
            index = 3
    )
    private double carrotlegacy$forcePushZ(double z) {
        return carrotlegacy$boostPush(z);
    }

    @ModifyArg(
            method = "SpellResult",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/Polarice3/Goety/utils/MobUtil;push(Lnet/minecraft/world/entity/Entity;DDD)V"
            ),
            index = 1
    )
    private double carrotlegacy$pushX(double x) {
        return carrotlegacy$boostPush(x);
    }

    @ModifyArg(
            method = "SpellResult",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/Polarice3/Goety/utils/MobUtil;push(Lnet/minecraft/world/entity/Entity;DDD)V"
            ),
            index = 2
    )
    private double carrotlegacy$pushY(double y) {
        return carrotlegacy$boostPush(y);
    }

    @ModifyArg(
            method = "SpellResult",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/Polarice3/Goety/utils/MobUtil;push(Lnet/minecraft/world/entity/Entity;DDD)V"
            ),
            index = 3
    )
    private double carrotlegacy$pushZ(double z) {
        return carrotlegacy$boostPush(z);
    }
}
