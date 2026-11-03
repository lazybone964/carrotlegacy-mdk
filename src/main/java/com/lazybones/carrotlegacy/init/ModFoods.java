package com.lazybones.carrotlegacy.init;

import net.minecraft.world.food.FoodProperties;

public class ModFoods {
    // ---------------------- 普通矿物胡萝卜（基础档） hunger:4 sat:0.4 ----------------------
    public static final FoodProperties COAL_CARROT_FOOD = new FoodProperties.Builder().nutrition(4).saturationMod(0.4F).build();
    public static final FoodProperties COPPER_CARROT_FOOD = new FoodProperties.Builder().nutrition(4).saturationMod(0.4F).build();
    public static final FoodProperties IRON_CARROT_FOOD = new FoodProperties.Builder().nutrition(4).saturationMod(0.4F).build();
    public static final FoodProperties LAPIS_CARROT_FOOD = new FoodProperties.Builder().nutrition(4).saturationMod(0.4F).build();
    public static final FoodProperties REDSTONE_CARROT_FOOD = new FoodProperties.Builder().nutrition(4).saturationMod(0.4F).build();
    public static final FoodProperties AMETHYST_CARROT_FOOD = new FoodProperties.Builder().nutrition(4).saturationMod(0.4F).build();
    public static final FoodProperties DIAMOND_CARROT_FOOD = new FoodProperties.Builder().nutrition(4).saturationMod(0.4F).build();
    public static final FoodProperties EMERALD_CARROT_FOOD = new FoodProperties.Builder().nutrition(4).saturationMod(0.4F).build();
    public static final FoodProperties NETHERITE_CARROT_FOOD = new FoodProperties.Builder().nutrition(5).saturationMod(0.5F).build();

    // ---------------------- 附魔矿物胡萝卜（高阶档） hunger:6 sat:0.6 ----------------------
    public static final FoodProperties ENCHANTED_GOLDEN_CARROT_FOOD = new FoodProperties.Builder().nutrition(6).saturationMod(0.6F).build();
    public static final FoodProperties ENCHANTED_COAL_CARROT_FOOD = new FoodProperties.Builder().nutrition(6).saturationMod(0.6F).build();
    public static final FoodProperties ENCHANTED_COPPER_CARROT_FOOD = new FoodProperties.Builder().nutrition(6).saturationMod(0.6F).build();
    public static final FoodProperties ENCHANTED_IRON_CARROT_FOOD = new FoodProperties.Builder().nutrition(6).saturationMod(0.6F).build();
    public static final FoodProperties ENCHANTED_LAPIS_CARROT_FOOD = new FoodProperties.Builder().nutrition(6).saturationMod(0.6F).build();
    public static final FoodProperties ENCHANTED_REDSTONE_CARROT_FOOD = new FoodProperties.Builder().nutrition(6).saturationMod(0.6F).build();
    public static final FoodProperties ENCHANTED_AMETHYST_CARROT_FOOD = new FoodProperties.Builder().nutrition(6).saturationMod(0.6F).build();
    public static final FoodProperties ENCHANTED_DIAMOND_CARROT_FOOD = new FoodProperties.Builder().nutrition(6).saturationMod(0.6F).build();
    public static final FoodProperties ENCHANTED_EMERALD_CARROT_FOOD = new FoodProperties.Builder().nutrition(6).saturationMod(0.6F).build();
    public static final FoodProperties ENCHANTED_NETHERITE_CARROT_FOOD = new FoodProperties.Builder().nutrition(7).saturationMod(0.7F).build();

    // ---------------------- BOSS素材胡萝卜（顶级档） hunger:8 sat:0.8 ----------------------
    public static final FoodProperties NETHER_STAR_CARROT_FOOD = new FoodProperties.Builder().nutrition(8).saturationMod(0.8F).build();
    public static final FoodProperties HEART_OF_THE_SEA_CARROT_FOOD = new FoodProperties.Builder().nutrition(8).saturationMod(0.8F).build();
    public static final FoodProperties ECHO_SHARD_CARROT_FOOD = new FoodProperties.Builder().nutrition(8).saturationMod(0.8F).build();
    public static final FoodProperties DRAGON_EGG_CARROT_FOOD = new FoodProperties.Builder().nutrition(9).saturationMod(0.9F).build();
    // 黑曜石、哭泣黑曜石胡萝卜（BOSS素材档位 hunger8 sat0.8）
    public static final FoodProperties OBSIDIAN_CARROT_FOOD = new FoodProperties.Builder().nutrition(8).saturationMod(0.8F).build();
    public static final FoodProperties CRYING_OBSIDIAN_CARROT_FOOD = new FoodProperties.Builder().nutrition(8).saturationMod(0.8F).build();

    // 暮色森林联动胡萝卜通用食物（中档 hunger6 sat0.6）
    public static final FoodProperties CARROT_FOOD = new FoodProperties.Builder().nutrition(6).saturationMod(0.6F).build();

    // 特殊减速胡萝卜（基础档 hunger4 sat0.4）
    public static final FoodProperties SLOW_CARROT_FOOD = new FoodProperties.Builder().nutrition(4).saturationMod(0.4F).build();
}
