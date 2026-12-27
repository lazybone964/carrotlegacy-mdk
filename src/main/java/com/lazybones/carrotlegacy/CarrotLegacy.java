package com.lazybones.carrotlegacy;

import com.lazybones.carrotlegacy.compat.CompatManager;
import com.lazybones.carrotlegacy.compat.aquaculture2.Aquaculture2Compat;
import com.lazybones.carrotlegacy.compat.bomd.BossesOfMassDestructionCompat;
import com.lazybones.carrotlegacy.compat.cataclysm.CataclysmCompat;
import com.lazybones.carrotlegacy.compat.celestialcore.CelestialCoreCompat;
import com.lazybones.carrotlegacy.compat.eeeabsmobs.EeeabsMobsCompat;
import com.lazybones.carrotlegacy.compat.enigmaticlegacy.EnigmaticLegacyCompat;
import com.lazybones.carrotlegacy.compat.goety.GoetyCompat;
import com.lazybones.carrotlegacy.compat.iceandfire.IceAndFireCompat;
import com.lazybones.carrotlegacy.compat.l2complements.L2complementsCompat;
import com.lazybones.carrotlegacy.compat.l2hostility.L2hostilityCompat;
import com.lazybones.carrotlegacy.compat.legendarymonsters.LegendaryMonstersCompat;
import com.lazybones.carrotlegacy.compat.meetyourfight.MeetYourFightCompat;
import com.lazybones.carrotlegacy.compat.mowziesmobs.MowziesMobsCompat;
import com.lazybones.carrotlegacy.compat.twilightforest.TwilightForestCompat;
import com.lazybones.carrotlegacy.event.ModEvents;
import com.lazybones.carrotlegacy.init.ModAttributes;
import com.lazybones.carrotlegacy.init.ModCreativeTabs;
import com.lazybones.carrotlegacy.init.ModItems;
import com.lazybones.carrotlegacy.util.CarrotAttributeHelper;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(CarrotLegacy.MOD_ID)
public class CarrotLegacy {
    public static final String MOD_ID = "carrotlegacy";
    public static final String MOD_NAME = "Carrot Legacy";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_NAME);

    public CarrotLegacy(FMLJavaModLoadingContext context) {
        IEventBus modBus = context.getModEventBus();
        // 模组生命周期事件
        modBus.addListener(this::commonSetup);
        modBus.addListener(this::clientSetup);
        modBus.addListener(this::gatherData); // DataGen预留入口

        // 原版DeferredRegister注册
        ModItems.ITEMS.register(modBus);
        ModAttributes.ATTRIBUTES.register(modBus);
        ModCreativeTabs.CREATIVE_TABS.register(modBus);

        // ========= 暮色森林联动：先初始化联动标记，再注册 DeferredRegister 容器与条目 =========
        CompatManager.init();
        TwilightForestCompat.TWILIGHT_COMPAT_ITEMS.register(modBus);
        TwilightForestCompat.registerItems();

        // ========= 神秘遗物联动：同样注册 DeferredRegister 容器与条目（否则物品永不注册、创造栏不可见） =========
        EnigmaticLegacyCompat.ENIGMATIC_LEGACY_ITEMS.register(modBus);
        EnigmaticLegacyCompat.registerItems();
        // ========= 星月核心联动 =========
        CelestialCoreCompat.CELESTIAL_CORE_ITEMS.register(modBus);
        CelestialCoreCompat.registerItems();
        // ========= 灾变 Cataclysm 联动 =========
        CataclysmCompat.CATACLYSM_ITEMS.register(modBus);
        CataclysmCompat.registerItems();
        // ========= IceAndFire 冰火传说联动 =========
        IceAndFireCompat.ICEANDFIRE_COMPAT_ITEMS.register(modBus);
        IceAndFireCompat.registerItems();
        L2complementsCompat.l2complements_COMPAT_ITEMS.register(modBus);
        L2complementsCompat.registerItems();
        MeetYourFightCompat.MEETYOURFIGHT_COMPAT_ITEMS.register(modBus);
        MeetYourFightCompat.registerItems();
        Aquaculture2Compat.AQUACULTURE2_COMPAT_ITEMS.register(modBus);
        Aquaculture2Compat.registerItems();
        LegendaryMonstersCompat.LEGENDARY_MONSTERS_COMPAT_ITEMS.register(modBus);
        LegendaryMonstersCompat.registerItems();
        BossesOfMassDestructionCompat.BOMD_COMPAT_ITEMS.register(modBus);
        BossesOfMassDestructionCompat.registerItems();
        MowziesMobsCompat.MOWZIESMOBS_COMPAT_ITEMS.register(modBus);
        MowziesMobsCompat.registerItems();
        EeeabsMobsCompat.EEEABSMOBS_COMPAT_ITEMS.register(modBus);
        EeeabsMobsCompat.registerItems();
        // ========= 莱特兰-恶意 l2hostility 联动 =========
        L2hostilityCompat.L2HOSTILITY_COMPAT_ITEMS.register(modBus);
        L2hostilityCompat.registerItems();
        // ========= 诡厄巫法 goety 联动 =========
        GoetyCompat.GOETY_COMPAT_ITEMS.register(modBus);
        GoetyCompat.registerItems();
        // 全局事件总线
        MinecraftForge.EVENT_BUS.register(ModEvents.class);
    }

    // 通用初始化（服务端+客户端）
    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            // 构建属性表并生成/补全配置文件 config/carrotlegacy-bonuses.toml
            CarrotAttributeHelper.initConfig();
            LOGGER.info("Carrot Legacy successfully loaded.");
        });
    }

    // 客户端单独初始化
    private void clientSetup(final FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            // 后续Tooltip、物品渲染相关客户端代码放这里
        });
    }

    // ========= DataGen 预留接口（空壳，Provider类写在 datagen 文件夹内） =========
    private void gatherData(GatherDataEvent event) {
        // 这里只预留入口，具体生成代码全部放到 com.lazybones.carrotlegacy.datagen.*
    }
}
