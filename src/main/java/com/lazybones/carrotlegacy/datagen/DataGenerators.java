package com.lazybones.carrotlegacy.datagen;

import com.lazybones.carrotlegacy.datagen.providers.*;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = com.lazybones.carrotlegacy.CarrotLegacy.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DataGenerators {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();

        boolean runClient = event.includeClient();
        boolean runServer = event.includeServer();

        // 客户端：物品模型 + 独立英文/中文语言文件
        generator.addProvider(runClient, new ModItemModelProvider(packOutput, existingFileHelper));
        generator.addProvider(runClient, new ModLanguageENProvider(packOutput));
        generator.addProvider(runClient, new ModLanguageZHProvider(packOutput));

        // 服务端：配方、战利品表
        generator.addProvider(runServer, new ModRecipeProvider(packOutput));
        generator.addProvider(runServer, ModLootTableProvider.create(packOutput));
    }
}
