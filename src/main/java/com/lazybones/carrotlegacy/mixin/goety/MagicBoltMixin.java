package com.lazybones.carrotlegacy.mixin.goety;

import com.lazybones.carrotlegacy.init.ModAttributes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/**
 * 样板注入：魔法束（MagicBolt）命中造成伤害时，按施法者身上的
 * 乙·聚晶效果强化倍率放大最终伤害。
 * <p>
 * 乙倍率挂在玩家身上（{@link ModAttributes#GOETY_SPELL_POWER}，base 1.0，
 * 1.10 即 +10%）。此处仅放大投射物命中伤害；仆从伤害与辅助类效果后续单独处理。
 * <p>
 * 注意：goety 投射物链各自重写命中方法，本样板先覆盖 MagicBolt，其余攻击链逐步补齐。
 * <p>
 * 软依赖写法：目标类用字符串 + {@link Pseudo}，避免 Mixin 处理器在早期阶段
 * {@code Class.forName} 解析 goety 投射物类、沿父类链连带定义原版核心类 {@code Entity}，
 * 从而与其它注入 {@code Entity} 的 Mixin 抢织入时机。未安装 goety 时由条件插件整组跳过。
 */
@Pseudo
@Mixin(targets = "com.Polarice3.Goety.common.entities.projectiles.MagicBolt")
public abstract class MagicBoltMixin {

    private static final Logger LOGGER = LoggerFactory.getLogger("CarrotLegacy Mixin");
    private static int hitCount = 0;

    @ModifyArg(
            method = "onHitEntity",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/Entity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"
            ),
            index = 1
    )
    private float carrotlegacy$boostSpellPower(float damage) {
        Projectile self = (Projectile) (Object) this;
        Entity owner = self.getOwner();
        if (owner instanceof Player player) {
            double power = player.getAttributeValue(ModAttributes.GOETY_SPELL_POWER.get());
            if (hitCount < 5) {
                hitCount++;
                LOGGER.info("[carrotlegacy] MagicBolt hit player={} baseDamage={} spellPower={} boosted={}",
                        player.getName().getString(), damage, power, (float) (damage * power));
            }
            return (float) (damage * power);
        }
        return damage;
    }
}
