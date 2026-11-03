package com.lazybones.carrotlegacy.event;

import com.lazybones.carrotlegacy.init.ModAttributes;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class MiningSpeedEvent {

    @SubscribeEvent
    public static void breakSpeed(PlayerEvent.BreakSpeed event){
        var player = event.getEntity();
        var miningAttr = player.getAttribute(ModAttributes.GENERIC_MINING_SPEED_PERCENT.get());
        if(miningAttr != null){
            double multiplier = miningAttr.getValue();
            // ✅强转为float，匹配setNewSpeed(float)
            float newSpeed = (float)(event.getNewSpeed() * multiplier);
            event.setNewSpeed(newSpeed);
        }
    }
}
