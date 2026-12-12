package com.lazybones.carrotlegacy.item;

import com.lazybones.carrotlegacy.util.AllAttributeBonusHelper;
import com.lazybones.carrotlegacy.util.PlayerCarrotData;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.List;
import java.util.UUID;

/**
 * 复印胡萝卜。
 * <p>
 * 玩法：手持它左键攻击任意生物，记录该生物「攻击伤害 / 最大生命 / 护甲」三项基础属性的
 * {@value #PERCENT}（20%）；随后吃下胡萝卜，把记录到的数值永久加到玩家身上。
 * 可以重复使用，再次攻击别的生物会覆盖记录，再次食用会覆盖上一次的加成。
 */
public class ReprintCarrotItem extends Item {

    /** 记录目标基础属性的百分比（20%） */
    public static final double PERCENT = 0.20D;

    /** 记录数值的持久数据键 */
    public static final String NBT_ATTACK = "reprint_attack";
    public static final String NBT_HEALTH = "reprint_health";
    public static final String NBT_ARMOR = "reprint_armor";

    private final UUID modifierId;
    private final String modifierName;

    public ReprintCarrotItem(Properties properties, UUID modifierId, String modifierName) {
        super(properties);
        this.modifierId = modifierId;
        this.modifierName = modifierName;
    }

    @Override
    public int getUseDuration(ItemStack stack) {
        return 32;
    }

    @Override
    public boolean onLeftClickEntity(ItemStack stack, Player player, Entity entity) {
        if (player.level().isClientSide() || !(entity instanceof LivingEntity living)) {
            return false;
        }
        double attack = baseValue(living, Attributes.ATTACK_DAMAGE) * PERCENT;
        double health = baseValue(living, Attributes.MAX_HEALTH) * PERCENT;
        double armor = baseValue(living, Attributes.ARMOR) * PERCENT;

        if (attack <= 0.0D && health <= 0.0D && armor <= 0.0D) {
            player.displayClientMessage(Component.translatable(
                    "tooltip.carrotlegacy.reprint_nothing", entity.getDisplayName()), true);
            return false;
        }

        PlayerCarrotData.setDouble(player, NBT_ATTACK, attack);
        PlayerCarrotData.setDouble(player, NBT_HEALTH, health);
        PlayerCarrotData.setDouble(player, NBT_ARMOR, armor);

        player.displayClientMessage(Component.translatable(
                "tooltip.carrotlegacy.reprint_recorded", entity.getDisplayName()), true);
        return false;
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
        double attack = PlayerCarrotData.getDouble(player, NBT_ATTACK);
        double health = PlayerCarrotData.getDouble(player, NBT_HEALTH);
        double armor = PlayerCarrotData.getDouble(player, NBT_ARMOR);

        if (attack <= 0.0D && health <= 0.0D && armor <= 0.0D) {
            player.displayClientMessage(Component.translatable("tooltip.carrotlegacy.reprint_empty"), true);
            return retStack;
        }

        applyCopy(player);
        player.displayClientMessage(Component.translatable("tooltip.carrotlegacy.reprint_applied"), true);
        return retStack;
    }

    /** 覆盖式地把已记录的三项数值应用到玩家身上（重登恢复时也走这里） */
    private void applyCopy(Player player) {
        applyCopy(player, modifierId, modifierName);
    }

    /** 覆盖式应用：清掉该 UUID 旧加成，再按记录值重新加 */
    public static void applyCopy(Player player, UUID modifierId, String modifierName) {
        AllAttributeBonusHelper.clear(player, modifierId);
        double attack = PlayerCarrotData.getDouble(player, NBT_ATTACK);
        double health = PlayerCarrotData.getDouble(player, NBT_HEALTH);
        double armor = PlayerCarrotData.getDouble(player, NBT_ARMOR);
        addIfPositive(player, Attributes.ATTACK_DAMAGE, attack, modifierId, modifierName);
        addIfPositive(player, Attributes.MAX_HEALTH, health, modifierId, modifierName);
        addIfPositive(player, Attributes.ARMOR, armor, modifierId, modifierName);
    }

    private static void addIfPositive(Player player, Attribute attribute, double amount,
                                      UUID modifierId, String modifierName) {
        if (amount <= 0.0D) {
            return;
        }
        AttributeInstance instance = player.getAttribute(attribute);
        if (instance != null) {
            instance.addTransientModifier(new AttributeModifier(
                    modifierId, modifierName, amount, AttributeModifier.Operation.ADDITION));
        }
    }

    private static double baseValue(LivingEntity entity, Attribute attribute) {
        AttributeInstance instance = entity.getAttribute(attribute);
        return instance == null ? 0.0D : instance.getBaseValue();
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        tooltip.add(Component.translatable("tooltip.carrotlegacy.reprint_desc", (int) (PERCENT * 100)));
        tooltip.add(Component.translatable("tooltip.carrotlegacy.reprint_howto"));
    }
}