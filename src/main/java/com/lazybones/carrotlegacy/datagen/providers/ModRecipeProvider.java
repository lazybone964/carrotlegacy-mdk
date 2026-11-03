package com.lazybones.carrotlegacy.datagen.providers;

import com.lazybones.carrotlegacy.init.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.function.Consumer;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(PackOutput output) {
        super(output);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> consumer) {
        // =========普通矿物胡萝卜 【有序九宫格：中心胡萝卜，外圈8原料】 =========
        shaped3x3Ring(consumer, RecipeCategory.FOOD, ModItems.COAL_CARROT.get(), Items.CARROT, Items.COAL);
        shaped3x3Ring(consumer, RecipeCategory.FOOD, ModItems.COPPER_CARROT.get(), Items.CARROT, Items.COPPER_INGOT);
        shaped3x3Ring(consumer, RecipeCategory.FOOD, ModItems.IRON_CARROT.get(), Items.CARROT, Items.IRON_INGOT);
        shaped3x3Ring(consumer, RecipeCategory.FOOD, ModItems.LAPIS_CARROT.get(), Items.CARROT, Items.LAPIS_LAZULI);
        shaped3x3Ring(consumer, RecipeCategory.FOOD, ModItems.REDSTONE_CARROT.get(), Items.CARROT, Items.REDSTONE);
        shaped3x3Ring(consumer, RecipeCategory.FOOD, ModItems.AMETHYST_CARROT.get(), Items.CARROT, Items.AMETHYST_SHARD);
        shaped3x3Ring(consumer, RecipeCategory.FOOD, ModItems.DIAMOND_CARROT.get(), Items.CARROT, Items.DIAMOND);
        shaped3x3Ring(consumer, RecipeCategory.FOOD, ModItems.EMERALD_CARROT.get(), Items.CARROT, Items.EMERALD);
        shaped3x3Ring(consumer, RecipeCategory.FOOD, ModItems.NETHERITE_CARROT.get(), Items.CARROT, Items.NETHERITE_INGOT);

        // =========附魔矿物胡萝卜 中心胡萝卜，外圈8个对应方块 =========
        shaped3x3Ring(consumer, RecipeCategory.FOOD, ModItems.ENCHANTED_GOLDEN_CARROT.get(), Items.CARROT, Items.GOLD_BLOCK);
        shaped3x3Ring(consumer, RecipeCategory.FOOD, ModItems.ENCHANTED_COAL_CARROT.get(), Items.CARROT, Items.COAL_BLOCK);
        shaped3x3Ring(consumer, RecipeCategory.FOOD, ModItems.ENCHANTED_COPPER_CARROT.get(), Items.CARROT, Items.COPPER_BLOCK);
        shaped3x3Ring(consumer, RecipeCategory.FOOD, ModItems.ENCHANTED_IRON_CARROT.get(), Items.CARROT, Items.IRON_BLOCK);
        shaped3x3Ring(consumer, RecipeCategory.FOOD, ModItems.ENCHANTED_LAPIS_CARROT.get(), Items.CARROT, Items.LAPIS_BLOCK);
        shaped3x3Ring(consumer, RecipeCategory.FOOD, ModItems.ENCHANTED_REDSTONE_CARROT.get(), Items.CARROT, Items.REDSTONE_BLOCK);
        shaped3x3Ring(consumer, RecipeCategory.FOOD, ModItems.ENCHANTED_AMETHYST_CARROT.get(), Items.CARROT, Items.AMETHYST_BLOCK);
        shaped3x3Ring(consumer, RecipeCategory.FOOD, ModItems.ENCHANTED_DIAMOND_CARROT.get(), Items.CARROT, Items.DIAMOND_BLOCK);
        shaped3x3Ring(consumer, RecipeCategory.FOOD, ModItems.ENCHANTED_EMERALD_CARROT.get(), Items.CARROT, Items.EMERALD_BLOCK);
        shaped3x3Ring(consumer, RecipeCategory.FOOD, ModItems.ENCHANTED_NETHERITE_CARROT.get(), Items.CARROT, Items.NETHERITE_BLOCK);

        // =========BOSS素材胡萝卜，中心胡萝卜，外圈8个BOSS掉落物 =========
        shaped3x3Ring(consumer, RecipeCategory.FOOD, ModItems.NETHER_STAR_CARROT.get(), Items.CARROT, Items.NETHER_STAR);
        shaped3x3Ring(consumer, RecipeCategory.FOOD, ModItems.ECHO_SHARD_CARROT.get(), Items.CARROT, Items.ECHO_SHARD);
        shaped3x3Ring(consumer, RecipeCategory.FOOD, ModItems.DRAGON_EGG_CARROT.get(), Items.CARROT, Items.DRAGON_EGG);
        shaped3x3Ring(consumer, RecipeCategory.FOOD, ModItems.OBSIDIAN_CARROT.get(), Items.CARROT, Items.OBSIDIAN);
        shaped3x3Ring(consumer, RecipeCategory.FOOD, ModItems.CRYING_OBSIDIAN_CARROT.get(), Items.CARROT, Items.CRYING_OBSIDIAN);
        // 迟缓胡萝卜
        shaped3x3Ring(consumer, RecipeCategory.FOOD, ModItems.SLOW_MOVE_CARROT.get(), Items.CARROT, Items.FERMENTED_SPIDER_EYE);
        // 滞水胡萝卜
        shaped3x3Ring(consumer, RecipeCategory.FOOD, ModItems.SLOW_SWIM_CARROT.get(), Items.CARROT, Items.SCUTE);
    }

    /**
     * 【有序配方】3×3环绕环形合成
     * pattern:
     * AAA
     * A#A
     * AAA
     * A = 外圈8个ringItem；# = 中心centerItem
     * 必须严格摆放：中心格子放胡萝卜，外圈8格放材料，其他格子必须空，否则不能合成
     */
    private static void shaped3x3Ring(Consumer<FinishedRecipe> consumer,
                                      RecipeCategory category,
                                      Item result,
                                      Item centerItem,
                                      Item ringItem) {
        ResourceLocation ringRl = ForgeRegistries.ITEMS.getKey(ringItem);
        String unlockName = "has_" + (ringRl != null ? ringRl.getPath() : "unknown");

        ShapedRecipeBuilder builder = ShapedRecipeBuilder.shaped(category, result)
                .pattern("AAA")
                .pattern("A#A")
                .pattern("AAA")
                .define('A', ringItem)
                .define('#', centerItem)
                .unlockedBy(unlockName, has(ringItem));

        builder.save(consumer);
    }
}
