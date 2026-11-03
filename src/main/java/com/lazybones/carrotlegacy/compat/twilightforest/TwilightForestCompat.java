package com.lazybones.carrotlegacy.compat.twilightforest;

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
 * 暮色森林联动
 * 规则：
 * 1. 骑士工具：knightmetal_sword / knightmetal_pickaxe
 * 2. 幻影骑士战利品原版ID：twilightforest:trophy
 * 3. 我方胡萝卜ID保持 phantom_knight_carrot 不变
 * 4. BOSS胡萝卜无附魔、无发光
 *
 * 说明：物品通过 DeferredRegister 在模组构造阶段条件注册；
 *      配方走数据包 JSON（见 src/main/resources/data/carrotlegacy/recipes/compat/twilight/），
 *      用 forge:conditional + forge:mod_loaded 条件包裹，暮色未加载时配方不生效。
 */
public class TwilightForestCompat {

    // ========= 暮色胡萝卜全局唯一UUID =========
    public static final UUID UUID_IRONWOOD_CARROT = UUID.fromString("22222222-2222-2222-2222-222222222201");
    public static final UUID UUID_ENC_IRONWOOD_CARROT = UUID.fromString("22222222-2222-2222-2222-222222222202");
    public static final UUID UUID_STEELLEAF_CARROT = UUID.fromString("22222222-2222-2222-2222-222222222203");
    public static final UUID UUID_ENC_STEELLEAF_CARROT = UUID.fromString("22222222-2222-2222-2222-222222222204");
    public static final UUID UUID_FIERY_CARROT = UUID.fromString("22222222-2222-2222-2222-222222222205");
    public static final UUID UUID_ENC_FIERY_CARROT = UUID.fromString("22222222-2222-2222-2222-222222222206");
    public static final UUID UUID_KNIGHTMETAL_CARROT = UUID.fromString("22222222-2222-2222-2222-222222222207");
    public static final UUID UUID_ENC_KNIGHTMETAL_CARROT = UUID.fromString("22222222-2222-2222-2222-222222222208");

    public static final UUID UUID_NAGA_CARROT = UUID.fromString("22222222-2222-2222-2222-222222222209");
    public static final UUID UUID_LICH_CARROT = UUID.fromString("22222222-2222-2222-2222-222222222210");
    public static final UUID UUID_HYDRA_CARROT = UUID.fromString("22222222-2222-2222-2222-222222222211");
    public static final UUID UUID_MINOTAUR_CARROT = UUID.fromString("22222222-2222-2222-2222-222222222212");
    public static final UUID UUID_PHANTOM_KNIGHT_CARROT = UUID.fromString("22222222-2222-2222-2222-222222222213");
    public static final UUID UUID_TWILIGHT_GHAST_CARROT = UUID.fromString("22222222-2222-2222-2222-222222222214");
    public static final UUID UUID_SNOW_YETI_CARROT = UUID.fromString("22222222-2222-2222-2222-222222222215");
    public static final UUID UUID_SNOW_QUEEN_CARROT = UUID.fromString("22222222-2222-2222-2222-222222222216");
    public static final UUID UUID_CLOUD_CARROT = UUID.fromString("22222222-2222-2222-2222-222222222217");

    public static final DeferredRegister<Item> TWILIGHT_COMPAT_ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, CarrotLegacy.MOD_ID);
    public static final List<RegistryObject<Item>> TWILIGHT_CARROT_LIST = new ArrayList<>();

    public static RegistryObject<Item> IRONWOOD_CARROT;
    public static RegistryObject<Item> ENCHANTED_IRONWOOD_CARROT;
    public static RegistryObject<Item> STEELLEAF_CARROT;
    public static RegistryObject<Item> ENCHANTED_STEELLEAF_CARROT;
    public static RegistryObject<Item> FIERY_CARROT;
    public static RegistryObject<Item> ENCHANTED_FIERY_CARROT;
    public static RegistryObject<Item> KNIGHTMETAL_CARROT;
    public static RegistryObject<Item> ENCHANTED_KNIGHTMETAL_CARROT;

    public static RegistryObject<Item> NAGA_CARROT;
    public static RegistryObject<Item> LICH_CARROT;
    public static RegistryObject<Item> HYDRA_CARROT;
    public static RegistryObject<Item> MINOTAUR_CARROT;
    public static RegistryObject<Item> PHANTOM_KNIGHT_CARROT;
    public static RegistryObject<Item> TWILIGHT_GHAST_CARROT;
    public static RegistryObject<Item> SNOW_YETI_CARROT;
    public static RegistryObject<Item> SNOW_QUEEN_CARROT;
    public static RegistryObject<Item> CLOUD_CARROT;

    /**
     * 在模组构造阶段调用，向 DeferredRegister 添加条目（早于 RegisterEvent 触发，保证能注册成功）。
     * 物品本身不依赖暮色森林的任何物品，仅按“暮色是否加载”决定是否注册。
     */
    public static void registerItems() {
        if (!CompatManager.isTwilightForestLoaded()) {
            CarrotLegacy.LOGGER.info("TwilightForest not loaded, skip twilight carrot compat.");
            return;
        }
        CarrotLegacy.LOGGER.info("TwilightForest detected, register twilight compat carrots.");

        // ==================矿物胡萝卜：普通+附魔 ==================
        IRONWOOD_CARROT = registerCarrot("ironwood_carrot", "ate_carrotlegacy_ironwood_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.DIG_SPEED, 6 * 20, 0), new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 4 * 20, 0)));
        ENCHANTED_IRONWOOD_CARROT = registerCarrot("enchanted_ironwood_carrot", "ate_carrotlegacy_ench_ironwood_carrot",
                Rarity.EPIC, true,
                List.of(new MobEffectInstance(MobEffects.DIG_SPEED, 10 * 20, 1), new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 7 * 20, 1)));

        STEELLEAF_CARROT = registerCarrot("steeleaf_carrot", "ate_carrotlegacy_steeleaf_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 7 * 20, 0), new MobEffectInstance(MobEffects.JUMP, 6 * 20, 0)));
        ENCHANTED_STEELLEAF_CARROT = registerCarrot("enchanted_steeleaf_carrot", "ate_carrotlegacy_ench_steeleaf_carrot",
                Rarity.EPIC, true,
                List.of(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 12 * 20, 1), new MobEffectInstance(MobEffects.JUMP, 10 * 20, 1)));

        FIERY_CARROT = registerCarrot("fiery_carrot", "ate_carrotlegacy_fiery_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 8 * 20, 0), new MobEffectInstance(MobEffects.DAMAGE_BOOST, 5 * 20, 0)));
        ENCHANTED_FIERY_CARROT = registerCarrot("enchanted_fiery_carrot", "ate_carrotlegacy_ench_fiery_carrot",
                Rarity.EPIC, true,
                List.of(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 15 * 20, 1), new MobEffectInstance(MobEffects.DAMAGE_BOOST, 9 * 20, 1)));

        KNIGHTMETAL_CARROT = registerCarrot("knightmetal_carrot", "ate_carrotlegacy_knightmetal_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 7 * 20, 0), new MobEffectInstance(MobEffects.DAMAGE_BOOST, 5 * 20, 0)));
        ENCHANTED_KNIGHTMETAL_CARROT = registerCarrot("enchanted_knightmetal_carrot", "ate_carrotlegacy_ench_knightmetal_carrot",
                Rarity.EPIC, true,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 12 * 20, 1), new MobEffectInstance(MobEffects.DAMAGE_BOOST, 8 * 20, 1)));

        // ================== BOSS胡萝卜，无附魔无发光 ==================
        NAGA_CARROT = registerCarrot("naga_carrot", "ate_carrotlegacy_naga_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 8 * 20, 0), new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 5 * 20, 0)));

        LICH_CARROT = registerCarrot("lich_carrot", "ate_carrotlegacy_lich_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.NIGHT_VISION, 12 * 20, 0), new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 8 * 20, 0)));

        HYDRA_CARROT = registerCarrot("hydra_carrot", "ate_carrotlegacy_hydra_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.REGENERATION, 10 * 20, 1), new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 8 * 20, 0)));

        MINOTAUR_CARROT = registerCarrot("minotaur_carrot", "ate_carrotlegacy_minotaur_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 9 * 20, 0), new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 6 * 20, 0)));

        PHANTOM_KNIGHT_CARROT = registerCarrot("phantom_knight_carrot", "ate_carrotlegacy_phantom_knight_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 9 * 20, 0), new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 6 * 20, 0)));

        TWILIGHT_GHAST_CARROT = registerCarrot("twilight_ghast_carrot", "ate_carrotlegacy_twilight_ghast_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 10 * 20, 1), new MobEffectInstance(MobEffects.SLOW_FALLING, 7 * 20, 0)));

        SNOW_YETI_CARROT = registerCarrot("snow_yeti_carrot", "ate_carrotlegacy_snow_yeti_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 7 * 20, 0)));

        SNOW_QUEEN_CARROT = registerCarrot("snow_queen_carrot", "ate_carrotlegacy_snow_queen_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.NIGHT_VISION, 8 * 20, 0)));

        CLOUD_CARROT = registerCarrot("cloud_carrot", "ate_carrotlegacy_cloud_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.SLOW_FALLING, 12 * 20, 0), new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 6 * 20, 0)));

        ModItems.CARROT_ITEMS.addAll(TWILIGHT_CARROT_LIST);
    }

    private static RegistryObject<Item> registerCarrot(String id, String nbtKey, Rarity rarity, boolean foil, List<MobEffectInstance> tempEffects) {
        RegistryObject<Item> obj = TWILIGHT_COMPAT_ITEMS.register(id, () ->
                new LegacyCarrotItem(new Item.Properties()
                        .food(ModFoods.CARROT_FOOD)
                        .rarity(rarity),
                        nbtKey, foil, tempEffects, Map.of()
                ));
        TWILIGHT_CARROT_LIST.add(obj);
        return obj;
    }
}
