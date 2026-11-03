package com.lazybones.carrotlegacy.init;

import com.lazybones.carrotlegacy.CarrotLegacy;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CarrotLegacy.MOD_ID);

    public static final RegistryObject<CreativeModeTab> CARROT_LEGACY_TAB = CREATIVE_TABS.register("carrot_legacy_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.CARROT_LEGACY_LOGO.get())) //标签图标：模组Logo
                    .title(Component.translatable("itemGroup.carrotlegacy.carrot_legacy"))
                    .displayItems((params, output) -> {
                        // 循环把全部胡萝卜输出到创造标签
                        ModItems.CARROT_ITEMS.forEach(itemReg -> output.accept(itemReg.get()));
                    })
                    .build()
    );
}
