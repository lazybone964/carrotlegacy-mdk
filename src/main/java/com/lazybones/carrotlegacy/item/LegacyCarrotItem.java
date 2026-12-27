package com.lazybones.carrotlegacy.item;

import com.lazybones.carrotlegacy.util.CarrotAttributeHelper;
import com.lazybones.carrotlegacy.util.PlayerCarrotData;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Map;

public class LegacyCarrotItem extends Item {
    private final String nbtKey;
    private final List<MobEffectInstance> tempEffects;
    private final boolean foil;

    public LegacyCarrotItem(Properties properties,
                            String nbtKey,
                            boolean foil,
                            List<MobEffectInstance> tempEffects,
                            Map<net.minecraft.world.entity.ai.attributes.Attribute, Double> unusedPermanentAttr) {
        super(properties);
        this.nbtKey = nbtKey;
        this.foil = foil;
        this.tempEffects = tempEffects;
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return this.foil;
    }

    @Override
    public int getUseDuration(ItemStack stack) {
        return 32;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        var foodProps = this.getFoodProperties(stack, player);
        if(foodProps == null){
            return InteractionResultHolder.fail(stack);
        }
        if(player.canEat(foodProps.canAlwaysEat())) {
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
        if(level.isClientSide()){
            return retStack;
        }
        for(MobEffectInstance effect : tempEffects){
            player.addEffect(new MobEffectInstance(effect));
        }
        // 联动即时效果（如 goety 灵魂能量回复）
        CarrotAttributeHelper.onConsumeCarrot(player, nbtKey);
        boolean alreadyAte = PlayerCarrotData.hasAteCarrot(player, nbtKey);
        if(!alreadyAte){
            // 首次食用：写入标记并立即应用永久属性加成
            CarrotAttributeHelper.markAteCarrot(player, nbtKey);
            player.displayClientMessage(Component.translatable("tooltip.carrotlegacy.ate_new", stack.getHoverName()), true);
        }else{
            player.displayClientMessage(Component.translatable("tooltip.carrotlegacy.already_ate", stack.getHoverName()), true);
        }
        return retStack;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        tooltip.add(Component.translatable("tooltip.carrotlegacy.eat_once"));
    }

    public String getNbtKey() {
        return nbtKey;
    }
}
