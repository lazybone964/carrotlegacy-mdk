package com.lazybones.carrotlegacy.compat.iceandfire;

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
 * 冰火传说 IceAndFire 联动
 * 规则：
 * 1. dragonbone、dragonsteel_fire/ice/lightning_ingot 为可做block附魔版本
 * 2. 🐉龙系10根：不附加通用4基础属性，仅专属属性
 * 3. 👹非龙系11根：普通版带普通四基础，block附魔版带附魔四基础
 * 4. 配方全部使用数据包JSON，带forge:mod_loaded条件
 */
public class IceAndFireCompat {
    // ========= UUID 常量段 =========
    // -----龙系10根-----
    public static final UUID UUID_DRAGONBONE_CARROT = UUID.fromString("77777777-7777-7777-7777-777777777701");
    public static final UUID UUID_DRAGONBONE_BLOCK_CARROT = UUID.fromString("77777777-7777-7777-7777-777777777702");

    public static final UUID UUID_DRAGONSTEEL_FIRE_INGOT_CARROT = UUID.fromString("77777777-7777-7777-7777-777777777703");
    public static final UUID UUID_DRAGONSTEEL_FIRE_BLOCK_CARROT = UUID.fromString("77777777-7777-7777-7777-777777777704");

    public static final UUID UUID_DRAGONSTEEL_ICE_INGOT_CARROT = UUID.fromString("77777777-7777-7777-7777-777777777705");
    public static final UUID UUID_DRAGONSTEEL_ICE_BLOCK_CARROT = UUID.fromString("77777777-7777-7777-7777-777777777706");

    public static final UUID UUID_DRAGONSTEEL_LIGHTNING_INGOT_CARROT = UUID.fromString("77777777-7777-7777-7777-777777777707");
    public static final UUID UUID_DRAGONSTEEL_LIGHTNING_BLOCK_CARROT = UUID.fromString("77777777-7777-7777-7777-777777777708");

    public static final UUID UUID_FIRE_DRAGON_BLOOD_CARROT = UUID.fromString("77777777-7777-7777-7777-777777777709");
    public static final UUID UUID_ICE_DRAGON_BLOOD_CARROT = UUID.fromString("77777777-7777-7777-7777-77777777770a");
    public static final UUID UUID_LIGHTNING_DRAGON_BLOOD_CARROT = UUID.fromString("77777777-7777-7777-7777-77777777770b");

    // -----非龙系11根-----
    public static final UUID UUID_CYCLOPS_EYE_CARROT = UUID.fromString("77777777-7777-7777-7777-777777777711");
    public static final UUID UUID_DEATHWORM_TOOTH_CARROT = UUID.fromString("77777777-7777-7777-7777-777777777712");
    public static final UUID UUID_GORGON_HEAD_CARROT = UUID.fromString("77777777-7777-7777-7777-777777777713");
    public static final UUID UUID_HIPPOCAMPUS_FIN_CARROT = UUID.fromString("77777777-7777-7777-7777-777777777714");
    public static final UUID UUID_HYDRA_HEART_CARROT = UUID.fromString("77777777-7777-7777-7777-777777777715");
    public static final UUID UUID_SEA_SERPENT_TOOTH_CARROT = UUID.fromString("77777777-7777-7777-7777-777777777716");
    public static final UUID UUID_SIREN_TEAR_CARROT = UUID.fromString("77777777-7777-7777-7777-777777777717");
    public static final UUID UUID_TROLL_SKULL_CARROT = UUID.fromString("77777777-7777-7777-7777-777777777718");
    public static final UUID UUID_SILVER_INGOT_CARROT = UUID.fromString("77777777-7777-7777-7777-777777777719");
    public static final UUID UUID_SILVER_BLOCK_CARROT = UUID.fromString("77777777-7777-7777-7777-77777777771a");

    public static final DeferredRegister<Item> ICEANDFIRE_COMPAT_ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, CarrotLegacy.MOD_ID);
    public static final List<RegistryObject<Item>> ICEANDFIRE_CARROT_LIST = new ArrayList<>();

    // 物品声明
    public static RegistryObject<Item> DRAGONBONE_CARROT;
    public static RegistryObject<Item> DRAGONBONE_BLOCK_CARROT;
    public static RegistryObject<Item> DRAGONSTEEL_FIRE_INGOT_CARROT;
    public static RegistryObject<Item> DRAGONSTEEL_FIRE_BLOCK_CARROT;
    public static RegistryObject<Item> DRAGONSTEEL_ICE_INGOT_CARROT;
    public static RegistryObject<Item> DRAGONSTEEL_ICE_BLOCK_CARROT;
    public static RegistryObject<Item> DRAGONSTEEL_LIGHTNING_INGOT_CARROT;
    public static RegistryObject<Item> DRAGONSTEEL_LIGHTNING_BLOCK_CARROT;
    public static RegistryObject<Item> FIRE_DRAGON_BLOOD_CARROT;
    public static RegistryObject<Item> ICE_DRAGON_BLOOD_CARROT;
    public static RegistryObject<Item> LIGHTNING_DRAGON_BLOOD_CARROT;

    public static RegistryObject<Item> CYCLOPS_EYE_CARROT;
    public static RegistryObject<Item> DEATHWORM_TOOTH_CARROT;
    public static RegistryObject<Item> GORGON_HEAD_CARROT;
    public static RegistryObject<Item> HIPPOCAMPUS_FIN_CARROT;
    public static RegistryObject<Item> HYDRA_HEART_CARROT;
    public static RegistryObject<Item> SEA_SERPENT_TOOTH_CARROT;
    public static RegistryObject<Item> SIREN_TEAR_CARROT;
    public static RegistryObject<Item> TROLL_SKULL_CARROT;
    public static RegistryObject<Item> SILVER_INGOT_CARROT;
    public static RegistryObject<Item> SILVER_BLOCK_CARROT;

    public static void registerItems() {
        if (!CompatManager.isIceAndFireLoaded()) {
            CarrotLegacy.LOGGER.info("IceAndFire not loaded, skip iceandfire compat carrots.");
            return;
        }
        CarrotLegacy.LOGGER.info("IceAndFire detected, register iceandfire compat carrots.");

        // --------龙系 10根 --------
        DRAGONBONE_CARROT = registerCarrot("dragonbone_carrot", "ate_carrotlegacy_dragonbone_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,12*20,0),
                        new MobEffectInstance(MobEffects.REGENERATION,8*20,0)));
        DRAGONBONE_BLOCK_CARROT = registerCarrot("dragonbone_block_carrot", "ate_carrotlegacy_dragonbone_block_carrot",
                Rarity.EPIC, true,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,18*20,1),
                        new MobEffectInstance(MobEffects.REGENERATION,13*20,1)));

        DRAGONSTEEL_FIRE_INGOT_CARROT = registerCarrot("dragonsteel_fire_ingot_carrot", "ate_carrotlegacy_dragonsteel_fire_ingot_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.FIRE_RESISTANCE,14*20,0),
                        new MobEffectInstance(MobEffects.DAMAGE_BOOST,10*20,0)));
        DRAGONSTEEL_FIRE_BLOCK_CARROT = registerCarrot("dragonsteel_fire_block_carrot", "ate_carrotlegacy_dragonsteel_fire_block_carrot",
                Rarity.EPIC, true,
                List.of(new MobEffectInstance(MobEffects.FIRE_RESISTANCE,20*20,1),
                        new MobEffectInstance(MobEffects.DAMAGE_BOOST,15*20,1)));

        DRAGONSTEEL_ICE_INGOT_CARROT = registerCarrot("dragonsteel_ice_ingot_carrot", "ate_carrotlegacy_dragonsteel_ice_ingot_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,12*20,0)));
        DRAGONSTEEL_ICE_BLOCK_CARROT = registerCarrot("dragonsteel_ice_block_carrot", "ate_carrotlegacy_dragonsteel_ice_block_carrot",
                Rarity.EPIC, true,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,18*20,1)));

        DRAGONSTEEL_LIGHTNING_INGOT_CARROT = registerCarrot("dragonsteel_lightning_ingot_carrot", "ate_carrotlegacy_dragonsteel_lightning_ingot_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.MOVEMENT_SPEED,10*20,0),
                        new MobEffectInstance(MobEffects.DIG_SPEED,8*20,0)));
        DRAGONSTEEL_LIGHTNING_BLOCK_CARROT = registerCarrot("dragonsteel_lightning_block_carrot", "ate_carrotlegacy_dragonsteel_lightning_block_carrot",
                Rarity.EPIC, true,
                List.of(new MobEffectInstance(MobEffects.MOVEMENT_SPEED,14*20,1),
                        new MobEffectInstance(MobEffects.DIG_SPEED,12*20,1)));

        FIRE_DRAGON_BLOOD_CARROT = registerCarrot("fire_dragon_blood_carrot", "ate_carrotlegacy_fire_dragon_blood_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.FIRE_RESISTANCE,16*20,0),
                        new MobEffectInstance(MobEffects.DAMAGE_BOOST,12*20,0)));

        ICE_DRAGON_BLOOD_CARROT = registerCarrot("ice_dragon_blood_carrot", "ate_carrotlegacy_ice_dragon_blood_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,14*20,0)));

        LIGHTNING_DRAGON_BLOOD_CARROT = registerCarrot("lightning_dragon_blood_carrot", "ate_carrotlegacy_lightning_dragon_blood_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.MOVEMENT_SPEED,14*20,0),
                        new MobEffectInstance(MobEffects.DIG_SPEED,10*20,0)));

        // --------非龙系 11根 --------
        CYCLOPS_EYE_CARROT = registerCarrot("cyclops_eye_carrot", "ate_carrotlegacy_cyclops_eye_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_BOOST,10*20,0),
                        new MobEffectInstance(MobEffects.LUCK,8*20,0)));

        DEATHWORM_TOOTH_CARROT = registerCarrot("deathworm_tooth_carrot", "ate_carrotlegacy_deathworm_tooth_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_BOOST,9*20,0),
                        new MobEffectInstance(MobEffects.DIG_SPEED,8*20,0)));

        GORGON_HEAD_CARROT = registerCarrot("gorgon_head_carrot", "ate_carrotlegacy_gorgon_head_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,11*20,0)));

        HIPPOCAMPUS_FIN_CARROT = registerCarrot("hippocampus_fin_carrot", "ate_carrotlegacy_hippocampus_fin_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.DOLPHINS_GRACE,14*20,0),
                        new MobEffectInstance(MobEffects.WATER_BREATHING,12*20,0)));

        HYDRA_HEART_CARROT = registerCarrot("hydra_heart_carrot", "ate_carrotlegacy_hydra_heart_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.REGENERATION,12*20,0),
                        new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,10*20,0)));

        SEA_SERPENT_TOOTH_CARROT = registerCarrot("sea_serpent_tooth_carrot", "ate_carrotlegacy_sea_serpent_tooth_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_BOOST,10*20,0),
                        new MobEffectInstance(MobEffects.WATER_BREATHING,12*20,0)));

        SIREN_TEAR_CARROT = registerCarrot("siren_tear_carrot", "ate_carrotlegacy_siren_tear_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.LUCK,12*20,0),
                        new MobEffectInstance(MobEffects.DOLPHINS_GRACE,10*20,0)));

        TROLL_SKULL_CARROT = registerCarrot("troll_skull_carrot", "ate_carrotlegacy_troll_skull_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,13*20,0)));

        SILVER_INGOT_CARROT = registerCarrot("silver_ingot_carrot", "ate_carrotlegacy_silver_ingot_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_BOOST,10*20,0)));
        SILVER_BLOCK_CARROT = registerCarrot("silver_block_carrot", "ate_carrotlegacy_silver_block_carrot",
                Rarity.EPIC, true,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_BOOST,16*20,1)));

        ModItems.CARROT_ITEMS.addAll(ICEANDFIRE_CARROT_LIST);
    }

    private static RegistryObject<Item> registerCarrot(String id, String nbtKey, Rarity rarity, boolean foil, List<MobEffectInstance> tempEffects) {
        RegistryObject<Item> obj = ICEANDFIRE_COMPAT_ITEMS.register(id, () ->
                new LegacyCarrotItem(new Item.Properties()
                        .food(ModFoods.CARROT_FOOD)
                        .rarity(rarity),
                        nbtKey, foil, tempEffects, Map.of()
                ));
        ICEANDFIRE_CARROT_LIST.add(obj);
        return obj;
    }
}
