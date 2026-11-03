package com.lazybones.carrotlegacy.datagen.providers;

import com.lazybones.carrotlegacy.init.ModItems;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.function.BiConsumer;

public class ModChestLoot implements LootTableSubProvider {
    @Override
    public void generate(BiConsumer<ResourceLocation, LootTable.Builder> consumer) {

        LootTable.Builder carrotChestLoot = LootTable.lootTable()
                // 整体池子：有50%概率触发这个胡萝卜奖励池
                .withPool(LootPool.lootPool()
                        .setRolls(UniformGenerator.between(0, 1))
                        .when(LootItemRandomChanceCondition.randomChance(0.5F))

                        // 低阶附魔胡萝卜（煤炭/铜/铁）权重高，比较容易见到
                        .add(LootItem.lootTableItem(ModItems.ENCHANTED_COAL_CARROT.get()).setWeight(12).setQuality(1))
                        .add(LootItem.lootTableItem(ModItems.ENCHANTED_COPPER_CARROT.get()).setWeight(12).setQuality(1))
                        .add(LootItem.lootTableItem(ModItems.ENCHANTED_IRON_CARROT.get()).setWeight(10).setQuality(1))

                        // 中阶附魔胡萝卜（青金石 / 红石 / 紫水晶）中等权重
                        .add(LootItem.lootTableItem(ModItems.ENCHANTED_LAPIS_CARROT.get()).setWeight(8).setQuality(2))
                        .add(LootItem.lootTableItem(ModItems.ENCHANTED_REDSTONE_CARROT.get()).setWeight(8).setQuality(2))
                        .add(LootItem.lootTableItem(ModItems.ENCHANTED_AMETHYST_CARROT.get()).setWeight(7).setQuality(2))

                        // 高阶附魔胡萝卜（金/钻石/绿宝石）稀有
                        .add(LootItem.lootTableItem(ModItems.ENCHANTED_GOLDEN_CARROT.get()).setWeight(5).setQuality(3))
                        .add(LootItem.lootTableItem(ModItems.ENCHANTED_DIAMOND_CARROT.get()).setWeight(4).setQuality(3))
                        .add(LootItem.lootTableItem(ModItems.ENCHANTED_EMERALD_CARROT.get()).setWeight(4).setQuality(3))

                        // 天花板附魔胡萝卜：附魔下界合金胡萝卜，极其罕见
                        .add(LootItem.lootTableItem(ModItems.ENCHANTED_NETHERITE_CARROT.get()).setWeight(2).setQuality(4))

                        .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1)))
                );

        // 输出战利品表位置：carrotlegacy:chests/carrot_loot
        consumer.accept(ResourceLocation.fromNamespaceAndPath("carrotlegacy", "chests/carrot_loot"), carrotChestLoot);
    }
}
