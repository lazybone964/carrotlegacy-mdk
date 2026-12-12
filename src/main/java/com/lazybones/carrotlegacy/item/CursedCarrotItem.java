package com.lazybones.carrotlegacy.item;

import com.lazybones.carrotlegacy.util.PlayerCarrotData;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * 诅咒胡萝卜（莱特兰-恶意联动）。
 * <p>
 * 永久属性（对亡灵 +10%）走静态表；食用后开启一个 8 秒的「诅咒窗口」，
 * 窗口内攻击命中会把 l2complements 的 Cursed 效果挂到目标身上
 * （该效果来自 L2Complements，由 {@code L2hostilityCompat} 按注册表查表获取）。
 */
public class CursedCarrotItem extends LegacyCarrotItem {

    /** 玩家持久数据键：诅咒窗口的截止游戏刻 */
    public static final String NBT_CURSED_UNTIL = "cursed_window_until";
    /** 窗口时长：8 秒 */
    public static final int WINDOW_TICKS = 160;

    public CursedCarrotItem(Properties properties, String nbtKey) {
        super(properties, nbtKey, false, java.util.List.of(), java.util.Map.of());
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        ItemStack ret = super.finishUsingItem(stack, level, entity);
        if (level.isClientSide() || !(entity instanceof Player player)) {
            return ret;
        }
        PlayerCarrotData.setDouble(player, NBT_CURSED_UNTIL, level.getGameTime() + WINDOW_TICKS);
        player.displayClientMessage(Component.translatable("tooltip.carrotlegacy.cursed_window"), true);
        return ret;
    }
}