package com.lazybones.carrotlegacy.client;

import com.lazybones.carrotlegacy.CarrotLegacy;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

/**
 * 客户端按键绑定。
 * 默认 P 键打开属性面板，玩家可在「按键设置 → 胡萝卜遗泽」里改。
 */
@Mod.EventBusSubscriber(modid = CarrotLegacy.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class KeyBindings {

    public static final String CATEGORY = "key.categories.carrotlegacy";

    public static final KeyMapping OPEN_ATTRIBUTE_PANEL = new KeyMapping(
            "key.carrotlegacy.open_attribute_panel",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_P,
            CATEGORY);

    @SubscribeEvent
    public static void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(OPEN_ATTRIBUTE_PANEL);
    }
}