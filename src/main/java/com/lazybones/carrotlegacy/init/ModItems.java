package com.lazybones.carrotlegacy.init;

import com.lazybones.carrotlegacy.CarrotLegacy;
import com.lazybones.carrotlegacy.item.LegacyCarrotItem;
import com.lazybones.carrotlegacy.item.SlowCarrotItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, CarrotLegacy.MOD_ID);

    // 全部模组胡萝卜集合，给DataGen物品模型循环生成使用
    public static final List<RegistryObject<Item>> CARROT_ITEMS = new ArrayList<>();

    // ========================= 普通矿物胡萝卜 =========================
    public static final RegistryObject<Item> COAL_CARROT = registerCarrot("coal_carrot",
            "ate_mod_coal_carrot",
            ModFoods.COAL_CARROT_FOOD,
            Rarity.COMMON,
            false,
            List.of(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 3*20, 0)));

    public static final RegistryObject<Item> COPPER_CARROT = registerCarrot("copper_carrot",
            "ate_mod_copper_carrot",
            ModFoods.COPPER_CARROT_FOOD,
            Rarity.COMMON,
            false,
            List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 3*20, 0)));

    public static final RegistryObject<Item> IRON_CARROT = registerCarrot("iron_carrot",
            "ate_mod_iron_carrot",
            ModFoods.IRON_CARROT_FOOD,
            Rarity.COMMON,
            false,
            List.of(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 4*20, 0)));

    public static final RegistryObject<Item> LAPIS_CARROT = registerCarrot("lapis_carrot",
            "ate_mod_lapis_carrot",
            ModFoods.LAPIS_CARROT_FOOD,
            Rarity.COMMON,
            false,
            List.of(
                    new MobEffectInstance(MobEffects.LUCK, 4*20,0),
                    new MobEffectInstance(MobEffects.DIG_SPEED,5*20,0)
            ));

    public static final RegistryObject<Item> REDSTONE_CARROT = registerCarrot("redstone_carrot",
            "ate_mod_redstone_carrot",
            ModFoods.REDSTONE_CARROT_FOOD,
            Rarity.COMMON,
            false,
            List.of(
                    new MobEffectInstance(MobEffects.JUMP,5*20,0),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED,4*20,0)
            ));

    public static final RegistryObject<Item> AMETHYST_CARROT = registerCarrot("amethyst_carrot",
            "ate_mod_amethyst_carrot",
            ModFoods.AMETHYST_CARROT_FOOD,
            Rarity.COMMON,
            false,
            List.of(
                    new MobEffectInstance(MobEffects.WATER_BREATHING,6*20,0),
                    new MobEffectInstance(MobEffects.REGENERATION,4*20,0)
            ));

    public static final RegistryObject<Item> DIAMOND_CARROT = registerCarrot("diamond_carrot",
            "ate_mod_diamond_carrot",
            ModFoods.DIAMOND_CARROT_FOOD,
            Rarity.COMMON,
            false,
            List.of(
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,6*20,1),
                    new MobEffectInstance(MobEffects.REGENERATION,5*20,1)
            ));

    public static final RegistryObject<Item> EMERALD_CARROT = registerCarrot("emerald_carrot",
            "ate_mod_emerald_carrot",
            ModFoods.EMERALD_CARROT_FOOD,
            Rarity.RARE,
            false,
            List.of(
                    new MobEffectInstance(MobEffects.LUCK,4*20,0),
                    new MobEffectInstance(MobEffects.SATURATION,3*20,0)
            ));

    public static final RegistryObject<Item> NETHERITE_CARROT = registerCarrot("netherite_carrot",
            "ate_mod_netherite_carrot",
            ModFoods.NETHERITE_CARROT_FOOD,
            Rarity.RARE,
            false,
            List.of(
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,8*20,1),
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE,10*20,0)
            ));

    // ========================= 附魔矿物胡萝卜 glint=true EPIC =========================
    public static final RegistryObject<Item> ENCHANTED_GOLDEN_CARROT = registerCarrot("enchanted_golden_carrot",
            "ate_mod_enchanted_golden_carrot",
            ModFoods.ENCHANTED_GOLDEN_CARROT_FOOD,
            Rarity.EPIC,
            true,
            List.of(
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED,12*20,1),
                    new MobEffectInstance(MobEffects.ABSORPTION,2*60*20,0),
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE,3*60*20,0)
            ));

    public static final RegistryObject<Item> ENCHANTED_COAL_CARROT = registerCarrot("enchanted_coal_carrot",
            "ate_mod_enchanted_coal_carrot",
            ModFoods.ENCHANTED_COAL_CARROT_FOOD,
            Rarity.EPIC,
            true,
            List.of(
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE,8*20,0),
                    new MobEffectInstance(MobEffects.DIG_SPEED,6*20,0)
            ));

    public static final RegistryObject<Item> ENCHANTED_COPPER_CARROT = registerCarrot("enchanted_copper_carrot",
            "ate_mod_enchanted_copper_carrot",
            ModFoods.ENCHANTED_COPPER_CARROT_FOOD,
            Rarity.EPIC,
            true,
            List.of(
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,7*20,0),
                    new MobEffectInstance(MobEffects.ABSORPTION,2*60*20,0)
            ));

    public static final RegistryObject<Item> ENCHANTED_IRON_CARROT = registerCarrot("enchanted_iron_carrot",
            "ate_mod_enchanted_iron_carrot",
            ModFoods.ENCHANTED_IRON_CARROT_FOOD,
            Rarity.EPIC,
            true,
            List.of(
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,8*20,1),
                    new MobEffectInstance(MobEffects.ABSORPTION,2*60*20,0)
            ));

    public static final RegistryObject<Item> ENCHANTED_LAPIS_CARROT = registerCarrot("enchanted_lapis_carrot",
            "ate_mod_enchanted_lapis_carrot",
            ModFoods.ENCHANTED_LAPIS_CARROT_FOOD,
            Rarity.EPIC,
            true,
            List.of(
                    new MobEffectInstance(MobEffects.LUCK,8*20,1),
                    new MobEffectInstance(MobEffects.DIG_SPEED,7*20,1)
            ));

    public static final RegistryObject<Item> ENCHANTED_REDSTONE_CARROT = registerCarrot("enchanted_redstone_carrot",
            "ate_mod_enchanted_redstone_carrot",
            ModFoods.ENCHANTED_REDSTONE_CARROT_FOOD,
            Rarity.EPIC,
            true,
            List.of(
                    new MobEffectInstance(MobEffects.JUMP,10*20,1),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED,7*20,1)
            ));

    public static final RegistryObject<Item> ENCHANTED_AMETHYST_CARROT = registerCarrot("enchanted_amethyst_carrot",
            "ate_mod_enchanted_amethyst_carrot",
            ModFoods.ENCHANTED_AMETHYST_CARROT_FOOD,
            Rarity.EPIC,
            true,
            List.of(
                    new MobEffectInstance(MobEffects.WATER_BREATHING,12*20,0),
                    new MobEffectInstance(MobEffects.REGENERATION,8*20,1),
                    new MobEffectInstance(MobEffects.ABSORPTION,2*60*20,0)
            ));

    public static final RegistryObject<Item> ENCHANTED_DIAMOND_CARROT = registerCarrot("enchanted_diamond_carrot",
            "ate_mod_enchanted_diamond_carrot",
            ModFoods.ENCHANTED_DIAMOND_CARROT_FOOD,
            Rarity.EPIC,
            true,
            List.of(
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,10*20,2),
                    new MobEffectInstance(MobEffects.REGENERATION,8*20,2),
                    new MobEffectInstance(MobEffects.ABSORPTION,2*60*20,0),
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE,3*60*20,0)
            ));

    public static final RegistryObject<Item> ENCHANTED_EMERALD_CARROT = registerCarrot("enchanted_emerald_carrot",
            "ate_mod_enchanted_emerald_carrot",
            ModFoods.ENCHANTED_EMERALD_CARROT_FOOD,
            Rarity.EPIC,
            true,
            List.of(
                    new MobEffectInstance(MobEffects.LUCK,7*20,1),
                    new MobEffectInstance(MobEffects.SATURATION,7*20,1),
                    new MobEffectInstance(MobEffects.ABSORPTION,2*60*20,0)
            ));

    public static final RegistryObject<Item> ENCHANTED_NETHERITE_CARROT = registerCarrot("enchanted_netherite_carrot",
            "ate_mod_enchanted_netherite_carrot",
            ModFoods.ENCHANTED_NETHERITE_CARROT_FOOD,
            Rarity.EPIC,
            true,
            List.of(
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,12*20,2),
                    new MobEffectInstance(MobEffects.REGENERATION,10*20,2),
                    new MobEffectInstance(MobEffects.ABSORPTION,3*60*20,0),
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE,4*60*20,0)
            ));

    // ========================= BOSS素材胡萝卜（无附魔版本） =========================
    public static final RegistryObject<Item> NETHER_STAR_CARROT = registerCarrot("nether_star_carrot",
            "ate_mod_nether_star_carrot",
            ModFoods.NETHER_STAR_CARROT_FOOD,
            Rarity.RARE,
            false,
            List.of(
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE,10*20,0),
                    new MobEffectInstance(MobEffects.ABSORPTION,2*60*20,0)
            ));

    public static final RegistryObject<Item> ECHO_SHARD_CARROT = registerCarrot("echo_shard_carrot",
            "ate_mod_echo_shard_carrot",
            ModFoods.ECHO_SHARD_CARROT_FOOD,
            Rarity.RARE,
            false,
            List.of(
                    new MobEffectInstance(MobEffects.DIG_SPEED,8*20,1),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED,6*20,0)
            ));

    public static final RegistryObject<Item> DRAGON_EGG_CARROT = registerCarrot("dragon_egg_carrot",
            "ate_mod_dragon_egg_carrot",
            ModFoods.DRAGON_EGG_CARROT_FOOD,
            Rarity.RARE,
            false,
            List.of(
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,12*20,2),
                    new MobEffectInstance(MobEffects.REGENERATION,10*20,2),
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE,3*60*20,0)
            ));

    public static final RegistryObject<Item> HEART_OF_THE_SEA_CARROT = registerCarrot("heart_of_the_sea_carrot",
            "ate_mod_heart_of_the_sea_carrot",
            ModFoods.HEART_OF_THE_SEA_CARROT_FOOD,
            Rarity.RARE,
            false,
            List.of(
                    new MobEffectInstance(MobEffects.WATER_BREATHING,12*20,1),
                    new MobEffectInstance(MobEffects.NIGHT_VISION,12*20,1),
                    new MobEffectInstance(MobEffects.DIG_SPEED,8*20,1)
            ));


    /**
     * 统一注册工具方法，自动加入CARROT_ITEMS集合供DataGen使用
     */
    private static RegistryObject<Item> registerCarrot(String id,
                                                       String nbtKey,
                                                       net.minecraft.world.food.FoodProperties food,
                                                       Rarity rarity,
                                                       boolean glint,
                                                       List<MobEffectInstance> tempEffects){
        RegistryObject<Item> reg = ITEMS.register(id, () -> new LegacyCarrotItem(
                new Item.Properties()
                        .food(food)
                        .rarity(rarity),
                nbtKey,
                glint,
                tempEffects,
                Collections.emptyMap()
        ));
        CARROT_ITEMS.add(reg);
        return reg;
    }
    public static final RegistryObject<Item> OBSIDIAN_CARROT = registerCarrot("obsidian_carrot",
            "ate_mod_obsidian_carrot",
            ModFoods.OBSIDIAN_CARROT_FOOD,
            Rarity.RARE,
            false,
            List.of(
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,6*20,0),
                    new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN,3*20,0)
            ));

    public static final RegistryObject<Item> CRYING_OBSIDIAN_CARROT = registerCarrot("crying_obsidian_carrot",
            "ate_mod_crying_obsidian_carrot",
            ModFoods.CRYING_OBSIDIAN_CARROT_FOOD,
            Rarity.RARE,
            false,
            List.of(
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE,8*20,0),
                    new MobEffectInstance(MobEffects.NIGHT_VISION,10*20,0)
            ));

    // ========================= 特殊减速胡萝卜（每根都生效、可重复叠加） =========================
    public static final RegistryObject<Item> SLOW_MOVE_CARROT = ITEMS.register("slow_move_carrot",
            () -> new SlowCarrotItem(
                    new Item.Properties().food(ModFoods.SLOW_CARROT_FOOD).rarity(Rarity.COMMON),
                    false));

    public static final RegistryObject<Item> SLOW_SWIM_CARROT = ITEMS.register("slow_swim_carrot",
            () -> new SlowCarrotItem(
                    new Item.Properties().food(ModFoods.SLOW_CARROT_FOOD).rarity(Rarity.COMMON),
                    true));

    static {
        CARROT_ITEMS.add(SLOW_MOVE_CARROT);
        CARROT_ITEMS.add(SLOW_SWIM_CARROT);
    }

    // ========================= 模组Logo（仅作创造标签图标，不加入创造标签与CARROT_ITEMS） =========================
    public static final RegistryObject<Item> CARROT_LEGACY_LOGO = ITEMS.register("carrot_legacy_logo",
            () -> new Item(new Item.Properties()));
}
