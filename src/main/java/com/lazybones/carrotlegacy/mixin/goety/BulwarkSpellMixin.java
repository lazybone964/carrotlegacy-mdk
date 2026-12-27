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
 * 壁垒聚晶（BulwarkSpell）给自身/盟友施加的魔法护盾值按乙·聚晶效果强化倍率放大。
 * 只放大护盾值，护盾时长不乘乙。
 * 出口为 {@code SpellResult} 内两处 {@code MiscCapHelper.setShields(LivingEntity, int)}，
 * 护盾值为第 2 参（index=1）。owner 是入参 caster，HEAD 存入 ThreadLocal，TAIL 清理。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.magic.spells.BulwarkSpell")
public abstract class BulwarkSpellMixin {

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
                    target = "Lcom/Polarice3/Goety/utils/MiscCapHelper;setShields(Lnet/minecraft/world/entity/LivingEntity;I)V"
            ),
            index = 1
    )
    private int carrotlegacy$boostShield(int shield) {
        LivingEntity owner = CARRIER.get();
        if (owner instanceof Player player) {
            double power = player.getAttributeValue(ModAttributes.GOETY_SPELL_POWER.get());
            int boosted = (int) Math.floor(shield * power);
            int result = Math.max(shield, boosted);
            if (hitCount < 5) {
                hitCount++;
                LOGGER.info("[carrotlegacy] BulwarkSpell shield={} power={} boosted={}", shield, power, result);
            }
            return result;
        }
        return shield;
    }
}
