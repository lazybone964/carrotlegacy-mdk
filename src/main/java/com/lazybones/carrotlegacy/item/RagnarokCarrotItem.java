package com.lazybones.carrotlegacy.item;

import com.lazybones.carrotlegacy.util.AllAttributeBonusHelper;
import com.lazybones.carrotlegacy.util.PlayerCarrotData;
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
import java.util.Locale;
import java.util.UUID;

/**
 * 诸神黄昏胡萝卜。
 * <p>
 * 一次性的全属性加成：吃下后永久获得 {@value #RATIO}（50%）的全部有意义属性加成。
 * 与生长胡萝卜共用「全属性」清单，负面属性（重力、摔落伤害倍率、燃烧时长、体型）不参与。
 */
public class RagnarokCarrotItem extends Item {

    /** 全属性加成比例（50%） */
    public static final double RATIO = 0.50D;

    private final String nbtKey;
    private final UUID modifierId;
    private final String modifierName;

    public RagnarokCarrotItem(Properties properties, String nbtKey, UUID modifierId, String modifierName) {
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
        if (!(entity instanceof Player player) || level.isClientSide()) {
            return retStack;
        }
        if (PlayerCarrotData.hasAteCarrot(player, nbtKey)) {
            player.displayClientMessage(Component.translatable(
                    "tooltip.carrotlegacy.already_ate", stack.getHoverName()), true);
            return retStack;
        }
        PlayerCarrotData.markAteCarrot(player, nbtKey);
        AllAttributeBonusHelper.apply(player, modifierId, modifierName, RATIO);
        player.displayClientMessage(Component.translatable(
                "tooltip.carrotlegacy.ragnarok_applied",
                String.format(Locale.ROOT, "%.0f%%", RATIO * 100.0D)), true);
        return retStack;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        tooltip.add(Component.translatable("tooltip.carrotlegacy.ragnarok_desc", (int) (RATIO * 100)));
        tooltip.add(Component.translatable("tooltip.carrotlegacy.eat_once"));
    }
}