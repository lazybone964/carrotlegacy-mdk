package com.lazybones.carrotlegacy.event;

import com.lazybones.carrotlegacy.CarrotLegacy;
import com.lazybones.carrotlegacy.init.ModAttributes;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * 客户端事件：飞行/鞘翅/游泳速度倍率必须作用于【本地玩家】才会生效。
 * <p>
 * 原因：玩家的位移在客户端本地模拟（LocalPlayer.aiStep），服务端只是校验/采纳客户端上报的位置。
 * 旧的写法在服务端对 deltaMovement 做 scale，既不会反映到本地移动，创造飞行也不受 deltaMovement 控制，
 * 所以表现为“改了参数但速度没变化”。属性已 setSyncable(true)，客户端能读到完整值（含 carrot 的临时修饰符）。
 * <p>
 * 机制（1.20.1 原版源码确认）：
 * - 创造飞行：Player.getFlyingSpeed() 返回 abilities.flyingSpeed（疾跑再×2），直接改它即可提速。
 * - 鞘翅滑翔：速度由速度矢量驱动（持续 tick），对 deltaMovement 做 scale 有效。
 * - 游泳：速度矢量在每 tick 的 moveRelative 后按阻尼重算，对 deltaMovement 做 scale 能推高平衡速度。
 */
@Mod.EventBusSubscriber(modid = CarrotLegacy.MOD_ID, value = Dist.CLIENT)
public class ClientModEvents {

    /** 原版创造飞行默认 flyingSpeed */
    private static final float BASE_FLYING_SPEED = 0.05F;

    @SubscribeEvent
    public static void localPlayerSpeedTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Player player = event.player;
        if (!player.level().isClientSide()) return;
        // PlayerTickEvent 在客户端对本地玩家与远程玩家都会触发，只处理本地玩家
        if (player != Minecraft.getInstance().player) return;

        // ---- 创造飞行：直接改写 flyingSpeed ----
        if (player.getAbilities().flying) {
            double mul = flySpeedMultiplier(player);
            float target = (float) (BASE_FLYING_SPEED * mul);
            if (Math.abs(player.getAbilities().getFlyingSpeed() - target) > 1e-4F) {
                player.getAbilities().setFlyingSpeed(target);
            }
        } else if (Math.abs(player.getAbilities().getFlyingSpeed() - BASE_FLYING_SPEED) > 1e-4F) {
            // 停止飞行时恢复默认，避免影响其它行为
            player.getAbilities().setFlyingSpeed(BASE_FLYING_SPEED);
        }

        // ---- 鞘翅滑翔：缩放速度矢量（综合倍率 × 鞘翅专属倍率）----
        if (player.isFallFlying()) {
            double mul = elytraSpeedMultiplier(player);
            if (Math.abs(mul - 1.0D) >= 1e-5) {
                player.setDeltaMovement(player.getDeltaMovement().scale(mul));
            }
        }
    }

    /** 综合飞行速度倍率（仅 generic_fly_speed_percent，创造飞行 + 鞘翅通用） */
    private static double flySpeedMultiplier(Player player) {
        var attr = player.getAttribute(ModAttributes.GENERIC_FLY_SPEED_PERCENT.get());
        return attr == null ? 1.0D : attr.getValue();
    }

    /** 鞘翅最终倍率 = 综合飞行倍率 × 鞘翅专属倍率（互相独立，相乘叠加） */
    private static double elytraSpeedMultiplier(Player player) {
        double mul = flySpeedMultiplier(player);
        var attr = player.getAttribute(ModAttributes.GENERIC_ELYTRA_SPEED_PERCENT.get());
        if (attr != null) mul *= attr.getValue();
        return mul;
    }

    /** 海洋之心胡萝卜：游泳速度倍率，仅本地玩家处于水中时生效 */
    @SubscribeEvent
    public static void localPlayerSwimSpeedTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Player player = event.player;
        if (!player.level().isClientSide()) return;
        if (player != Minecraft.getInstance().player) return;
        if (!player.isInWater()) return;

        var attr = player.getAttribute(ModAttributes.GENERIC_SWIM_SPEED_PERCENT.get());
        if (attr == null || Math.abs(attr.getValue() - 1.0D) < 1e-5) return;
        player.setDeltaMovement(player.getDeltaMovement().scale(attr.getValue()));
    }
}
