package com.lazybones.carrotlegacy.compat.cataclysm;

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
 * 灾变 Cataclysm 联动
 * modid: cataclysm
 * 规则：仅 _ingot 后缀素材拥有普通+block附魔两套；其余素材仅普通版
 * 配方全部手写静态JSON，不在Java内构建
 */
public class CataclysmCompat {
    // ========= UUID 号段 6666 =========
    public static final UUID UUID_ABYSSAL_EGG_CARROT = UUID.fromString("66666666-6666-6666-6666-666666666601");
    public static final UUID UUID_ANCIENT_METAL_INGOT_CARROT = UUID.fromString("66666666-6666-6666-6666-666666666602");
    public static final UUID UUID_ANCIENT_METAL_BLOCK_CARROT = UUID.fromString("66666666-6666-6666-6666-666666666603");
    public static final UUID UUID_CURSIUM_INGOT_CARROT = UUID.fromString("66666666-6666-6666-6666-666666666604");
    public static final UUID UUID_CURSIUM_BLOCK_CARROT = UUID.fromString("66666666-6666-6666-6666-666666666605");
    public static final UUID UUID_ESSENCE_STORM_CARROT = UUID.fromString("66666666-6666-6666-6666-666666666606");
    public static final UUID UUID_GAUNTLET_GUARD_CARROT = UUID.fromString("66666666-6666-6666-6666-666666666607");
    public static final UUID UUID_IGNITIUM_INGOT_CARROT = UUID.fromString("66666666-6666-6666-6666-666666666608");
    public static final UUID UUID_IGNITIUM_BLOCK_CARROT = UUID.fromString("66666666-6666-6666-6666-666666666609");
    public static final UUID UUID_MONSTROUS_HORN_CARROT = UUID.fromString("66666666-6666-6666-6666-66666666660a");
    public static final UUID UUID_WITHERITE_INGOT_CARROT = UUID.fromString("66666666-6666-6666-6666-66666666660b");
    public static final UUID UUID_WITHERITE_BLOCK_CARROT = UUID.fromString("66666666-6666-6666-6666-66666666660c");

    public static final DeferredRegister<Item> CATACLYSM_ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, CarrotLegacy.MOD_ID);
    public static final List<RegistryObject<Item>> CATACLYSM_CARROT_LIST = new ArrayList<>();

    // ============ 物品声明 ============
    public static RegistryObject<Item> ABYSSAL_EGG_CARROT;
    public static RegistryObject<Item> ANCIENT_METAL_INGOT_CARROT;
    public static RegistryObject<Item> ANCIENT_METAL_BLOCK_CARROT;
    public static RegistryObject<Item> CURSIUM_INGOT_CARROT;
    public static RegistryObject<Item> CURSIUM_BLOCK_CARROT;
    public static RegistryObject<Item> ESSENCE_OF_THE_STORM_CARROT;
    public static RegistryObject<Item> GAUNTLET_OF_GUARD_CARROT;
    public static RegistryObject<Item> IGNITIUM_INGOT_CARROT;
    public static RegistryObject<Item> IGNITIUM_BLOCK_CARROT;
    public static RegistryObject<Item> MONSTROUS_HORN_CARROT;
    public static RegistryObject<Item> WITHERITE_INGOT_CARROT;
    public static RegistryObject<Item> WITHERITE_BLOCK_CARROT;

    public static void registerItems() {
        if (!CompatManager.isCataclysmLoaded()) {
            CarrotLegacy.LOGGER.info("Cataclysm not loaded, skip compat carrots.");
            return;
        }
        CarrotLegacy.LOGGER.info("Cataclysm detected, registering compat carrots.");

        // 深渊之卵胡萝卜
        ABYSSAL_EGG_CARROT = registerCarrot("abyssal_egg_carrot", "ate_carrotlegacy_abyssal_egg_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.WATER_BREATHING, 12*20, 0),
                        new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 10*20, 0)));

        // 远古金属锭 + 块
        ANCIENT_METAL_INGOT_CARROT = registerCarrot("ancient_metal_ingot_carrot", "ate_carrotlegacy_ancient_metal_ingot_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 10*20, 0),
                        new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 6*20, 0)));
        ANCIENT_METAL_BLOCK_CARROT = registerCarrot("ancient_metal_block_carrot", "ate_carrotlegacy_ancient_metal_block_carrot",
                Rarity.EPIC, true,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 16*20, 1),
                        new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 10*20, 1)));

        // 诅咒锭 + 块
        CURSIUM_INGOT_CARROT = registerCarrot("cursium_ingot_carrot", "ate_carrotlegacy_cursium_ingot_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 9*20, 0),
                        new MobEffectInstance(MobEffects.REGENERATION, 7*20, 0)));
        CURSIUM_BLOCK_CARROT = registerCarrot("cursium_block_carrot", "ate_carrotlegacy_cursium_block_carrot",
                Rarity.EPIC, true,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 14*20, 1),
                        new MobEffectInstance(MobEffects.REGENERATION, 11*20, 1)));

        // 风暴精华胡萝卜
        ESSENCE_OF_THE_STORM_CARROT = registerCarrot("essence_of_the_storm_carrot", "ate_carrotlegacy_essence_storm_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 12*20, 1),
                        new MobEffectInstance(MobEffects.DIG_SPEED, 10*20, 0)));

        // 守卫护手胡萝卜
        GAUNTLET_OF_GUARD_CARROT = registerCarrot("gauntlet_of_guard_carrot", "ate_carrotlegacy_gauntlet_guard_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 11*20, 1),
                        new MobEffectInstance(MobEffects.LUCK, 9*20, 0)));

        // 烈焰锭 + 块
        IGNITIUM_INGOT_CARROT = registerCarrot("ignitium_ingot_carrot", "ate_carrotlegacy_ignitium_ingot_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 13*20, 0),
                        new MobEffectInstance(MobEffects.DAMAGE_BOOST, 8*20, 0)));
        IGNITIUM_BLOCK_CARROT = registerCarrot("ignitium_block_carrot", "ate_carrotlegacy_ignitium_block_carrot",
                Rarity.EPIC, true,
                List.of(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 18*20, 1),
                        new MobEffectInstance(MobEffects.DAMAGE_BOOST, 13*20, 1)));

        // 恶魔之角胡萝卜
        MONSTROUS_HORN_CARROT = registerCarrot("monstrous_horn_carrot", "ate_carrotlegacy_monstrous_horn_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 12*20, 1),
                        new MobEffectInstance(MobEffects.ABSORPTION, 10*20, 1)));

        // 凋灵锭 + 块
        WITHERITE_INGOT_CARROT = registerCarrot("witherite_ingot_carrot", "ate_carrotlegacy_witherite_ingot_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 10*20, 0),
                        new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 8*20, 0)));
        WITHERITE_BLOCK_CARROT = registerCarrot("witherite_block_carrot", "ate_carrotlegacy_witherite_block_carrot",
                Rarity.EPIC, true,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 15*20, 1),
                        new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 12*20, 1)));

        ModItems.CARROT_ITEMS.addAll(CATACLYSM_CARROT_LIST);
    }

    private static RegistryObject<Item> registerCarrot(String id, String nbtKey, Rarity rarity, boolean foil, List<MobEffectInstance> tempEffects) {
        RegistryObject<Item> obj = CATACLYSM_ITEMS.register(id, () ->
                new LegacyCarrotItem(new Item.Properties()
                        .food(ModFoods.CARROT_FOOD)
                        .rarity(rarity),
                        nbtKey, foil, tempEffects, Map.of()
                ));
        CATACLYSM_CARROT_LIST.add(obj);
        return obj;
    }
}
