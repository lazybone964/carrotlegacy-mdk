package com.lazybones.carrotlegacy.compat;

import net.minecraftforge.fml.ModList;

public class CompatManager {
    public static boolean TWILIGHT_FOREST_LOADED;
    public static boolean ICE_AND_FIRE_LOADED;
    public static boolean CATACLYSM_LOADED;
    public static boolean ENIGMATIC_LEGACY_LOADED;
    // ========= 星月核心 celestial_core =========
    public static boolean CELESTIAL_CORE_LOADED;
    public static boolean L2complements_LOADED;
    public static boolean MEETYOURFIGHT_LOADED;
    public static boolean AQUACULTURE2_LOADED;
    // 新增字段
    public static boolean LEGENDARY_MONSTERS_LOADED;
    //新增字段
    public static boolean BOSSES_OF_MASS_DESTRUCTION_LOADED;
    //新增字段
    public static boolean MOWZIESMOBS_LOADED;
    public static boolean EEEABSMOBS_LOADED;
    // 莱特兰-恶意 l2hostility
    public static boolean L2HOSTILITY_LOADED;
    // 诡厄巫法 goety
    public static boolean GOETY_LOADED;
    public static void init() {
        TWILIGHT_FOREST_LOADED = ModList.get().isLoaded("twilightforest");
        ICE_AND_FIRE_LOADED = ModList.get().isLoaded("iceandfire");
        CATACLYSM_LOADED = ModList.get().isLoaded("cataclysm");
        ENIGMATIC_LEGACY_LOADED = ModList.get().isLoaded("enigmaticlegacy");
        CELESTIAL_CORE_LOADED = ModList.get().isLoaded("celestial_core");
        L2complements_LOADED = ModList.get().isLoaded("l2complements");
        MEETYOURFIGHT_LOADED = ModList.get().isLoaded("meetyourfight");
        AQUACULTURE2_LOADED = ModList.get().isLoaded("aquaculture");
        LEGENDARY_MONSTERS_LOADED = ModList.get().isLoaded("legendary_monsters");
        BOSSES_OF_MASS_DESTRUCTION_LOADED = ModList.get().isLoaded("bosses_of_mass_destruction");
        MOWZIESMOBS_LOADED = ModList.get().isLoaded("mowziesmobs");
        EEEABSMOBS_LOADED = ModList.get().isLoaded("eeeabsmobs");
        L2HOSTILITY_LOADED = ModList.get().isLoaded("l2hostility");
        GOETY_LOADED = ModList.get().isLoaded("goety");
    }

    public static boolean isTwilightForestLoaded() { return TWILIGHT_FOREST_LOADED; }
    public static boolean isIceAndFireLoaded() { return ICE_AND_FIRE_LOADED; }
    public static boolean isCataclysmLoaded() { return CATACLYSM_LOADED; }
    public static boolean isEnigmaticLegacyLoaded() { return ENIGMATIC_LEGACY_LOADED; }
    public static boolean isCelestialCoreLoaded() { return CELESTIAL_CORE_LOADED; }
    public static boolean isL2complementsLoaded() { return L2complements_LOADED; }
    public static boolean isMeetYourFightLoaded() { return MEETYOURFIGHT_LOADED; }
    public static boolean isAquaculture2Loaded() { return AQUACULTURE2_LOADED; }
    public static boolean isLegendaryMonstersLoaded() { return LEGENDARY_MONSTERS_LOADED; }
    public static boolean isBossesOfMassDestructionLoaded() { return BOSSES_OF_MASS_DESTRUCTION_LOADED; }
    public static boolean isMowziesMobsLoaded() { return MOWZIESMOBS_LOADED; }
    public static boolean isEeeabsMobsLoaded() { return EEEABSMOBS_LOADED; }
    public static boolean isL2hostilityLoaded() { return L2HOSTILITY_LOADED; }
    public static boolean isGoetyLoaded() { return GOETY_LOADED; }
}
