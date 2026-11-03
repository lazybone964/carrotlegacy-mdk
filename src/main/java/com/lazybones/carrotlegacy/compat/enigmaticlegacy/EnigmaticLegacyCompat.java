package com.lazybones.carrotlegacy.compat.enigmaticlegacy;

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
 * 神秘遗物 Enigmatic Legacy 联动
 * modid: enigmaticlegacy
 * 【重要】配方全部手写静态JSON，不在Java内构建配方，规避DataGen/条件配方bug
 * 后续新增胡萝卜：1.新增UUID常量 2.registerItems内增加registerCarrot调用 3.后续补json、模型、lang、CarrotAttributeHelper bonus
 */
public class EnigmaticLegacyCompat {
    // ========= UUID 号段 3333 预留，后续新增继续往后累加 =========
    public static final UUID UUID_ETHERIUM_CARROT = UUID.fromString("33333333-3333-3333-3333-333333333301");
    public static final UUID UUID_ENC_ETHERIUM_CARROT = UUID.fromString("33333333-3333-3333-3333-333333333302");
    public static final UUID UUID_STARDUST_CARROT = UUID.fromString("33333333-3333-3333-3333-333333333303");
    public static final UUID UUID_ENC_STARDUST_CARROT = UUID.fromString("33333333-3333-3333-3333-333333333304");
    public static final UUID UUID_INFERNIUM_CARROT = UUID.fromString("33333333-3333-3333-3333-333333333305");
    public static final UUID UUID_ENC_INFERNIUM_CARROT = UUID.fromString("33333333-3333-3333-3333-333333333306");
    public static final UUID UUID_ARTIFACT_STONE_CARROT = UUID.fromString("33333333-3333-3333-3333-333333333307");
    public static final UUID UUID_SCROLL_CARROT = UUID.fromString("33333333-3333-3333-3333-333333333308");
    public static final UUID UUID_ANCIENT_TOME_CARROT = UUID.fromString("33333333-3333-3333-3333-333333333309");
    public static final UUID UUID_ELIXIR_CARROT = UUID.fromString("33333333-3333-3333-3333-33333333330a");
    public static final UUID UUID_COSMIC_ACCESSORY_CARROT = UUID.fromString("33333333-3333-3333-3333-33333333330b");

    // DeferredRegister容器
    public static final DeferredRegister<Item> ENIGMATIC_LEGACY_ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, CarrotLegacy.MOD_ID);
    // 收集列表，供给创造标签
    public static final List<RegistryObject<Item>> ENIGMATIC_CARROT_LIST = new ArrayList<>();

    // ============物品RegistryObject声明============
    // 基础材料款（普通+附魔）
    public static RegistryObject<Item> ETHERIUM_CARROT;
    public static RegistryObject<Item> ENCHANTED_ETHERIUM_CARROT;
    public static RegistryObject<Item> STARDUST_CARROT;
    public static RegistryObject<Item> ENCHANTED_STARDUST_CARROT;
    public static RegistryObject<Item> INFERNIUM_CARROT;
    public static RegistryObject<Item> ENCHANTED_INFERNIUM_CARROT;

    // 高阶遗物款（无附魔）
    public static RegistryObject<Item> ARTIFACT_STONE_CARROT;
    public static RegistryObject<Item> SCROLL_CARROT;
    public static RegistryObject<Item> ANCIENT_TOME_CARROT;
    public static RegistryObject<Item> ELIXIR_CARROT;
    public static RegistryObject<Item> COSMIC_ACCESSORY_CARROT;

    /**
     * 条件注册物品，仅当神秘遗物mod已加载才执行注册
     * 后续新增胡萝卜就在这个方法内继续追加registerCarrot调用
     */
    public static void registerItems() {
        if (!CompatManager.isEnigmaticLegacyLoaded()) {
            CarrotLegacy.LOGGER.info("Enigmatic Legacy not loaded, skip enigmatic legacy compat carrots.");
            return;
        }
        CarrotLegacy.LOGGER.info("Enigmatic Legacy detected, registering enigmatic legacy compat carrots.");

        // --------基础材料胡萝卜--------
        ETHERIUM_CARROT = registerCarrot("etherium_carrot", "ate_carrotlegacy_etherium_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 8*20, 0),
                        new MobEffectInstance(MobEffects.DAMAGE_BOOST, 6*20, 0)));

        ENCHANTED_ETHERIUM_CARROT = registerCarrot("enchanted_etherium_carrot", "ate_carrotlegacy_ench_etherium_carrot",
                Rarity.EPIC, true,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 12*20, 1),
                        new MobEffectInstance(MobEffects.DAMAGE_BOOST, 9*20, 1)));

        STARDUST_CARROT = registerCarrot("stardust_carrot", "ate_carrotlegacy_stardust_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.NIGHT_VISION, 10*20, 0),
                        new MobEffectInstance(MobEffects.LUCK, 6*20, 0)));

        ENCHANTED_STARDUST_CARROT = registerCarrot("enchanted_stardust_carrot", "ate_carrotlegacy_ench_stardust_carrot",
                Rarity.EPIC, true,
                List.of(new MobEffectInstance(MobEffects.NIGHT_VISION, 15*20, 0),
                        new MobEffectInstance(MobEffects.LUCK, 10*20, 1)));

        INFERNIUM_CARROT = registerCarrot("infernium_carrot", "ate_carrotlegacy_infernium_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 8*20, 0),
                        new MobEffectInstance(MobEffects.DAMAGE_BOOST, 6*20, 0)));

        ENCHANTED_INFERNIUM_CARROT = registerCarrot("enchanted_infernium_carrot", "ate_carrotlegacy_ench_infernium_carrot",
                Rarity.EPIC, true,
                List.of(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 15*20, 1),
                        new MobEffectInstance(MobEffects.DAMAGE_BOOST, 10*20, 1)));

        // --------高阶遗物胡萝卜（无附魔）--------
        ARTIFACT_STONE_CARROT = registerCarrot("artifact_stone_carrot", "ate_carrotlegacy_artifact_stone_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 10*20, 1),
                        new MobEffectInstance(MobEffects.REGENERATION, 8*20, 0)));

        SCROLL_CARROT = registerCarrot("scroll_carrot", "ate_carrotlegacy_scroll_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.LUCK, 12*20, 1),
                        new MobEffectInstance(MobEffects.DIG_SPEED, 10*20, 1)));

        ANCIENT_TOME_CARROT = registerCarrot("ancient_tome_carrot", "ate_carrotlegacy_ancient_tome_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.NIGHT_VISION, 12*20, 0),
                        new MobEffectInstance(MobEffects.LUCK, 8*20, 0)));

        ELIXIR_CARROT = registerCarrot("elixir_carrot", "ate_carrotlegacy_elixir_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.REGENERATION, 12*20, 1),
                        new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 8*20, 0)));

        COSMIC_ACCESSORY_CARROT = registerCarrot("cosmic_accessory_carrot", "ate_carrotlegacy_cosmic_accessory_carrot",
                Rarity.EPIC, true,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 15 * 20, 1),
                        new MobEffectInstance(MobEffects.DAMAGE_BOOST, 12 * 20, 1),
                        new MobEffectInstance(MobEffects.REGENERATION, 10 * 20, 0),
                        new MobEffectInstance(MobEffects.LUCK, 10 * 20, 1)));

        // 全部加入列表，供给创造标签；只有mod加载才会走到这里
        ModItems.CARROT_ITEMS.addAll(ENIGMATIC_CARROT_LIST);
    }

    /**
     * 统一注册胡萝卜工具方法；以后新增直接调用这个
     */
    private static RegistryObject<Item> registerCarrot(String id, String nbtKey, Rarity rarity, boolean foil, List<MobEffectInstance> tempEffects) {
        RegistryObject<Item> obj = ENIGMATIC_LEGACY_ITEMS.register(id, () ->
                new LegacyCarrotItem(new Item.Properties()
                        .food(ModFoods.CARROT_FOOD)
                        .rarity(rarity),
                        nbtKey, foil, tempEffects, Map.of()
                ));
        ENIGMATIC_CARROT_LIST.add(obj);
        return obj;
    }
}
