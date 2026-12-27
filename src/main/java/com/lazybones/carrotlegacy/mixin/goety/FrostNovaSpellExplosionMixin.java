package com.lazybones.carrotlegacy.mixin.goety;

import com.lazybones.carrotlegacy.compat.goety.SpellExplosionCarrier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.damagesource.DamageSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.lang.reflect.Field;

/**
 * 霜冻新星匿名爆炸子类 {@code FrostNovaSpell$1}：闭包持有施法者 caster，
 * 在 explodeHurt 进入时反射读出并写入 {@link SpellExplosionCarrier#CARRIER}，由基类爆炸 boost 处理器读取。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.magic.spells.frost.FrostNovaSpell$1")
public abstract class FrostNovaSpellExplosionMixin {

    private static final Logger LOGGER = LoggerFactory.getLogger("CarrotLegacy Mixin");

    @Inject(method = "explodeHurt", at = @At("HEAD"))
    private void carrotlegacy$captureCaster(Entity target, DamageSource source, double x, double y, double z, double radius, float damage, CallbackInfo ci) {
        try {
            Field field = this.getClass().getDeclaredField("val$caster");
            field.setAccessible(true);
            LivingEntity caster = (LivingEntity) field.get(this);
            SpellExplosionCarrier.CARRIER.set(caster);
        } catch (Throwable throwable) {
            LOGGER.info("[carrotlegacy] FrostNovaExplosion caster reflect failed: {}", throwable.getMessage());
        }
    }

    @Inject(method = "explodeHurt", at = @At("TAIL"))
    private void carrotlegacy$releaseCaster(Entity target, DamageSource source, double x, double y, double z, double radius, float damage, CallbackInfo ci) {
        SpellExplosionCarrier.CARRIER.remove();
    }
}
