package com.lazybones.carrotlegacy.item;

import com.lazybones.carrotlegacy.util.CarrotAttributeHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.List;

/**
 * 特殊上限胡萝卜。
 * <p>
 * 与其它"每根永久加成只能获取一次"的胡萝卜不同：这类胡萝卜每食用一根都会永久调整指定速度属性的上限，
 * 且可重复获取、无限叠加，用于平衡吃掉大量加移速胡萝卜后过高的速度。
 * <ul>
 *     <li>迟缓胡萝卜：第 1 根把移动速度上限压到 0.05，此后每根 +0.05</li>
 *     <li>滞水胡萝卜：第 1 根把游泳速度倍率上限压到 1.0（原速），此后每根 +0.1</li>
 * </ul>
 */
public class SlowCarrotItem extends Item {
    /** true = 限制游泳速度；false = 限制移动速度 */
    private final boolean swimSpeed;

    public SlowCarrotItem(Properties properties, boolean swimSpeed) {
        super(properties);
        this.swimSpeed = swimSpeed;
    }

    @Override
    public int getUseDuration(ItemStack stack) {
        return 32;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        var foodProps = this.getFoodProperties(stack, player);
        if (foodProps == null) {
            return InteractionResultHolder.fail(stack);
        }
        if (player.canEat(foodProps.canAlwaysEat())) {
            player.startUsingItem(hand);
            return InteractionResultHolder.consume(stack);
        }
        return InteractionResultHolder.fail(stack);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        ItemStack retStack = super.finishUsingItem(stack, level, entity);
        if (!(entity instanceof Player player)) {
            return retStack;
        }
        if (level.isClientSide()) {
            return retStack;
        }
        // 每次食用都叠加一层上限（数值由 CarrotAttributeHelper 计算）
        int stacks = CarrotAttributeHelper.addSlowStack(player, swimSpeed);
        double cap = CarrotAttributeHelper.getSlowCap(stacks, swimSpeed);
        player.displayClientMessage(Component.translatable(
                swimSpeed ? "tooltip.carrotlegacy.slow_swim_applied" : "tooltip.carrotlegacy.slow_move_applied",
                String.format(java.util.Locale.ROOT, "%.2f", cap)), true);
        return retStack;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        tooltip.add(Component.translatable(swimSpeed
                ? "tooltip.carrotlegacy.slow_swim_desc"
                : "tooltip.carrotlegacy.slow_move_desc"));
    }
}
