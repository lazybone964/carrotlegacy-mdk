package com.lazybones.carrotlegacy.mixin.goety;

import com.lazybones.carrotlegacy.compat.goety.GoetyOwnerResolver;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 精灵仆从（SpriteMob，轻灵聚晶召唤）实体级探针，仅定位用：
 * 确认精灵是否存活、主人回溯是否成立。倍率出口挂在 ShockingSpell 电击链路上。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.entities.ally.SpriteMob")
public abstract class SpriteMobMixin {

    private static final Logger LOGGER = LoggerFactory.getLogger("CarrotLegacy Mixin");
    private static int tickCount = 0;

    @Inject(method = "tick", at = @At("HEAD"))
    private void carrotlegacy$onTick(CallbackInfo ci) {
        if (tickCount >= 5) {
            return;
        }
        tickCount++;
        Entity self = (Entity) (Object) this;
        LivingEntity owner = GoetyOwnerResolver.resolvePlayer(self);
        String selfType = self.getClass().getName();
        String ownerType = owner == null ? "null" : owner.getClass().getName();
        boolean servant = GoetyOwnerResolver.isServant(self);
        LOGGER.info("[carrotlegacy] SpriteMob tick self={} servant={} resolvedOwner={}",
                selfType, servant, ownerType);
    }
}
