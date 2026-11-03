package com.lazybones.carrotlegacy.compat.meetyourfight;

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
 * Meet Your Fight 迎战强敌联动
 * 模板来源：TwilightForestCompat
 * 规则：
 * 1. 4个BOSS掉落物，无ingot，全部普通版，无block附魔版本
 * 2. 沼泽巨颌怪、敲钟人：压低基础四属性；女爵、罗莎琳用标准BOSS四属性
 * 3. 全部Rarity.EPIC，无发光foil=false
 * 4. 配方使用数据包JSON，条件 forge:mod_loaded=meetyourfight
 */
public class MeetYourFightCompat {
    // UUID
    public static final UUID UUID_MOSSY_TOOTH_CARROT = UUID.fromString("d0000001-0000-0000-0000-000000000001");
    public static final UUID UUID_PHANTOPLASM_CARROT = UUID.fromString("d0000002-0000-0000-0000-000000000001");
    public static final UUID UUID_FORTUNES_FAVOR_CARROT = UUID.fromString("d0000003-0000-0000-0000-000000000001");
    public static final UUID UUID_VIOLET_BLOOM_CARROT = UUID.fromString("d0000004-0000-0000-0000-000000000001");

    public static final DeferredRegister<Item> MEETYOURFIGHT_COMPAT_ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, CarrotLegacy.MOD_ID);
    public static final List<RegistryObject<Item>> MEETYOURFIGHT_CARROT_LIST = new ArrayList<>();

    //物品声明
    public static RegistryObject<Item> MOSSY_TOOTH_CARROT;
    public static RegistryObject<Item> PHANTOPLASM_CARROT;
    public static RegistryObject<Item> FORTUNES_FAVOR_CARROT;
    public static RegistryObject<Item> VIOLET_BLOOM_CARROT;

    public static void registerItems() {
        if (!CompatManager.isMeetYourFightLoaded()) {
            CarrotLegacy.LOGGER.info("MeetYourFight not loaded, skip meetyourfight compat carrots.");
            return;
        }
        CarrotLegacy.LOGGER.info("MeetYourFight detected, registering meetyourfight compat carrots.");

        //沼泽巨颌怪 苔藓巨牙
        MOSSY_TOOTH_CARROT = registerCarrot("mossy_tooth_carrot", "ate_carrotlegacy_mossy_tooth_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 8*20,0),
                        new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,6*20,0)));
        //敲钟人 幽魂质
        PHANTOPLASM_CARROT = registerCarrot("phantoplasm_carrot", "ate_carrotlegacy_phantoplasm_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.INVISIBILITY,7*20,0),
                        new MobEffectInstance(MobEffects.MOVEMENT_SPEED,6*20,0)));
        //女爵 命运眷顾
        FORTUNES_FAVOR_CARROT = registerCarrot("fortunes_favor_carrot", "ate_carrotlegacy_fortunes_favor_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.LUCK,12*20,1),
                        new MobEffectInstance(MobEffects.DAMAGE_BOOST,9*20,0)));
        //罗莎琳 紫罗兰绽花
        VIOLET_BLOOM_CARROT = registerCarrot("violet_bloom_carrot", "ate_carrotlegacy_violet_bloom_carrot",
                Rarity.EPIC, false,
                List.of(new MobEffectInstance(MobEffects.DAMAGE_BOOST,10*20,1),
                        new MobEffectInstance(MobEffects.MOVEMENT_SPEED,8*20,0)));

        ModItems.CARROT_ITEMS.addAll(MEETYOURFIGHT_CARROT_LIST);
    }

    private static RegistryObject<Item> registerCarrot(String id, String nbtKey, Rarity rarity, boolean foil, List<MobEffectInstance> tempEffects) {
        RegistryObject<Item> obj = MEETYOURFIGHT_COMPAT_ITEMS.register(id, () ->
                new LegacyCarrotItem(new Item.Properties()
                        .food(ModFoods.CARROT_FOOD)
                        .rarity(rarity),
                        nbtKey, foil, tempEffects, Map.of()
                ));
        MEETYOURFIGHT_CARROT_LIST.add(obj);
        return obj;
    }
}
