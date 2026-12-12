package com.lazybones.carrotlegacy.item;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

import java.util.List;
import java.util.Map;

/**
 * 不死胡萝卜（莱特兰-恶意联动）。
 * <p>
 * 永久属性只在首次食用时生效（走 CarrotAttributeHelper 静态表：
 * 最大生命 +25%、全伤害减免 +10%），但**每次**食用都会额外给一个不死图腾，不限次。
 */
public class UndyingCarrotItem extends LegacyCarrotItem {

    public UndyingCarrotItem(Properties properties, String nbtKey) {
        super(properties, nbtKey, false, List.of(), Map.of());
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        ItemStack ret = super.finishUsingItem(stack, level, entity);
        if (level.isClientSide() || !(entity instanceof Player player)) {
            return ret;
        }
        ItemStack totem = new ItemStack(Items.TOTEM_OF_UNDYING);
        if (!player.getInventory().add(totem)) {
            player.drop(totem, false);
        }
        player.displayClientMessage(Component.translatable("tooltip.carrotlegacy.undying_totem"), true);
        return ret;
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> tooltip, net.minecraft.world.item.TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        tooltip.add(Component.translatable("tooltip.carrotlegacy.undying_repeatable"));
    }
}