package com.lazybones.carrotlegacy.mixin.goety;

import com.Polarice3.Goety.common.entities.projectiles.AbstractBeam;
import com.lazybones.carrotlegacy.init.ModAttributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Set;

/**
 * 腐化光束（CorruptedBeam）区域命中伤害按乙·聚晶效果强化倍率放大。
 * 出口为 goety 自有方法 {@code damageEntities(Set)}；AbstractBeam 未实现 IOwned/Projectile，
 * MobUtil.getOwner 取不到 owner，故直接调用实体自带的 {@code getOwner()}。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.entities.projectiles.CorruptedBeam")
public abstract class CorruptedBeamMixin {

    private static final Logger LOGGER = LoggerFactory.getLogger("CarrotLegacy Mixin");
    private static int hitCount = 0;

    @Inject(method = "damageEntities", at = @At("HEAD"))
    private void carrotlegacy$diagDamageEntities(Set<LivingEntity> targets, CallbackInfo ci) {
        AbstractBeam self = (AbstractBeam) (Object) this;
        LivingEntity owner = self.getOwner();
        LOGGER.info("[carrotlegacy] CorruptedBeam damageEntities HEAD size={} owner={} isPlayer={} itemBase={}",
                targets == null ? -1 : targets.size(),
                owner == null ? "null" : owner.getClass().getName(),
                owner instanceof Player,
                self.itemBase);
    }

    @ModifyArg(
            method = "damageEntities",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"
            ),
            index = 1
    )
    private float carrotlegacy$boostSpellPower(float damage) {
        AbstractBeam self = (AbstractBeam) (Object) this;
        LivingEntity owner = self.getOwner();
        String ownerType = owner == null ? "null" : owner.getClass().getName();
        boolean isPlayer = owner instanceof Player;
        if (hitCount < 5) {
            hitCount++;
            LOGGER.info("[carrotlegacy] CorruptedBeam hurt baseDamage={} owner={} isPlayer={}", damage, ownerType, isPlayer);
        }
        if (isPlayer) {
            Player player = (Player) owner;
            double power = player.getAttributeValue(ModAttributes.GOETY_SPELL_POWER.get());
            if (hitCount <= 5) {
                LOGGER.info("[carrotlegacy] CorruptedBeam boost player={} power={} boosted={}",
                        player.getName().getString(), power, (float) (damage * power));
            }
            return (float) (damage * power);
        }
        return damage;
    }
}
