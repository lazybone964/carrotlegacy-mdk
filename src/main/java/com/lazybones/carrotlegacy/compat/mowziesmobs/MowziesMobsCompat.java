package com.lazybones.carrotlegacy.compat.mowziesmobs;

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
 * Mowzie's Mobs 穆兹生物联动
 * 模组ID：mowziesmobs
 * 规则：
 * 1. 3个BOSS素材，无ingot，全部单版本，无block、无foil发光
 * 2. 超前期新手BOSS，统一削弱版四基础属性
 * 3. 配方走数据包JSON，条件 forge:mod_loaded=mowziesmobs
 */
public class MowziesMobsCompat {
    //UUID
    public static final UUID UUID_GRANT_SUNS_BLESSING_CARROT = UUID.fromString("f2000001-0000-0000-0000-000000000001");
    public static final UUID UUID_ICECRYSTAL_CARROT = UUID.fromString("f2000001-0000-0000-0000-000000000002");
    public static final UUID UUID_WROUGHT_HELMET_CARROT = UUID.fromString("f2000001-0000-0000-0000-000000000003");

    public static final DeferredRegister<Item> MOWZIESMOBS_COMPAT_ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, CarrotLegacy.MOD_ID);
    public static final List<RegistryObject<Item>> MOWZIESMOBS_CARROT_LIST = new ArrayList<>();

    public static RegistryObject<Item> GRANT_SUNS_BLESSING_CARROT;
    public static RegistryObject<Item> ICECRYSTAL_CARROT;
    public static RegistryObject<Item> WROUGHT_HELMET_CARROT;

    public static void registerItems() {
        if (!CompatManager.isMowziesMobsLoaded()) {
            CarrotLegacy.LOGGER.info("MowziesMobs not loaded, skip mowziesmobs compat carrots.");
            return;
        }
        CarrotLegacy.LOGGER.info("MowziesMobs detected, registering mowziesmobs compat carrots.");

        //太阳祝福
        GRANT_SUNS_BLESSING_CARROT = registerCarrot("grant_suns_blessing_carrot", "ate_carrotlegacy_grant_suns_blessing_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 20 * 20, 0)));

        //冰晶
        ICECRYSTAL_CARROT = registerCarrot("icecrystal_carrot", "ate_carrotlegacy_icecrystal_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 20 * 20, 0)));

        //锻铁头盔
        WROUGHT_HELMET_CARROT = registerCarrot("wrought_helmet_carrot", "ate_carrotlegacy_wrought_helmet_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 25 * 20, 0)));

        ModItems.CARROT_ITEMS.addAll(MOWZIESMOBS_CARROT_LIST);
    }

    private static RegistryObject<Item> registerCarrot(String id, String nbtKey, Rarity rarity, boolean foil, List<MobEffectInstance> tempEffects) {
        RegistryObject<Item> obj = MOWZIESMOBS_COMPAT_ITEMS.register(id, () ->
                new LegacyCarrotItem(new Item.Properties()
                        .food(ModFoods.CARROT_FOOD)
                        .rarity(rarity),
                        nbtKey, foil, tempEffects, Map.of()
                ));
        MOWZIESMOBS_CARROT_LIST.add(obj);
        return obj;
    }
}
