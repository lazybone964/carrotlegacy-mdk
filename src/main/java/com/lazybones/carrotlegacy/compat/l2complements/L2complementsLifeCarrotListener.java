package com.lazybones.carrotlegacy.compat.l2complements;

import com.lazybones.carrotlegacy.CarrotLegacy;
import com.lazybones.carrotlegacy.compat.CompatManager;
import com.lazybones.carrotlegacy.init.ModAttributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.UUID;

@Mod.EventBusSubscriber(modid = CarrotLegacy.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class L2complementsLifeCarrotListener {
    // 独立UUID，不和我方胡萝卜冲突
    public static final UUID UUID_LIFE_CARROT = UUID.fromString("b0000005-0000-0000-0000-000000000001");
    public static final UUID UUID_ENCHANTED_LIFE_CARROT = UUID.fromString("b0000005-0000-0000-0000-000000000002");

    @SubscribeEvent
    public static void onItemConsume(LivingEntityUseItemEvent.Finish event) {
        if (!CompatManager.isL2complementsLoaded()) return;

        LivingEntity living = event.getEntity();
        if (!(living instanceof Player player)) {
            return;
        }
        if(player.level().isClientSide()){
            return;
        }

        ItemStack stack = event.getItem();
        Item item = stack.getItem();
        var rl = ForgeRegistries.ITEMS.getKey(item);
        if(rl == null){
            return;
        }
        String id = rl.toString();

        if ("l2complements:totemic_carrot".equals(id)) {
            //普通生命胡萝卜：最大生命值+40%，再生倍率+15%
            var maxHpAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH);
            var regenAttr = player.getAttribute(ModAttributes.GENERIC_REGENERATION_PERCENT.get());
            if(maxHpAttr != null){
                maxHpAttr.removeModifier(UUID_LIFE_CARROT);
                maxHpAttr.addTransientModifier(new net.minecraft.world.entity.ai.attributes.AttributeModifier(UUID_LIFE_CARROT, "life_carrot_maxhp",0.40D, net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.MULTIPLY_BASE));
            }
            if(regenAttr != null){
                regenAttr.removeModifier(UUID_LIFE_CARROT);
                regenAttr.addTransientModifier(new net.minecraft.world.entity.ai.attributes.AttributeModifier(UUID_LIFE_CARROT, "life_carrot_regen",0.15D, net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.MULTIPLY_BASE));
            }
            CarrotLegacy.LOGGER.info("Player {} consumed l2complements totemic_carrot, applied permanent bonuses", player.getName().getString());
        } else if ("l2complements:enchanted_totemic_carrot".equals(id)) {
            //附魔生命胡萝卜：最大生命值+80%，再生倍率+30%
            var maxHpAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH);
            var regenAttr = player.getAttribute(ModAttributes.GENERIC_REGENERATION_PERCENT.get());
            if(maxHpAttr != null){
                maxHpAttr.removeModifier(UUID_ENCHANTED_LIFE_CARROT);
                maxHpAttr.addTransientModifier(new net.minecraft.world.entity.ai.attributes.AttributeModifier(UUID_ENCHANTED_LIFE_CARROT, "ench_life_carrot_maxhp",0.80D, net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.MULTIPLY_BASE));
            }
            if(regenAttr != null){
                regenAttr.removeModifier(UUID_ENCHANTED_LIFE_CARROT);
                regenAttr.addTransientModifier(new net.minecraft.world.entity.ai.attributes.AttributeModifier(UUID_ENCHANTED_LIFE_CARROT, "ench_life_carrot_regen",0.30D, net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.MULTIPLY_BASE));
            }
            CarrotLegacy.LOGGER.info("Player {} consumed l2complements enchanted_totemic_carrot, applied permanent bonuses", player.getName().getString());
        }
    }
}
