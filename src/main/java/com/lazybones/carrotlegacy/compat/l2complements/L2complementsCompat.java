package com.lazybones.carrotlegacy.compat.l2complements;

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
 * 莱特兰‑恶意扩展 l2complements 联动
 * 参照模板：TwilightForestCompat
 * 规则：
 * 1. 4个_ingot素材：普通版 + block附魔双版本，ingot替换为block
 * 2. 跳过 life_ingot生命锭（l2complements自带生命胡萝卜，本模组不再制作）
 * 3. 配方全部使用数据包JSON，附带 forge:mod_loaded=l2complements 条件
 * 4. 条件注册，l2complements未加载时跳过该套胡萝卜注册
 */
public class L2complementsCompat {
    // ========= UUID 全局唯一 =========
    public static final UUID UUID_ETERNIUM_INGOT_CARROT = UUID.fromString("b0000001-0000-0000-0000-000000000001");
    public static final UUID UUID_ETERNIUM_BLOCK_CARROT = UUID.fromString("b0000001-0000-0000-0000-000000000002");

    public static final UUID UUID_POSEIDITE_INGOT_CARROT = UUID.fromString("b0000002-0000-0000-0000-000000000001");
    public static final UUID UUID_POSEIDITE_BLOCK_CARROT = UUID.fromString("b0000002-0000-0000-0000-000000000002");

    public static final UUID UUID_SCULKIUM_INGOT_CARROT = UUID.fromString("b0000003-0000-0000-0000-000000000001");
    public static final UUID UUID_SCULKIUM_BLOCK_CARROT = UUID.fromString("b0000003-0000-0000-0000-000000000002");

    public static final UUID UUID_SHULKERATE_INGOT_CARROT = UUID.fromString("b0000004-0000-0000-0000-000000000001");
    public static final UUID UUID_SHULKERATE_BLOCK_CARROT = UUID.fromString("b0000004-0000-0000-0000-000000000002");

    public static final DeferredRegister<Item> l2complements_COMPAT_ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, CarrotLegacy.MOD_ID);
    public static final List<RegistryObject<Item>> l2complements_CARROT_LIST = new ArrayList<>();

    //物品声明
    public static RegistryObject<Item> ETERNIUM_INGOT_CARROT;
    public static RegistryObject<Item> ETERNIUM_BLOCK_CARROT;

    public static RegistryObject<Item> POSEIDITE_INGOT_CARROT;
    public static RegistryObject<Item> POSEIDITE_BLOCK_CARROT;

    public static RegistryObject<Item> SCULKIUM_INGOT_CARROT;
    public static RegistryObject<Item> SCULKIUM_BLOCK_CARROT;

    public static RegistryObject<Item> SHULKERATE_INGOT_CARROT;
    public static RegistryObject<Item> SHULKERATE_BLOCK_CARROT;

    public static void registerItems() {
        if (!CompatManager.isL2complementsLoaded()) {
            CarrotLegacy.LOGGER.info("l2complements not loaded, skip l2complements compat carrots.");
            return;
        }
        CarrotLegacy.LOGGER.info("l2complements detected, registering l2complements compat carrots.");

        //eternium
        ETERNIUM_INGOT_CARROT = registerCarrot("eternium_ingot_carrot", "ate_carrotlegacy_eternium_ingot_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 8 * 20, 2),
                        new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 8 * 20, 1)));
        ETERNIUM_BLOCK_CARROT = registerCarrot("eternium_block_carrot", "ate_carrotlegacy_eternium_block_carrot",
                Rarity.EPIC, true,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 14 * 20, 4),
                        new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 14 * 20, 3)));

        //poseidite
        POSEIDITE_INGOT_CARROT = registerCarrot("poseidite_ingot_carrot", "ate_carrotlegacy_poseidite_ingot_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 8 * 20, 0), new MobEffectInstance(MobEffects.WATER_BREATHING, 8 * 20, 0)));
        POSEIDITE_BLOCK_CARROT = registerCarrot("poseidite_block_carrot", "ate_carrotlegacy_poseidite_block_carrot",
                Rarity.EPIC, true,
                List.of(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 14 * 20, 1), new MobEffectInstance(MobEffects.WATER_BREATHING, 14 * 20, 1)));

        //sculkium
        SCULKIUM_INGOT_CARROT = registerCarrot("sculkium_ingot_carrot", "ate_carrotlegacy_sculkium_ingot_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 7 * 20, 0)));
        SCULKIUM_BLOCK_CARROT = registerCarrot("sculkium_block_carrot", "ate_carrotlegacy_sculkium_block_carrot",
                Rarity.EPIC, true,
                List.of(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 12 * 20, 1)));

        //shulkerate
        SHULKERATE_INGOT_CARROT = registerCarrot("shulkerate_ingot_carrot", "ate_carrotlegacy_shulkerate_ingot_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.SLOW_FALLING, 8 * 20, 0)));
        SHULKERATE_BLOCK_CARROT = registerCarrot("shulkerate_block_carrot", "ate_carrotlegacy_shulkerate_block_carrot",
                Rarity.EPIC, true,
                List.of(new MobEffectInstance(MobEffects.SLOW_FALLING, 14 * 20, 1)));

        ModItems.CARROT_ITEMS.addAll(l2complements_CARROT_LIST);
    }

    private static RegistryObject<Item> registerCarrot(String id, String nbtKey, Rarity rarity, boolean foil, List<MobEffectInstance> tempEffects) {
        RegistryObject<Item> obj = l2complements_COMPAT_ITEMS.register(id, () ->
                new LegacyCarrotItem(new Item.Properties()
                        .food(ModFoods.CARROT_FOOD)
                        .rarity(rarity),
                        nbtKey, foil, tempEffects, Map.of()
                ));
        l2complements_CARROT_LIST.add(obj);
        return obj;
    }
}
