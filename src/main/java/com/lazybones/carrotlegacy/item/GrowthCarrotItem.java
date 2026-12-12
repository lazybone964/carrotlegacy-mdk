package com.lazybones.carrotlegacy.item;

import com.lazybones.carrotlegacy.util.AllAttributeBonusHelper;
import com.lazybones.carrotlegacy.util.PlayerCarrotData;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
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
import java.util.Locale;
import java.util.UUID;

/**
 * 生长胡萝卜。
 * <p>
 * 吃下时按「玩家在本世界累计游玩时长」结算一次全属性加成：
 * 满 24 小时游戏时长达到上限 {@value #MAX_RATIO}（60%），未满则按比例线性折算。
 * 与一次性胡萝卜不同，可以重复吃，后一根按当时的游玩时长重新结算并覆盖前一根。
 */
public class GrowthCarrotItem extends Item {

    /** 满 24 小时时的加成上限（60%） */
    public static final double MAX_RATIO = 0.60D;
    /** 达到上限所需的游戏时长（小时） */
    public static final long FULL_HOURS = 24L;
    private static final long FULL_TICKS = FULL_HOURS * 60L * 60L * 20L;

    /** 玩家持久数据里记录本次结算加成的键 */
    public static final String NBT_BONUS = "growth_bonus";

    private final String nbtKey;
    private final UUID modifierId;
    private final String modifierName;

    public GrowthCarrotItem(Properties properties, String nbtKey, UUID modifierId, String modifierName) {
        super(properties);
        this.nbtKey = nbtKey;
        this.modifierId = modifierId;
        this.modifierName = modifierName;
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
        if (!(entity instanceof ServerPlayer player)) {
            return retStack;
        }
        long playTicks = player.getStats().getValue(Stats.CUSTOM.get(Stats.PLAY_TIME));
        double ratio = computeRatio(playTicks);

        PlayerCarrotData.setDouble(player, NBT_BONUS, ratio);
        AllAttributeBonusHelper.apply(player, modifierId, modifierName, ratio);

        player.displayClientMessage(Component.translatable(
                "tooltip.carrotlegacy.growth_applied",
                formatPercent(ratio)), true);
        return retStack;
    }

    /** 游玩时长（tick）换算成加成比例，满 24 小时封顶 */
    public static double computeRatio(long playTicks) {
        if (playTicks <= 0L) {
            return 0.0D;
        }
        double progress = Math.min((double) playTicks / (double) FULL_TICKS, 1.0D);
        return progress * MAX_RATIO;
    }

    private static String formatPercent(double ratio) {
        return String.format(Locale.ROOT, "%.1f%%", ratio * 100.0D);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        tooltip.add(Component.translatable("tooltip.carrotlegacy.growth_desc", FULL_HOURS, (int) (MAX_RATIO * 100)));
        tooltip.add(Component.translatable("tooltip.carrotlegacy.growth_repeat"));
    }
}