package com.lazybones.carrotlegacy.compat.bomd;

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
 * Bosses Of Mass Destruction 祸乱鬼魅联动
 * 规则：
 * 1. 4个BOSS掉落素材，无ingot，全部单版本，无block、无foil发光
 * 2. 全部前期BOSS，统一削弱版四基础属性
 * 3. 配方走数据包JSON，条件 forge:mod_loaded=bosses_of_mass_destruction
 */
public class BossesOfMassDestructionCompat {
    //UUID
    public static final UUID UUID_ANCIENT_ANIMA_CARROT = UUID.fromString("f1000001-0000-0000-0000-000000000001");
    public static final UUID UUID_BLAZING_EYE_CARROT = UUID.fromString("f1000001-0000-0000-0000-000000000002");
    public static final UUID UUID_OBSIDIAN_HEART_CARROT = UUID.fromString("f1000001-0000-0000-0000-000000000003");
    public static final UUID UUID_VOID_THORN_CARROT = UUID.fromString("f1000001-0000-0000-0000-000000000004");

    public static final DeferredRegister<Item> BOMD_COMPAT_ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, CarrotLegacy.MOD_ID);
    public static final List<RegistryObject<Item>> BOMD_CARROT_LIST = new ArrayList<>();

    public static RegistryObject<Item> ANCIENT_ANIMA_CARROT;
    public static RegistryObject<Item> BLAZING_EYE_CARROT;
    public static RegistryObject<Item> OBSIDIAN_HEART_CARROT;
    public static RegistryObject<Item> VOID_THORN_CARROT;

    public static void registerItems() {
        if (!CompatManager.isBossesOfMassDestructionLoaded()) {
            CarrotLegacy.LOGGER.info("BossesOfMassDestruction not loaded, skip bomd compat carrots.");
            return;
        }
        CarrotLegacy.LOGGER.info("BossesOfMassDestruction detected, registering bomd compat carrots.");

        //远古灵骸
        ANCIENT_ANIMA_CARROT = registerCarrot("ancient_anima_carrot", "ate_carrotlegacy_ancient_anima_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.REGENERATION, 20 * 20, 1)));

        //焚眼
        BLAZING_EYE_CARROT = registerCarrot("blazing_eye_carrot", "ate_carrotlegacy_blazing_eye_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 25 * 20, 1),
                        new MobEffectInstance(MobEffects.DAMAGE_BOOST, 8 * 20, 0)));

        //黑曜石之心
        OBSIDIAN_HEART_CARROT = registerCarrot("obsidian_heart_carrot", "ate_carrotlegacy_obsidian_heart_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 20 * 20, 1)));

        //虚空棘刺
        VOID_THORN_CARROT = registerCarrot("void_thorn_carrot", "ate_carrotlegacy_void_thorn_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 20 * 20, 0),
                        new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 10 * 20, 0)));

        ModItems.CARROT_ITEMS.addAll(BOMD_CARROT_LIST);
    }

    private static RegistryObject<Item> registerCarrot(String id, String nbtKey, Rarity rarity, boolean foil, List<MobEffectInstance> tempEffects) {
        RegistryObject<Item> obj = BOMD_COMPAT_ITEMS.register(id, () ->
                new LegacyCarrotItem(new Item.Properties()
                        .food(ModFoods.CARROT_FOOD)
                        .rarity(rarity),
                        nbtKey, foil, tempEffects, Map.of()
                ));
        BOMD_CARROT_LIST.add(obj);
        return obj;
    }
}
