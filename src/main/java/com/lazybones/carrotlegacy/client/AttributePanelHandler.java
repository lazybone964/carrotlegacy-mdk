package com.lazybones.carrotlegacy.client;

import com.lazybones.carrotlegacy.CarrotLegacy;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** 按键 → 打开属性面板 */
@Mod.EventBusSubscriber(modid = CarrotLegacy.MOD_ID, value = Dist.CLIENT)
public class AttributePanelHandler {

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft mc = Minecraft.getInstance();
        // 只在没有其它界面时打开，避免顶掉聊天框、背包等
        while (KeyBindings.OPEN_ATTRIBUTE_PANEL.consumeClick()) {
            if (mc.screen == null && mc.player != null) {
                mc.setScreen(new AttributePanelScreen());
            }
        }
    }
}