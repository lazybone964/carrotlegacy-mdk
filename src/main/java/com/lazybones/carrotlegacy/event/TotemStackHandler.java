package com.lazybones.carrotlegacy.event;

import com.lazybones.carrotlegacy.CarrotLegacy;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;

import java.lang.reflect.Field;

/**
 * 让原版不死图腾可堆叠。
 * <p>
 * 原版 {@code Items.TOTEM_OF_UNDYING} 注册时把 maxStackSize 写死成 1，且没有任何公开接口能改；
 * 这里在通用初始化阶段直接改写该实例的私有字段。字段名走 Forge 的
 * {@link ObfuscationReflectionHelper}，会自动换算成 SRG 名，生产环境同样有效。
 * <p>
 * 只影响 {@code getMaxStackSize()} 的返回值，堆叠容器、Shift 快速移动、消耗（shrink）都沿用原版逻辑。
 */
@Mod.EventBusSubscriber(modid = CarrotLegacy.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class TotemStackHandler {

    /** 不死图腾的堆叠上限 */
    public static final int TOTEM_STACK_SIZE = 16;

    @SubscribeEvent
    public static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(TotemStackHandler::applyTotemStackSize);
    }

    private static void applyTotemStackSize() {
        try {
            Field field = resolveMaxStackSizeField();
            field.setAccessible(true);
            field.setInt(Items.TOTEM_OF_UNDYING, TOTEM_STACK_SIZE);
            CarrotLegacy.LOGGER.info("[carrotlegacy] 不死图腾堆叠上限已设为 {}（字段 {}）", TOTEM_STACK_SIZE, field.getName());
        } catch (Throwable t) {
            CarrotLegacy.LOGGER.error("[carrotlegacy] 修改不死图腾堆叠上限失败", t);
        }
    }

    /**
     * 开发环境字段名是 {@code maxStackSize}，正式环境（PCL 里跑的 jar）是 SRG 名 {@code f_41370_}。
     * Forge 的 findField 只有两参重载、不会自动换算，所以这里两种都试一遍。
     */
    private static Field resolveMaxStackSizeField() throws NoSuchFieldException {
        try {
            return Item.class.getDeclaredField("maxStackSize");
        } catch (NoSuchFieldException ignored) {
            return Item.class.getDeclaredField("f_41370_");
        }
    }
}