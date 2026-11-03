package com.lazybones.carrotlegacy.compat.aquaculture2;

import com.lazybones.carrotlegacy.CarrotLegacy;
import com.lazybones.carrotlegacy.compat.CompatManager;
import com.lazybones.carrotlegacy.init.ModFoods;
import com.lazybones.carrotlegacy.init.ModItems;
import com.lazybones.carrotlegacy.item.LegacyCarrotItem;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Aquaculture2 水产业2联动
 * 模板来源：TwilightForestCompat
 * 规则：
 * 1. neptunium_ingot 做普通版；neptunium_block做附魔发光版本
 * 2. ingot普通版带普通四基础；block附魔版带附魔四基础
 * 3. 配方数据包JSON，条件 forge:mod_loaded=aquaculture
 */
public class Aquaculture2Compat {
    // UUID
    public static final UUID UUID_NEPTUNIUM_INGOT_CARROT = UUID.fromString("e0000001-0000-0000-0000-000000000001");
    public static final UUID UUID_NEPTUNIUM_BLOCK_CARROT = UUID.fromString("e0000001-0000-0000-0000-000000000002");

    public static final DeferredRegister<Item> AQUACULTURE2_COMPAT_ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, CarrotLegacy.MOD_ID);
    public static final List<RegistryObject<Item>> AQUACULTURE2_CARROT_LIST = new ArrayList<>();

    //物品声明
    public static RegistryObject<Item> NEPTUNIUM_INGOT_CARROT;
    public static RegistryObject<Item> NEPTUNIUM_BLOCK_CARROT;

    public static void registerItems() {
        if (!CompatManager.isAquaculture2Loaded()) {
            CarrotLegacy.LOGGER.info("Aquaculture2 not loaded, skip aquaculture2 compat carrots.");
            return;
        }
        CarrotLegacy.LOGGER.info("Aquaculture2 detected, registering aquaculture2 compat carrots.");

        //海王锭胡萝卜 普通版
        NEPTUNIUM_INGOT_CARROT = registerCarrot("neptunium_ingot_carrot", "ate_carrotlegacy_neptunium_ingot_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.WATER_BREATHING, 10*20,0),
                        new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 9*20,0)));
        //海王块胡萝卜 附魔发光版
        NEPTUNIUM_BLOCK_CARROT = registerCarrot("neptunium_block_carrot", "ate_carrotlegacy_neptunium_block_carrot",
                Rarity.EPIC, true,
                List.of(new MobEffectInstance(MobEffects.WATER_BREATHING, 16*20,1),
                        new MobEffectInstance(MobEffects.DOLPHINS_GRACE,14*20,1)));

        ModItems.CARROT_ITEMS.addAll(AQUACULTURE2_CARROT_LIST);
    }

    private static RegistryObject<Item> registerCarrot(String id, String nbtKey, Rarity rarity, boolean foil, List<MobEffectInstance> tempEffects) {
        RegistryObject<Item> obj = AQUACULTURE2_COMPAT_ITEMS.register(id, () ->
                new LegacyCarrotItem(new Item.Properties()
                        .food(ModFoods.CARROT_FOOD)
                        .rarity(rarity),
                        nbtKey, foil, tempEffects, Map.of()
                ));
        AQUACULTURE2_CARROT_LIST.add(obj);
        return obj;
    }
}
