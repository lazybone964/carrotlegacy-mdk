package com.lazybones.carrotlegacy.compat.legendarymonsters;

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
 * LegendaryMonsters 传奇怪物联动
 * 规则：
 * 1. 3个真BOSS：air_rune / corrupted_soul / anchor_handle → 完整四基础属性
 * 2. 剩余10个小BOSS：削弱版四基础属性
 * 3. 全部素材无ingot，只有单版本，无block、无foil发光
 * 4. 特殊条件触发效果记TODO，本次只实现常驻属性
 */
public class LegendaryMonstersCompat {
    // UUID
    public static final UUID UUID_AIR_RUNE_CARROT = UUID.fromString("f0000001-0000-0000-0000-000000000001");
    public static final UUID UUID_CORRUPTED_SOUL_CARROT = UUID.fromString("f0000001-0000-0000-0000-000000000002");
    public static final UUID UUID_ANCHOR_HANDLE_CARROT = UUID.fromString("f0000001-0000-0000-0000-000000000003");
    public static final UUID UUID_CHORUS_CRYSTAL_CARROT = UUID.fromString("f0000001-0000-0000-0000-000000000004");
    public static final UUID UUID_CRYSTAL_OF_SANDSTORM_CARROT = UUID.fromString("f0000001-0000-0000-0000-000000000005");
    public static final UUID UUID_DINOSAUR_BONE_CARROT = UUID.fromString("f0000001-0000-0000-0000-000000000006");
    public static final UUID UUID_ENTITY_WARPER_CARROT = UUID.fromString("f0000001-0000-0000-0000-000000000007");
    public static final UUID UUID_LARGE_SHULKER_SHELL_CARROT = UUID.fromString("f0000001-0000-0000-0000-000000000008");
    public static final UUID UUID_LAVA_EATERS_SKIN_CARROT = UUID.fromString("f0000001-0000-0000-0000-000000000009");
    public static final UUID UUID_NATURE_CRYSTAL_LUSH_CARROT = UUID.fromString("f0000001-0000-0000-0000-00000000000a");
    public static final UUID UUID_PORTAL_SHARD_CARROT = UUID.fromString("f0000001-0000-0000-0000-00000000000b");
    public static final UUID UUID_PRIMAL_ICE_SHARD_CARROT = UUID.fromString("f0000001-0000-0000-0000-00000000000c");
    public static final UUID UUID_WITHERED_BONE_CARROT = UUID.fromString("f0000001-0000-0000-0000-00000000000d");

    public static final DeferredRegister<Item> LEGENDARY_MONSTERS_COMPAT_ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, CarrotLegacy.MOD_ID);
    public static final List<RegistryObject<Item>> LEGENDARY_MONSTERS_CARROT_LIST = new ArrayList<>();

    public static RegistryObject<Item> AIR_RUNE_CARROT;
    public static RegistryObject<Item> CORRUPTED_SOUL_CARROT;
    public static RegistryObject<Item> ANCHOR_HANDLE_CARROT;
    public static RegistryObject<Item> CHORUS_CRYSTAL_CARROT;
    public static RegistryObject<Item> CRYSTAL_OF_SANDSTORM_CARROT;
    public static RegistryObject<Item> DINOSAUR_BONE_CARROT;
    public static RegistryObject<Item> ENTITY_WARPER_CARROT;
    public static RegistryObject<Item> LARGE_SHULKER_SHELL_CARROT;
    public static RegistryObject<Item> LAVA_EATERS_SKIN_CARROT;
    public static RegistryObject<Item> NATURE_CRYSTAL_LUSH_CARROT;
    public static RegistryObject<Item> PORTAL_SHARD_CARROT;
    public static RegistryObject<Item> PRIMAL_ICE_SHARD_CARROT;
    public static RegistryObject<Item> WITHERED_BONE_CARROT;

    public static void registerItems() {
        if (!CompatManager.isLegendaryMonstersLoaded()) {
            CarrotLegacy.LOGGER.info("LegendaryMonsters not loaded, skip legendary monsters compat carrots.");
            return;
        }
        CarrotLegacy.LOGGER.info("LegendaryMonsters detected, registering compat carrots.");

        // 真BOSS组
        AIR_RUNE_CARROT = registerCarrot("air_rune_carrot", "ate_carrotlegacy_air_rune_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.LEVITATION, 12 * 20,1),
                        new MobEffectInstance(MobEffects.MOVEMENT_SPEED,12 * 20,1)));

        CORRUPTED_SOUL_CARROT = registerCarrot("corrupted_soul_carrot", "ate_carrotlegacy_corrupted_soul_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,14 * 20,2),
                        new MobEffectInstance(MobEffects.REGENERATION,14 * 20,1)));

        ANCHOR_HANDLE_CARROT = registerCarrot("anchor_handle_carrot", "ate_carrotlegacy_anchor_handle_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.ABSORPTION,14 * 20,2),
                        new MobEffectInstance(MobEffects.WITHER, 12 * 20,0)));

        // 小BOSS组
        CHORUS_CRYSTAL_CARROT = registerCarrot("chorus_crystal_carrot", "ate_carrotlegacy_chorus_crystal_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.MOVEMENT_SPEED,8*20,0)));

        CRYSTAL_OF_SANDSTORM_CARROT = registerCarrot("crystal_of_sandstorm_carrot", "ate_carrotlegacy_crystal_of_sandstorm_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.NIGHT_VISION,10*20,0),
                        new MobEffectInstance(MobEffects.MOVEMENT_SPEED,8*20,0)));

        DINOSAUR_BONE_CARROT = registerCarrot("dinosaur_bone_carrot", "ate_carrotlegacy_dinosaur_bone_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_BOOST,8*20,0)));

        ENTITY_WARPER_CARROT = registerCarrot("entity_warper_carrot", "ate_carrotlegacy_entity_warper_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.DIG_SPEED,8*20,0)));

        LARGE_SHULKER_SHELL_CARROT = registerCarrot("large_shulker_shell_carrot", "ate_carrotlegacy_large_shulker_shell_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.LEVITATION,8*20,0)));

        LAVA_EATERS_SKIN_CARROT = registerCarrot("lava_eaters_skin_carrot", "ate_carrotlegacy_lava_eaters_skin_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.FIRE_RESISTANCE,10*20,1)));

        NATURE_CRYSTAL_LUSH_CARROT = registerCarrot("nature_crystal_lush_carrot", "ate_carrotlegacy_nature_crystal_lush_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.REGENERATION,10*20,1)));

        PORTAL_SHARD_CARROT = registerCarrot("portal_shard_carrot", "ate_carrotlegacy_portal_shard_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.NIGHT_VISION,8*20,0)));

        PRIMAL_ICE_SHARD_CARROT = registerCarrot("primal_ice_shard_carrot", "ate_carrotlegacy_primal_ice_shard_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.MOVEMENT_SPEED,8*20,0)));

        WITHERED_BONE_CARROT = registerCarrot("withered_bone_carrot", "ate_carrotlegacy_withered_bone_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_BOOST,8*20,0)));

        ModItems.CARROT_ITEMS.addAll(LEGENDARY_MONSTERS_CARROT_LIST);
    }

    private static RegistryObject<Item> registerCarrot(String id, String nbtKey, Rarity rarity, boolean foil, List<MobEffectInstance> tempEffects) {
        RegistryObject<Item> obj = LEGENDARY_MONSTERS_COMPAT_ITEMS.register(id, () ->
                new LegacyCarrotItem(new Item.Properties()
                        .food(ModFoods.CARROT_FOOD)
                        .rarity(rarity),
                        nbtKey, foil, tempEffects, Map.of()
                ));
        LEGENDARY_MONSTERS_CARROT_LIST.add(obj);
        return obj;
    }
}
