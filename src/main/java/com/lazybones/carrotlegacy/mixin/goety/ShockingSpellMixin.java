package com.lazybones.carrotlegacy.mixin.goety;

import com.Polarice3.Goety.common.magic.SpellStat;
import com.lazybones.carrotlegacy.compat.goety.GoetyOwnerResolver;
import com.lazybones.carrotlegacy.init.ModAttributes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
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
 * 震撼聚晶（ShockingSpell）即时命中伤害按乙·聚晶效果强化倍率放大。
 * 出口在 {@code SpellResult} 内；owner 是方法入参 caster（第 2 参），@ModifyArg 取不到，
 * 故 HEAD 捕获 caster 存入 ThreadLocal，boost 处理器读取，TAIL 清理。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.magic.spells.storm.ShockingSpell")
public abstract class ShockingSpellMixin {

    private static final Logger LOGGER = LoggerFactory.getLogger("CarrotLegacy Mixin");
    private static final ThreadLocal<LivingEntity> CARRIER = new ThreadLocal<>();
    private static int hitCount = 0;
    private static int headCount = 0;

    @Inject(method = "SpellResult", at = @At("HEAD"))
    private void carrotlegacy$captureCaster(ServerLevel level, LivingEntity caster, ItemStack stack, SpellStat stat, CallbackInfo ci) {
        CARRIER.set(caster);
        if (headCount < 5) {
            headCount++;
            String casterType = caster == null ? "null" : caster.getClass().getName();
            LOGGER.info("[carrotlegacy] ShockingSpell SpellResult ENTER caster={}", casterType);
        }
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
        Entity raw = CARRIER.get();
        LivingEntity owner = GoetyOwnerResolver.resolvePlayer(raw);
        String ownerType = raw == null ? "null" : raw.getClass().getName();
        boolean fromServant = GoetyOwnerResolver.isServant(raw);
        String resolvedType = owner == null ? "null" : owner.getClass().getName();
        if (hitCount < 5) {
            hitCount++;
            LOGGER.info("[carrotlegacy] ShockingSpell hurt baseDamage={} raw={} servant={} resolved={}", damage, ownerType, fromServant, resolvedType);
        }
        if (owner instanceof Player player) {
            var attr = fromServant ? ModAttributes.GOETY_SERVANT_POWER : ModAttributes.GOETY_SPELL_POWER;
            double power = player.getAttributeValue(attr.get());
            if (hitCount <= 5) {
                LOGGER.info("[carrotlegacy] ShockingSpell boost player={} power={} boosted={}",
                        player.getName().getString(), power, (float) (damage * power));
            }
            return (float) (damage * power);
        }
        return damage;
    }
}
