package com.lazybones.carrotlegacy.datagen.providers;

import com.lazybones.carrotlegacy.CarrotLegacy;
import com.lazybones.carrotlegacy.init.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, CarrotLegacy.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        // =========普通矿物胡萝卜：直接用原版basicItem，ID和贴图同名=========
        basicItem(ModItems.COAL_CARROT.get());
        basicItem(ModItems.COPPER_CARROT.get());
        basicItem(ModItems.IRON_CARROT.get());
        basicItem(ModItems.LAPIS_CARROT.get());
        basicItem(ModItems.REDSTONE_CARROT.get());
        basicItem(ModItems.AMETHYST_CARROT.get());
        basicItem(ModItems.DIAMOND_CARROT.get());
        basicItem(ModItems.EMERALD_CARROT.get());
        basicItem(ModItems.NETHERITE_CARROT.get());

        // =========附魔矿物胡萝卜：复用普通版贴图=========
        reuseTextureItem(ModItems.ENCHANTED_COAL_CARROT.get(), "coal_carrot");
        reuseTextureItem(ModItems.ENCHANTED_COPPER_CARROT.get(), "copper_carrot");
        reuseTextureItem(ModItems.ENCHANTED_IRON_CARROT.get(), "iron_carrot");
        reuseTextureItem(ModItems.ENCHANTED_LAPIS_CARROT.get(), "lapis_carrot");
        reuseTextureItem(ModItems.ENCHANTED_REDSTONE_CARROT.get(), "redstone_carrot");
        reuseTextureItem(ModItems.ENCHANTED_AMETHYST_CARROT.get(), "amethyst_carrot");
        reuseTextureItem(ModItems.ENCHANTED_DIAMOND_CARROT.get(), "diamond_carrot");
        reuseTextureItem(ModItems.ENCHANTED_EMERALD_CARROT.get(), "emerald_carrot");
        reuseTextureItem(ModItems.ENCHANTED_NETHERITE_CARROT.get(), "netherite_carrot");

        // 模组内无该贴图，复用原版金胡萝卜贴图
        reuseTextureItem(ModItems.ENCHANTED_GOLDEN_CARROT.get(), mcLoc("item/golden_carrot"));

        // =========BOSS胡萝卜，贴图ID与物品ID一一对应，直接basicItem=========
        basicItem(ModItems.NETHER_STAR_CARROT.get());
        basicItem(ModItems.ECHO_SHARD_CARROT.get());
        basicItem(ModItems.DRAGON_EGG_CARROT.get());
        basicItem(ModItems.HEART_OF_THE_SEA_CARROT.get());
        basicItem(ModItems.OBSIDIAN_CARROT.get());
        basicItem(ModItems.CRYING_OBSIDIAN_CARROT.get());

        // =========特殊减速胡萝卜，贴图ID与物品ID一一对应=========
        basicItem(ModItems.SLOW_MOVE_CARROT.get());
        basicItem(ModItems.SLOW_SWIM_CARROT.get());

        // =========模组Logo，仅作创造标签图标=========
        basicItem(ModItems.CARROT_LEGACY_LOGO.get());
    }

    /**
     * 自定义工具：物品模型，但复用另一张纹理（附魔胡萝卜专用）
     * @param item 目标物品
     * @param textureName 复用的贴图文件名，不需要写路径
     */
    private void reuseTextureItem(Item item, String textureName){
        reuseTextureItem(item, modLoc("item/" + textureName));
    }

    /**
     * 自定义工具：物品模型，直接指定要复用的纹理位置（可跨命名空间，如原版贴图）
     */
    private void reuseTextureItem(Item item, ResourceLocation texture){
        // ✅1.20.1获取物品注册名
        ResourceLocation rl = ForgeRegistries.ITEMS.getKey(item);
        String itemPath = (rl != null) ? rl.getPath() : "unknown";

        singleTexture(itemPath,
                mcLoc("item/generated"),
                "layer0", texture);
    }
}
