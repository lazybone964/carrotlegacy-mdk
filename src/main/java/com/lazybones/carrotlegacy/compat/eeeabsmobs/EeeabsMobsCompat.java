package com.lazybones.carrotlegacy.compat.eeeabsmobs;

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
 * EEEAB's Mobs 联动
 * modid: eeeabsmobs
 * 3素材，无ingot，仅普通版本，无附魔版
 */
public class EeeabsMobsCompat {
    public static final UUID UUID_CHAIN_GEAR = UUID.fromString("f3000001-0000-0000-0000-000000000001");
    public static final UUID UUID_GUARDIAN_CORE = UUID.fromString("f3000001-0000-0000-0000-000000000002");
    public static final UUID UUID_GUARDIAN_CUBE = UUID.fromString("f3000001-0000-0000-0000-000000000003");

    public static final DeferredRegister<Item> EEEABSMOBS_COMPAT_ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, CarrotLegacy.MOD_ID);
    public static final List<RegistryObject<Item>> EEEABSMOBS_CARROT_LIST = new ArrayList<>();

    public static RegistryObject<Item> CHAIN_GEAR_CARROT;
    public static RegistryObject<Item> GUARDIAN_CORE_CARROT;
    public static RegistryObject<Item> GUARDIAN_CUBE_CARROT;

    public static void registerItems() {
        if (!CompatManager.isEeeabsMobsLoaded()) {
            CarrotLegacy.LOGGER.info("EeeabsMobs not loaded, skip compat carrots.");
            return;
        }
        CarrotLegacy.LOGGER.info("EeeabsMobs detected, registering carrots.");

        CHAIN_GEAR_CARROT = registerCarrot("chain_gear_carrot", "ate_carrotlegacy_chain_gear_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.DIG_SPEED, 20 * 20, 1)));

        GUARDIAN_CORE_CARROT = registerCarrot("guardian_core_carrot", "ate_carrotlegacy_guardian_core_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.REGENERATION, 22 * 20, 1)));

        GUARDIAN_CUBE_CARROT = registerCarrot("guardian_cube_carrot", "ate_carrotlegacy_guardian_cube_carrot",
                Rarity.RARE, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 20 * 20, 1)));

        ModItems.CARROT_ITEMS.addAll(EEEABSMOBS_CARROT_LIST);
    }

    private static RegistryObject<Item> registerCarrot(String id, String nbtKey, Rarity rarity, boolean foil, List<MobEffectInstance> tempEffects) {
        RegistryObject<Item> obj = EEEABSMOBS_COMPAT_ITEMS.register(id, () ->
                new LegacyCarrotItem(new Item.Properties()
                        .food(ModFoods.CARROT_FOOD)
                        .rarity(rarity),
                        nbtKey, foil, tempEffects, Map.of()
                ));
        EEEABSMOBS_CARROT_LIST.add(obj);
        return obj;
    }
}
