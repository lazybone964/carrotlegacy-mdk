package com.lazybones.carrotlegacy.compat.celestialcore;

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
 * 星月核心 celestial_core 联动
 * modid: celestial_core
 * 规则：
 *  仅3个锭拥有【普通版+附魔发光版】：
 *      guardian_ocean_ingot / sakura_steel / virtual_gold_ingot
 *  其余素材只做普通版本，无附魔；
 *  贴图使用星月素材换色；配方全部手写静态JSON，不在Java构建配方。
 */
public class CelestialCoreCompat {
    // ========= UUID号段 5555 =========
    public static final UUID UUID_DEATH_ESSENCE_CARROT          = UUID.fromString("55555555-5555-5555-5555-555555555501");
    public static final UUID UUID_EARTH_CORE_CARROT             = UUID.fromString("55555555-5555-5555-5555-555555555502");
    public static final UUID UUID_FIRE_ESSENCE_CARROT           = UUID.fromString("55555555-5555-5555-5555-555555555503");
    public static final UUID UUID_GUARDIAN_OCEAN_INGOT_CARROT   = UUID.fromString("55555555-5555-5555-5555-555555555504");
    public static final UUID UUID_GUARDIAN_OCEAN_BLOCK_CARROT   = UUID.fromString("55555555-5555-5555-5555-555555555505");
    public static final UUID UUID_HEART_FRAGMENT_CARROT          = UUID.fromString("55555555-5555-5555-5555-555555555506");
    public static final UUID UUID_LIGHT_FRAGMENT_CARROT         = UUID.fromString("55555555-5555-5555-5555-555555555507");
    public static final UUID UUID_MIDNIGHT_FRAGMENT_CARROT       = UUID.fromString("55555555-5555-5555-5555-555555555508");
    public static final UUID UUID_OCEAN_ESSENCE_CARROT           = UUID.fromString("55555555-5555-5555-5555-555555555509");
    public static final UUID UUID_PURE_NETHER_STAR_CARROT        = UUID.fromString("55555555-5555-5555-5555-55555555550a");
    public static final UUID UUID_SAKURA_FRAGMENT_CARROT         = UUID.fromString("55555555-5555-5555-5555-55555555550b");
    public static final UUID UUID_SAKURA_STEEL_CARROT            = UUID.fromString("55555555-5555-5555-5555-55555555550c");
    public static final UUID UUID_SAKURA_STEEL_BLOCK_CARROT     = UUID.fromString("55555555-5555-5555-5555-55555555550d");
    public static final UUID UUID_SHULKER_SCRAP_CARROT           = UUID.fromString("55555555-5555-5555-5555-55555555550e");
    public static final UUID UUID_SOARING_WINGS_CARROT           = UUID.fromString("55555555-5555-5555-5555-55555555550f");
    public static final UUID UUID_THE_END_DUST_CARROT            = UUID.fromString("55555555-5555-5555-5555-555555555510");
    public static final UUID UUID_VIRTUAL_GOLD_INGOT_CARROT      = UUID.fromString("55555555-5555-5555-5555-555555555511");
    public static final UUID UUID_VIRTUAL_GOLD_BLOCK_CARROT      = UUID.fromString("55555555-5555-5555-5555-555555555512");
    public static final UUID UUID_WARDEN_SCLERITE_CARROT         = UUID.fromString("55555555-5555-5555-5555-555555555513");


    public static final DeferredRegister<Item> CELESTIAL_CORE_ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, CarrotLegacy.MOD_ID);
    public static final List<RegistryObject<Item>> CELESTIAL_CARROT_LIST = new ArrayList<>();

    // ============物品声明 ============
    public static RegistryObject<Item> DEATH_ESSENCE_CARROT;
    public static RegistryObject<Item> EARTH_CORE_CARROT;
    public static RegistryObject<Item> FIRE_ESSENCE_CARROT;
    public static RegistryObject<Item> GUARDIAN_OCEAN_INGOT_CARROT;
    public static RegistryObject<Item> GUARDIAN_OCEAN_BLOCK_CARROT;
    public static RegistryObject<Item> HEART_FRAGMENT_CARROT;
    public static RegistryObject<Item> LIGHT_FRAGMENT_CARROT;
    public static RegistryObject<Item> MIDNIGHT_FRAGMENT_CARROT;
    public static RegistryObject<Item> OCEAN_ESSENCE_CARROT;
    public static RegistryObject<Item> PURE_NETHER_STAR_CARROT;
    public static RegistryObject<Item> SAKURA_FRAGMENT_CARROT;
    public static RegistryObject<Item> SAKURA_STEEL_CARROT;
    public static RegistryObject<Item> SAKURA_STEEL_BLOCK_CARROT;
    public static RegistryObject<Item> SHULKER_SCRAP_CARROT;
    public static RegistryObject<Item> SOARING_WINGS_CARROT;
    public static RegistryObject<Item> THE_END_DUST_CARROT;
    public static RegistryObject<Item> VIRTUAL_GOLD_INGOT_CARROT;
    public static RegistryObject<Item> VIRTUAL_GOLD_BLOCK_CARROT;
    public static RegistryObject<Item> WARDEN_SCLERITE_CARROT;


    public static void registerItems() {
        if (!CompatManager.isCelestialCoreLoaded()) {
            CarrotLegacy.LOGGER.info("Celestial Core not loaded, skip compat carrots.");
            return;
        }
        CarrotLegacy.LOGGER.info("Celestial Core detected, registering compat carrots.");

        DEATH_ESSENCE_CARROT = registerCarrot("death_essence_carrot", "ate_carrotlegacy_death_essence_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 10*20,1), new MobEffectInstance(MobEffects.WITHER,8*20,0)));

        EARTH_CORE_CARROT = registerCarrot("earth_core_carrot", "ate_carrotlegacy_earth_core_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,12*20,1), new MobEffectInstance(MobEffects.DIG_SLOWDOWN,6*20,0)));

        FIRE_ESSENCE_CARROT = registerCarrot("fire_essence_carrot", "ate_carrotlegacy_fire_essence_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.FIRE_RESISTANCE,12*20,0), new MobEffectInstance(MobEffects.DAMAGE_BOOST,8*20,0)));

        // -------- 海洋守卫锭 普通 + 附魔发光版 --------
        GUARDIAN_OCEAN_INGOT_CARROT = registerCarrot("guardian_ocean_ingot_carrot", "ate_carrotlegacy_guardian_ocean_ingot_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.WATER_BREATHING,12*20,0), new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,8*20,0)));
        GUARDIAN_OCEAN_BLOCK_CARROT = registerCarrot("guardian_ocean_block_carrot", "ate_carrotlegacy_guardian_ocean_block_carrot",
                Rarity.EPIC, true,
                List.of(new MobEffectInstance(MobEffects.WATER_BREATHING,18*20,1), new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,12*20,1)));

        HEART_FRAGMENT_CARROT = registerCarrot("heart_fragment_carrot", "ate_carrotlegacy_heart_fragment_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.REGENERATION,10*20,1), new MobEffectInstance(MobEffects.ABSORPTION,12*20,1)));

        LIGHT_FRAGMENT_CARROT = registerCarrot("light_fragment_carrot", "ate_carrotlegacy_light_fragment_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.NIGHT_VISION,15*20,0), new MobEffectInstance(MobEffects.LUCK,10*20,1)));

        MIDNIGHT_FRAGMENT_CARROT = registerCarrot("midnight_fragment_carrot", "ate_carrotlegacy_midnight_fragment_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.INVISIBILITY,10*20,0), new MobEffectInstance(MobEffects.NIGHT_VISION,12*20,0)));

        OCEAN_ESSENCE_CARROT = registerCarrot("ocean_essence_carrot", "ate_carrotlegacy_ocean_essence_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.WATER_BREATHING,15*20,0), new MobEffectInstance(MobEffects.DOLPHINS_GRACE,10*20,0)));

        PURE_NETHER_STAR_CARROT = registerCarrot("pure_nether_star_carrot", "ate_carrotlegacy_pure_nether_star_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,12*20,1), new MobEffectInstance(MobEffects.FIRE_RESISTANCE,15*20,1)));

        SAKURA_FRAGMENT_CARROT = registerCarrot("sakura_fragment_carrot", "ate_carrotlegacy_sakura_fragment_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.MOVEMENT_SPEED,12*20,1), new MobEffectInstance(MobEffects.LUCK,8*20,0)));

        // -------- 樱花钢 普通 + 附魔发光版 --------
        SAKURA_STEEL_CARROT = registerCarrot("sakura_steel_carrot", "ate_carrotlegacy_sakura_steel_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,10*20,0), new MobEffectInstance(MobEffects.DIG_SPEED,8*20,0)));
        SAKURA_STEEL_BLOCK_CARROT = registerCarrot("sakura_steel_block_carrot", "ate_carrotlegacy_sakura_steel_block_carrot",
                Rarity.EPIC, true,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,14*20,1), new MobEffectInstance(MobEffects.DIG_SPEED,12*20,1)));

        SHULKER_SCRAP_CARROT = registerCarrot("shulker_scrap_carrot", "ate_carrotlegacy_shulker_scrap_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.SLOW_FALLING,12*20,0), new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,8*20,0)));

        SOARING_WINGS_CARROT = registerCarrot("soaring_wings_carrot", "ate_carrotlegacy_soaring_wings_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.SLOW_FALLING,15*20,0), new MobEffectInstance(MobEffects.MOVEMENT_SPEED,10*20,1)));

        THE_END_DUST_CARROT = registerCarrot("the_end_dust_carrot", "ate_carrotlegacy_the_end_dust_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.LEVITATION,6*20,0), new MobEffectInstance(MobEffects.DAMAGE_BOOST,8*20,0)));

        // -------- 虚金锭 普通 + 附魔发光版 --------
        VIRTUAL_GOLD_INGOT_CARROT = registerCarrot("virtual_gold_ingot_carrot", "ate_carrotlegacy_virtual_gold_ingot_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.LUCK,10*20,1), new MobEffectInstance(MobEffects.DAMAGE_BOOST,8*20,0)));
        VIRTUAL_GOLD_BLOCK_CARROT = registerCarrot("virtual_gold_block_carrot", "ate_carrotlegacy_virtual_gold_block_carrot",
                Rarity.EPIC, true,
                List.of(new MobEffectInstance(MobEffects.LUCK,14*20,2), new MobEffectInstance(MobEffects.DAMAGE_BOOST,12*20,1)));

        WARDEN_SCLERITE_CARROT = registerCarrot("warden_sclerite_carrot", "ate_carrotlegacy_warden_sclerite_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,12*20,2), new MobEffectInstance(MobEffects.REGENERATION,10*20,0)));


        ModItems.CARROT_ITEMS.addAll(CELESTIAL_CARROT_LIST);
    }

    private static RegistryObject<Item> registerCarrot(String id, String nbtKey, Rarity rarity, boolean foil, List<MobEffectInstance> tempEffects) {
        RegistryObject<Item> obj = CELESTIAL_CORE_ITEMS.register(id, () ->
                new LegacyCarrotItem(new Item.Properties()
                        .food(ModFoods.CARROT_FOOD)
                        .rarity(rarity),
                        nbtKey, foil, tempEffects, Map.of()
                ));
        CELESTIAL_CARROT_LIST.add(obj);
        return obj;
    }
}
