package com.lazybones.carrotlegacy.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.lazybones.carrotlegacy.CarrotLegacy;
import com.lazybones.carrotlegacy.compat.aquaculture2.Aquaculture2Compat;
import com.lazybones.carrotlegacy.compat.bomd.BossesOfMassDestructionCompat;
import com.lazybones.carrotlegacy.compat.celestialcore.CelestialCoreCompat;
import com.lazybones.carrotlegacy.compat.eeeabsmobs.EeeabsMobsCompat;
import com.lazybones.carrotlegacy.compat.goety.GoetyCompat;
import com.lazybones.carrotlegacy.compat.l2complements.L2complementsCompat;
import com.lazybones.carrotlegacy.compat.l2hostility.L2hostilityCompat;
import com.lazybones.carrotlegacy.compat.legendarymonsters.LegendaryMonstersCompat;
import com.lazybones.carrotlegacy.compat.meetyourfight.MeetYourFightCompat;
import com.lazybones.carrotlegacy.compat.mowziesmobs.MowziesMobsCompat;
import com.lazybones.carrotlegacy.init.ModAttributes;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.fml.common.Mod;
import com.lazybones.carrotlegacy.compat.twilightforest.TwilightForestCompat;
import net.minecraft.world.entity.ai.attributes.Attributes;
import com.lazybones.carrotlegacy.compat.enigmaticlegacy.EnigmaticLegacyCompat;
import com.lazybones.carrotlegacy.compat.cataclysm.CataclysmCompat;
import com.lazybones.carrotlegacy.compat.iceandfire.IceAndFireCompat;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Mod.EventBusSubscriber
public class CarrotAttributeHelper {

    // 属性注册完成前解析RegistryObject会为空，因此首次使用时才构建属性表
    private static Map<String, CarrotBonusEntry> carrotBonusMapInstance;

    private static Map<String, CarrotBonusEntry> carrotBonusMap() {
        if (carrotBonusMapInstance == null) {
            carrotBonusMapInstance = createCarrotBonusMap();
        }
        return carrotBonusMapInstance;
    }

    //UUID定义
    public static final UUID UUID_GOLDEN_CARROT = UUID.fromString("11111111-1111-1111-1111-111111111111");
    public static final UUID UUID_ENCHANTED_GOLDEN_CARROT = UUID.fromString("11111111-1111-1111-1111-111111111112");
    public static final UUID UUID_COAL_CARROT = UUID.fromString("11111111-1111-1111-1111-111111111113");
    public static final UUID UUID_ENCHANTED_COAL_CARROT = UUID.fromString("11111111-1111-1111-1111-111111111114");
    public static final UUID UUID_COPPER_CARROT = UUID.fromString("11111111-1111-1111-1111-111111111115");
    public static final UUID UUID_ENCHANTED_COPPER_CARROT = UUID.fromString("11111111-1111-1111-1111-111111111116");
    public static final UUID UUID_IRON_CARROT = UUID.fromString("11111111-1111-1111-1111-111111111117");
    public static final UUID UUID_ENCHANTED_IRON_CARROT = UUID.fromString("11111111-1111-1111-1111-111111111118");
    public static final UUID UUID_LAPIS_CARROT = UUID.fromString("11111111-1111-1111-1111-111111111119");
    public static final UUID UUID_ENCHANTED_LAPIS_CARROT = UUID.fromString("11111111-1111-1111-1111-11111111111a");
    public static final UUID UUID_REDSTONE_CARROT = UUID.fromString("11111111-1111-1111-1111-11111111111b");
    public static final UUID UUID_ENCHANTED_REDSTONE_CARROT = UUID.fromString("11111111-1111-1111-1111-11111111111c");
    public static final UUID UUID_AMETHYST_CARROT = UUID.fromString("11111111-1111-1111-1111-11111111111d");
    public static final UUID UUID_ENCHANTED_AMETHYST_CARROT = UUID.fromString("11111111-1111-1111-1111-11111111111e");
    public static final UUID UUID_DIAMOND_CARROT = UUID.fromString("11111111-1111-1111-1111-11111111111f");
    public static final UUID UUID_ENCHANTED_DIAMOND_CARROT = UUID.fromString("11111111-1111-1111-1111-111111111120");
    public static final UUID UUID_EMERALD_CARROT = UUID.fromString("11111111-1111-1111-1111-111111111121");
    public static final UUID UUID_ENCHANTED_EMERALD_CARROT = UUID.fromString("11111111-1111-1111-1111-111111111122");
    public static final UUID UUID_NETHERITE_CARROT = UUID.fromString("11111111-1111-1111-1111-111111111123");
    public static final UUID UUID_ENCHANTED_NETHERITE_CARROT = UUID.fromString("11111111-1111-1111-1111-111111111124");
    // --------UUID常量区追加----------
    public static final UUID UUID_NETHER_STAR_CARROT = UUID.fromString("11111111-1111-1111-1111-111111111125");
    public static final UUID UUID_ECHO_SHARD_CARROT = UUID.fromString("11111111-1111-1111-1111-111111111126");
    public static final UUID UUID_DRAGON_EGG_CARROT = UUID.fromString("11111111-1111-1111-1111-111111111127");
    public static final UUID UUID_HEART_OF_THE_SEA_CARROT = UUID.fromString("11111111-1111-1111-1111-111111111128");
    public static final UUID UUID_OBSIDIAN_CARROT = UUID.fromString("11111111-1111-1111-1111-111111111129");
    public static final UUID UUID_CRYING_OBSIDIAN_CARROT = UUID.fromString("11111111-1111-1111-1111-11111111112a");

    // -------- 莱特兰-恶意 联动（静态属性部分，c0000001 段 04~24）----------
    public static final UUID UUID_L2H_CHAOS_INGOT = UUID.fromString("c0000001-0000-0000-0000-000000000004");
    public static final UUID UUID_L2H_MIRACLE_INGOT = UUID.fromString("c0000001-0000-0000-0000-000000000005");
    public static final UUID UUID_L2H_MIRACLE_POWDER = UUID.fromString("c0000001-0000-0000-0000-000000000006");
    public static final UUID UUID_L2H_HOSTILITY_ESSENCE = UUID.fromString("c0000001-0000-0000-0000-000000000007");
    public static final UUID UUID_L2H_CHAOS_BLOCK = UUID.fromString("c0000001-0000-0000-0000-000000000008");
    public static final UUID UUID_L2H_MIRACLE_BLOCK = UUID.fromString("c0000001-0000-0000-0000-000000000009");
    public static final UUID UUID_L2H_REGENERATE = UUID.fromString("c0000001-0000-0000-0000-00000000000a");
    public static final UUID UUID_L2H_PROTECTION = UUID.fromString("c0000001-0000-0000-0000-00000000000b");
    public static final UUID UUID_L2H_SPEEDY = UUID.fromString("c0000001-0000-0000-0000-00000000000c");
    public static final UUID UUID_L2H_TANK = UUID.fromString("c0000001-0000-0000-0000-00000000000d");
    public static final UUID UUID_L2H_WITHERING = UUID.fromString("c0000001-0000-0000-0000-00000000000e");
    public static final UUID UUID_L2H_FIERY = UUID.fromString("c0000001-0000-0000-0000-00000000000f");
    public static final UUID UUID_L2H_DRAIN = UUID.fromString("c0000001-0000-0000-0000-000000000010");
    public static final UUID UUID_L2H_REFLECT = UUID.fromString("c0000001-0000-0000-0000-000000000011");
    public static final UUID UUID_L2H_DEMENTOR = UUID.fromString("c0000001-0000-0000-0000-000000000012");
    public static final UUID UUID_L2H_DISPELLING = UUID.fromString("c0000001-0000-0000-0000-000000000013");
    public static final UUID UUID_L2H_FREEZING = UUID.fromString("c0000001-0000-0000-0000-000000000014");
    public static final UUID UUID_L2H_ADAPTIVE = UUID.fromString("c0000001-0000-0000-0000-000000000015");
    public static final UUID UUID_L2H_CORROSION = UUID.fromString("c0000001-0000-0000-0000-000000000016");
    public static final UUID UUID_L2H_EROSION = UUID.fromString("c0000001-0000-0000-0000-000000000017");
    public static final UUID UUID_L2H_UNDYING = UUID.fromString("c0000001-0000-0000-0000-000000000018");
    public static final UUID UUID_L2H_CURSED = UUID.fromString("c0000001-0000-0000-0000-000000000019");
    public static final UUID UUID_L2H_SOUL_BURNER = UUID.fromString("c0000001-0000-0000-0000-00000000001a");
    public static final UUID UUID_L2H_GRAVITY = UUID.fromString("c0000001-0000-0000-0000-00000000001b");
    public static final UUID UUID_L2H_BLINDNESS = UUID.fromString("c0000001-0000-0000-0000-00000000001c");
    public static final UUID UUID_L2H_WEAKNESS = UUID.fromString("c0000001-0000-0000-0000-00000000001d");
    public static final UUID UUID_L2H_LEVITATION = UUID.fromString("c0000001-0000-0000-0000-00000000001e");
    public static final UUID UUID_L2H_MOONWALK = UUID.fromString("c0000001-0000-0000-0000-00000000001f");
    public static final UUID UUID_L2H_NAUSEA = UUID.fromString("c0000001-0000-0000-0000-000000000020");
    public static final UUID UUID_L2H_POISON = UUID.fromString("c0000001-0000-0000-0000-000000000021");
    public static final UUID UUID_L2H_SLOWNESS = UUID.fromString("c0000001-0000-0000-0000-000000000022");

    private static Map<String, CarrotBonusEntry> createCarrotBonusMap() {
        // 使用LinkedHashMap保持定义顺序，生成的配置文件按胡萝卜顺序排列，便于查阅
        Map<String, CarrotBonusEntry> map = new java.util.LinkedHashMap<>();
        //原版金胡萝卜
        map.put("ate_vanilla_golden_carrot", new CarrotBonusEntry()
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                        CarrotConfig.mod(UUID_GOLDEN_CARROT, "golden_carrot_speed", 0.10D, AttributeModifier.Operation.MULTIPLY_BASE)));

        //附魔金胡萝卜
        map.put("ate_mod_enchanted_golden_carrot", new CarrotBonusEntry()
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                        CarrotConfig.mod(UUID_ENCHANTED_GOLDEN_CARROT, "ench_gold_carrot_speed", 0.16D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,
                        CarrotConfig.mod(UUID_ENCHANTED_GOLDEN_CARROT, "ench_gold_carrot_attack", 0.10D, AttributeModifier.Operation.MULTIPLY_BASE)));

        //煤炭胡萝卜【修改为使用自定义挖掘倍率】
        map.put("ate_mod_coal_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_MINING_SPEED_PERCENT.get(),
                        CarrotConfig.mod(UUID_COAL_CARROT, "coal_carrot_mining", 0.06D, AttributeModifier.Operation.MULTIPLY_BASE)));
        map.put("ate_mod_enchanted_coal_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_MINING_SPEED_PERCENT.get(),
                        CarrotConfig.mod(UUID_ENCHANTED_COAL_CARROT, "ench_coal_carrot_mining", 0.11D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(UUID_ENCHANTED_COAL_CARROT, "ench_coal_carrot_armor", 0.07D, AttributeModifier.Operation.MULTIPLY_BASE)));

        //铜胡萝卜
        map.put("ate_mod_copper_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(UUID_COPPER_CARROT, "copper_carrot_armor", 0.07D, AttributeModifier.Operation.MULTIPLY_BASE)));
        map.put("ate_mod_enchanted_copper_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(UUID_ENCHANTED_COPPER_CARROT, "ench_copper_carrot_armor", 0.12D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(UUID_ENCHANTED_COPPER_CARROT, "ench_copper_carrot_tough", 0.08D, AttributeModifier.Operation.MULTIPLY_BASE)));

        //铁胡萝卜
        map.put("ate_mod_iron_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(UUID_IRON_CARROT, "iron_carrot_armor", 0.08D, AttributeModifier.Operation.MULTIPLY_BASE)));
        map.put("ate_mod_enchanted_iron_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(UUID_ENCHANTED_IRON_CARROT, "ench_iron_carrot_armor", 0.14D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(UUID_ENCHANTED_IRON_CARROT, "ench_iron_carrot_tough", 0.10D, AttributeModifier.Operation.MULTIPLY_BASE)));

        //青金石胡萝卜【修改为自定义挖掘倍率】
        map.put("ate_mod_lapis_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_MINING_SPEED_PERCENT.get(),
                        CarrotConfig.mod(UUID_LAPIS_CARROT, "lapis_carrot_mining", 0.07D, AttributeModifier.Operation.MULTIPLY_BASE)));
        map.put("ate_mod_enchanted_lapis_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_MINING_SPEED_PERCENT.get(),
                        CarrotConfig.mod(UUID_ENCHANTED_LAPIS_CARROT, "ench_lapis_carrot_mining", 0.13D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(UUID_ENCHANTED_LAPIS_CARROT, "ench_lapis_carrot_armor", 0.08D, AttributeModifier.Operation.MULTIPLY_BASE)));

        //红石胡萝卜
        map.put("ate_mod_redstone_carrot", new CarrotBonusEntry()
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                        CarrotConfig.mod(UUID_REDSTONE_CARROT, "redstone_carrot_speed", 0.07D, AttributeModifier.Operation.MULTIPLY_BASE)));
        map.put("ate_mod_enchanted_redstone_carrot", new CarrotBonusEntry()
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                        CarrotConfig.mod(UUID_ENCHANTED_REDSTONE_CARROT, "ench_redstone_carrot_speed", 0.13D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(UUID_ENCHANTED_REDSTONE_CARROT, "ench_redstone_carrot_alldmg", 0.07D, AttributeModifier.Operation.MULTIPLY_BASE)));

        //紫水晶胡萝卜
        map.put("ate_mod_amethyst_carrot", new CarrotBonusEntry()
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                        CarrotConfig.mod(UUID_AMETHYST_CARROT, "amethyst_carrot_hp", 0.08D, AttributeModifier.Operation.MULTIPLY_BASE)));
        map.put("ate_mod_enchanted_amethyst_carrot", new CarrotBonusEntry()
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                        CarrotConfig.mod(UUID_ENCHANTED_AMETHYST_CARROT, "ench_amethyst_carrot_hp", 0.14D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(UUID_ENCHANTED_AMETHYST_CARROT, "ench_amethyst_carrot_tough", 0.09D, AttributeModifier.Operation.MULTIPLY_BASE)));

        //钻石胡萝卜
        map.put("ate_mod_diamond_carrot", new CarrotBonusEntry()
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                        CarrotConfig.mod(UUID_DIAMOND_CARROT, "diamond_carrot_hp", 0.12D, AttributeModifier.Operation.MULTIPLY_BASE)));
        map.put("ate_mod_enchanted_diamond_carrot", new CarrotBonusEntry()
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                        CarrotConfig.mod(UUID_ENCHANTED_DIAMOND_CARROT, "ench_diamond_carrot_hp", 0.18D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(UUID_ENCHANTED_DIAMOND_CARROT, "ench_diamond_carrot_alldmg", 0.12D, AttributeModifier.Operation.MULTIPLY_BASE)));

        //绿宝石胡萝卜（幸运倍率）
        map.put("ate_mod_emerald_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_LUCK_PERCENT.get(),
                        CarrotConfig.mod(UUID_EMERALD_CARROT, "emerald_carrot_luck", 0.08D, AttributeModifier.Operation.MULTIPLY_BASE)));
        map.put("ate_mod_enchanted_emerald_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_LUCK_PERCENT.get(),
                        CarrotConfig.mod(UUID_ENCHANTED_EMERALD_CARROT, "ench_emerald_carrot_luck", 0.13D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(UUID_ENCHANTED_EMERALD_CARROT, "ench_emerald_carrot_alldmg", 0.08D, AttributeModifier.Operation.MULTIPLY_BASE)));

        //下界合金胡萝卜
        map.put("ate_mod_netherite_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(UUID_NETHERITE_CARROT, "netherite_carrot_alldmg", 0.10D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(UUID_NETHERITE_CARROT, "netherite_carrot_tough", 0.09D, AttributeModifier.Operation.MULTIPLY_BASE)));
        map.put("ate_mod_enchanted_netherite_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(UUID_ENCHANTED_NETHERITE_CARROT, "ench_netherite_carrot_alldmg", 0.16D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                        CarrotConfig.mod(UUID_ENCHANTED_NETHERITE_CARROT, "ench_netherite_carrot_hp", 0.14D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.KNOCKBACK_RESISTANCE,
                        CarrotConfig.mod(UUID_ENCHANTED_NETHERITE_CARROT, "ench_netherite_carrot_knockresist", 0.10D, AttributeModifier.Operation.MULTIPLY_BASE)));
        // --------static{}末尾追加下面三个Entry----------
// ============下界之星胡萝卜 ate_mod_nether_star_carrot============
        map.put("ate_mod_nether_star_carrot", new CarrotBonusEntry()
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                        CarrotConfig.mod(UUID_NETHER_STAR_CARROT, "nether_star_carrot_hp",0.22D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_FIRE_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(UUID_NETHER_STAR_CARROT, "nether_star_carrot_fireresist",0.20D, AttributeModifier.Operation.ADDITION)));

// ============回响碎片胡萝卜 ate_mod_echo_shard_carrot============
        map.put("ate_mod_echo_shard_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_MINING_SPEED_PERCENT.get(),
                        CarrotConfig.mod(UUID_ECHO_SHARD_CARROT, "echo_shard_carrot_mining",0.28D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                        CarrotConfig.mod(UUID_ECHO_SHARD_CARROT, "echo_shard_carrot_speed",0.15D, AttributeModifier.Operation.MULTIPLY_BASE)));

// ============龙蛋胡萝卜 ate_mod_dragon_egg_carrot============
        map.put("ate_mod_dragon_egg_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(UUID_DRAGON_EGG_CARROT, "dragon_egg_carrot_alldmg",0.24D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(UUID_DRAGON_EGG_CARROT, "dragon_egg_carrot_tough",0.30D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ELYTRA_SPEED_PERCENT.get(),
                        CarrotConfig.mod(UUID_DRAGON_EGG_CARROT, "dragon_egg_carrot_elytra",0.20D, AttributeModifier.Operation.MULTIPLY_BASE)));
        // ============海洋之心胡萝卜 ate_mod_heart_of_the_sea_carrot============
        map.put("ate_mod_heart_of_the_sea_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_SWIM_SPEED_PERCENT.get(),
                        CarrotConfig.mod(UUID_HEART_OF_THE_SEA_CARROT, "heart_sea_carrot_swim_speed",0.18D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_AQUATIC_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(UUID_HEART_OF_THE_SEA_CARROT, "heart_sea_carrot_aquatic_dmg",0.22D, AttributeModifier.Operation.MULTIPLY_BASE)));

        // ============黑曜石胡萝卜 ate_mod_obsidian_carrot ============
        map.put("ate_mod_obsidian_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(UUID_OBSIDIAN_CARROT, "obsidian_carrot_dmg_resist",0.08D, AttributeModifier.Operation.ADDITION)));

// ============哭泣黑曜石胡萝卜 ate_mod_crying_obsidian_carrot ============
        map.put("ate_mod_crying_obsidian_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_EXPLOSION_RESIST_PERCENT.get(),
                        CarrotConfig.mod(UUID_CRYING_OBSIDIAN_CARROT, "crying_obsidian_carrot_explosion_resist",0.10D, AttributeModifier.Operation.ADDITION))
                .addBonus(ModAttributes.GENERIC_NETHER_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(UUID_CRYING_OBSIDIAN_CARROT, "crying_obsidian_carrot_nether_resist",0.06D, AttributeModifier.Operation.ADDITION)));
        // ====================== 暮色森林联动胡萝卜 全部永久属性实装 ======================
//铁木胡萝卜
        map.put("ate_carrotlegacy_ironwood_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_MINING_SPEED_PERCENT.get(),
                        CarrotConfig.mod(TwilightForestCompat.UUID_IRONWOOD_CARROT, "ironwood_carrot_mining", 0.07D, AttributeModifier.Operation.MULTIPLY_BASE)));

//附魔铁木胡萝卜
        map.put("ate_carrotlegacy_ench_ironwood_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_MINING_SPEED_PERCENT.get(),
                        CarrotConfig.mod(TwilightForestCompat.UUID_ENC_IRONWOOD_CARROT, "ench_ironwood_carrot_mining", 0.12D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(TwilightForestCompat.UUID_ENC_IRONWOOD_CARROT, "ench_ironwood_carrot_armor", 0.06D, AttributeModifier.Operation.MULTIPLY_BASE)));

//钢叶胡萝卜
        map.put("ate_carrotlegacy_steeleaf_carrot", new CarrotBonusEntry()
                .addBonus(Attributes.MOVEMENT_SPEED,
                        CarrotConfig.mod(TwilightForestCompat.UUID_STEELLEAF_CARROT, "steeleaf_carrot_speed", 0.07D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(TwilightForestCompat.UUID_STEELLEAF_CARROT, "steeleaf_carrot_armor", 0.05D, AttributeModifier.Operation.MULTIPLY_BASE)));

//附魔钢叶胡萝卜
        map.put("ate_carrotlegacy_ench_steeleaf_carrot", new CarrotBonusEntry()
                .addBonus(Attributes.MOVEMENT_SPEED,
                        CarrotConfig.mod(TwilightForestCompat.UUID_ENC_STEELLEAF_CARROT, "ench_steeleaf_carrot_speed", 0.12D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(TwilightForestCompat.UUID_ENC_STEELLEAF_CARROT, "ench_steeleaf_carrot_armor", 0.08D, AttributeModifier.Operation.MULTIPLY_BASE)));

//炽铁胡萝卜
        map.put("ate_carrotlegacy_fiery_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(TwilightForestCompat.UUID_FIERY_CARROT, "fiery_carrot_damage", 0.07D, AttributeModifier.Operation.MULTIPLY_BASE)));

//附魔炽铁胡萝卜
        map.put("ate_carrotlegacy_ench_fiery_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(TwilightForestCompat.UUID_ENC_FIERY_CARROT, "ench_fiery_carrot_damage", 0.11D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(TwilightForestCompat.UUID_ENC_FIERY_CARROT, "ench_fiery_carrot_tough", 0.05D, AttributeModifier.Operation.MULTIPLY_BASE)));

//骑士金属胡萝卜
        map.put("ate_carrotlegacy_knightmetal_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(TwilightForestCompat.UUID_KNIGHTMETAL_CARROT, "knightmetal_carrot_armor", 0.07D, AttributeModifier.Operation.MULTIPLY_BASE)));

//附魔骑士金属胡萝卜
        map.put("ate_carrotlegacy_ench_knightmetal_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(TwilightForestCompat.UUID_ENC_KNIGHTMETAL_CARROT, "ench_knightmetal_carrot_armor", 0.11D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(TwilightForestCompat.UUID_ENC_KNIGHTMETAL_CARROT, "ench_knightmetal_carrot_dmg", 0.06D, AttributeModifier.Operation.MULTIPLY_BASE)));

//娜迦胡萝卜
        map.put("ate_carrotlegacy_naga_carrot", new CarrotBonusEntry()
                .addBonus(Attributes.MOVEMENT_SPEED,
                        CarrotConfig.mod(TwilightForestCompat.UUID_NAGA_CARROT, "naga_carrot_speed", 0.09D, AttributeModifier.Operation.MULTIPLY_BASE)));

//巫妖胡萝卜：幸运倍率 + 魔法伤害倍率
        map.put("ate_carrotlegacy_lich_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_LUCK_PERCENT.get(),
                        CarrotConfig.mod(TwilightForestCompat.UUID_LICH_CARROT, "lich_carrot_luck", 0.09D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_MAGIC_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(TwilightForestCompat.UUID_LICH_CARROT, "lich_carrot_magic_dmg", 0.07D, AttributeModifier.Operation.MULTIPLY_BASE)));

//九头蛇胡萝卜
        map.put("ate_carrotlegacy_hydra_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(TwilightForestCompat.UUID_HYDRA_CARROT, "hydra_carrot_tough", 0.10D, AttributeModifier.Operation.MULTIPLY_BASE)));

//米诺陶胡萝卜
        map.put("ate_carrotlegacy_minotaur_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(TwilightForestCompat.UUID_MINOTAUR_CARROT, "minotaur_carrot_dmg", 0.09D, AttributeModifier.Operation.MULTIPLY_BASE)));

//幻影骑士胡萝卜：护甲倍率 +【原版击退抗性 ADDITION 绝对值】
        map.put("ate_carrotlegacy_phantom_knight_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(TwilightForestCompat.UUID_PHANTOM_KNIGHT_CARROT, "phantom_knight_carrot_armor", 0.07D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(Attributes.KNOCKBACK_RESISTANCE,
                        CarrotConfig.mod(TwilightForestCompat.UUID_PHANTOM_KNIGHT_CARROT, "phantom_knight_carrot_knockresist", 0.08D, AttributeModifier.Operation.ADDITION)));

//暮色恶魂胡萝卜：全伤倍率 + 飞行速度倍率
        map.put("ate_carrotlegacy_twilight_ghast_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(TwilightForestCompat.UUID_TWILIGHT_GHAST_CARROT, "twilight_ghast_carrot_dmg", 0.08D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_FLY_SPEED_PERCENT.get(),
                        CarrotConfig.mod(TwilightForestCompat.UUID_TWILIGHT_GHAST_CARROT, "twilight_ghast_carrot_fly_speed", 0.07D, AttributeModifier.Operation.MULTIPLY_BASE)));

//雪怪首领胡萝卜
        map.put("ate_carrotlegacy_snow_yeti_carrot", new CarrotBonusEntry()
                .addBonus(Attributes.MOVEMENT_SPEED,
                        CarrotConfig.mod(TwilightForestCompat.UUID_SNOW_YETI_CARROT, "snow_yeti_carrot_speed", 0.08D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(TwilightForestCompat.UUID_SNOW_YETI_CARROT, "snow_yeti_carrot_tough", 0.07D, AttributeModifier.Operation.MULTIPLY_BASE)));

//冰雪女王胡萝卜：幸运倍率 + 飞行速度倍率
        map.put("ate_carrotlegacy_snow_queen_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_LUCK_PERCENT.get(),
                        CarrotConfig.mod(TwilightForestCompat.UUID_SNOW_QUEEN_CARROT, "snow_queen_carrot_luck", 0.10D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_FLY_SPEED_PERCENT.get(),
                        CarrotConfig.mod(TwilightForestCompat.UUID_SNOW_QUEEN_CARROT, "snow_queen_carrot_fly_speed", 0.08D, AttributeModifier.Operation.MULTIPLY_BASE)));

//云胡萝卜：飞行速度倍率 + 韧性倍率
        map.put("ate_carrotlegacy_cloud_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_FLY_SPEED_PERCENT.get(),
                        CarrotConfig.mod(TwilightForestCompat.UUID_CLOUD_CARROT, "cloud_carrot_fly_speed", 0.08D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(TwilightForestCompat.UUID_CLOUD_CARROT, "cloud_carrot_tough", 0.08D, AttributeModifier.Operation.MULTIPLY_BASE)));
// ====================== 暮色联动胡萝卜结束 ======================
        // ======================神秘遗物EnigmaticLegacy胡萝卜 永久属性【全部11根】======================
//以太胡萝卜
        map.put("ate_carrotlegacy_etherium_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_ETHERIUM_CARROT, "etherium_carrot_alldmg",0.06D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_ETHERIUM_CARROT, "etherium_carrot_armor",0.06D, AttributeModifier.Operation.MULTIPLY_BASE)));

//附魔以太胡萝卜
        map.put("ate_carrotlegacy_ench_etherium_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_ENC_ETHERIUM_CARROT, "ench_etherium_carrot_alldmg",0.10D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_ENC_ETHERIUM_CARROT, "ench_etherium_carrot_armor",0.09D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_ENC_ETHERIUM_CARROT, "ench_etherium_carrot_tough",0.05D, AttributeModifier.Operation.MULTIPLY_BASE)));

//星尘胡萝卜
        map.put("ate_carrotlegacy_stardust_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_LUCK_PERCENT.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_STARDUST_CARROT, "stardust_carrot_luck",0.07D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(Attributes.MOVEMENT_SPEED,
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_STARDUST_CARROT, "stardust_carrot_speed",0.05D, AttributeModifier.Operation.MULTIPLY_BASE)));

//附魔星尘胡萝卜
        map.put("ate_carrotlegacy_ench_stardust_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_LUCK_PERCENT.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_ENC_STARDUST_CARROT, "ench_stardust_carrot_luck",0.11D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(Attributes.MOVEMENT_SPEED,
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_ENC_STARDUST_CARROT, "ench_stardust_carrot_speed",0.08D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_MAGIC_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_ENC_STARDUST_CARROT, "ench_stardust_carrot_magic",0.05D, AttributeModifier.Operation.MULTIPLY_BASE)));

//极恶胡萝卜
        map.put("ate_carrotlegacy_infernium_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_INFERNIUM_CARROT, "infernium_carrot_alldmg",0.07D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_FIRE_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_INFERNIUM_CARROT, "infernium_carrot_fireresist",0.08D, AttributeModifier.Operation.ADDITION)));

//附魔极恶胡萝卜
        map.put("ate_carrotlegacy_ench_infernium_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_ENC_INFERNIUM_CARROT, "ench_infernium_carrot_alldmg",0.12D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_FIRE_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_ENC_INFERNIUM_CARROT, "ench_infernium_carrot_fireresist",0.13D, AttributeModifier.Operation.ADDITION))
                .addBonus(ModAttributes.GENERIC_MAGIC_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_ENC_INFERNIUM_CARROT, "ench_infernium_carrot_magic",0.06D, AttributeModifier.Operation.MULTIPLY_BASE)));

//术石胡萝卜【已修改】
        map.put("ate_carrotlegacy_artifact_stone_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_ARTIFACT_STONE_CARROT, "artifact_stone_carrot_alldmg",0.10D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_ARTIFACT_STONE_CARROT, "artifact_stone_carrot_armor",0.10D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_ARTIFACT_STONE_CARROT, "artifact_stone_carrot_tough",0.10D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(Attributes.MOVEMENT_SPEED,
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_ARTIFACT_STONE_CARROT, "artifact_stone_carrot_movespeed",0.35D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_SWIM_SPEED_PERCENT.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_ARTIFACT_STONE_CARROT, "artifact_stone_carrot_swimspeed",1.00D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_MINING_SPEED_PERCENT.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_ARTIFACT_STONE_CARROT, "artifact_stone_carrot_mining",0.60D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(Attributes.ATTACK_SPEED,
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_ARTIFACT_STONE_CARROT, "artifact_stone_carrot_atkspeed",0.40D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_LUCK_PERCENT.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_ARTIFACT_STONE_CARROT, "artifact_stone_carrot_luck",0.05D, AttributeModifier.Operation.MULTIPLY_BASE)));

//卷轴胡萝卜【已修改】
        map.put("ate_carrotlegacy_scroll_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_LUCK_PERCENT.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_SCROLL_CARROT, "scroll_carrot_luck",0.15D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_MINING_SPEED_PERCENT.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_SCROLL_CARROT, "scroll_carrot_mining",0.20D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_SCROLL_CARROT, "scroll_carrot_alldmg",0.10D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_LIFESTEAL_PERCENT.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_SCROLL_CARROT, "scroll_carrot_lifesteal",0.10D, AttributeModifier.Operation.ADDITION)));

//古书胡萝卜【已修改】
        map.put("ate_carrotlegacy_ancient_tome_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_MAGIC_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_ANCIENT_TOME_CARROT, "ancient_tome_carrot_magic",0.15D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_LUCK_PERCENT.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_ANCIENT_TOME_CARROT, "ancient_tome_carrot_luck",0.10D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_ANCIENT_TOME_CARROT, "ancient_tome_carrot_all_resist",0.15D, AttributeModifier.Operation.ADDITION)));

//灵液胡萝卜【已修改】
        map.put("ate_carrotlegacy_elixir_carrot", new CarrotBonusEntry()
                .addBonus(Attributes.MAX_HEALTH,
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_ELIXIR_CARROT, "elixir_carrot_maxhp",0.30D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_ELIXIR_CARROT, "elixir_carrot_alldmg",0.15D, AttributeModifier.Operation.MULTIPLY_BASE)));

//寰宇饰品胡萝卜【已修改，带吸血】
        map.put("ate_carrotlegacy_cosmic_accessory_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_COSMIC_ACCESSORY_CARROT, "cosmic_acc_carrot_alldmg",0.25D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_LIFESTEAL_PERCENT.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_COSMIC_ACCESSORY_CARROT, "cosmic_acc_carrot_lifesteal",0.10D, AttributeModifier.Operation.ADDITION))
                .addBonus(ModAttributes.GENERIC_LUCK_PERCENT.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_COSMIC_ACCESSORY_CARROT, "cosmic_acc_carrot_luck",0.10D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_COSMIC_ACCESSORY_CARROT, "cosmic_acc_carrot_armor",0.35D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(EnigmaticLegacyCompat.UUID_COSMIC_ACCESSORY_CARROT, "cosmic_acc_carrot_tough",0.35D, AttributeModifier.Operation.MULTIPLY_BASE)));
// ======================神秘遗物胡萝卜结束 ======================
        // ====================== 星月核心 celestial_core 联动胡萝卜 开始 ======================
        // death_essence_carrot 死亡精华胡萝卜
        map.put("ate_carrotlegacy_death_essence_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_DEATH_ESSENCE_CARROT,"death_essence_carrot_damage",0.10,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_LIFESTEAL_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_DEATH_ESSENCE_CARROT,"death_essence_carrot_lifesteal",0.15,AttributeModifier.Operation.ADDITION)));

        // earth_core_carrot 大地核心胡萝卜
        map.put("ate_carrotlegacy_earth_core_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_EARTH_CORE_CARROT,"earth_core_carrot_armor",0.10,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_EARTH_CORE_CARROT,"earth_core_carrot_toughness",0.10,AttributeModifier.Operation.MULTIPLY_BASE)));

        // fire_essence_carrot 火焰精华胡萝卜
        map.put("ate_carrotlegacy_fire_essence_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_FIRE_ESSENCE_CARROT,"fire_essence_carrot_damage",0.10,AttributeModifier.Operation.MULTIPLY_BASE)));

        // guardian_ocean_ingot_carrot 海洋守卫锭胡萝卜
        map.put("ate_carrotlegacy_guardian_ocean_ingot_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_GUARDIAN_OCEAN_INGOT_CARROT,"guardian_ocean_ingot_carrot_armor",0.10,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_SWIM_SPEED_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_GUARDIAN_OCEAN_INGOT_CARROT,"guardian_ocean_ingot_carrot_swimspeed",0.10,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_AQUATIC_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_GUARDIAN_OCEAN_INGOT_CARROT,"guardian_ocean_ingot_carrot_aquatic",0.15,AttributeModifier.Operation.MULTIPLY_BASE)));

        // guardian_ocean_block_carrot 海洋守卫块附魔胡萝卜
        map.put("ate_carrotlegacy_guardian_ocean_block_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_GUARDIAN_OCEAN_BLOCK_CARROT,"guardian_ocean_block_carrot_armor",0.20,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_GUARDIAN_OCEAN_BLOCK_CARROT,"guardian_ocean_block_carrot_toughness",0.10,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_SWIM_SPEED_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_GUARDIAN_OCEAN_BLOCK_CARROT,"guardian_ocean_block_carrot_swimspeed",0.20,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_AQUATIC_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_GUARDIAN_OCEAN_BLOCK_CARROT,"guardian_ocean_block_carrot_aquatic",0.25,AttributeModifier.Operation.MULTIPLY_BASE)));

        // heart_fragment_carrot 心脏碎片胡萝卜
        map.put("ate_carrotlegacy_heart_fragment_carrot", new CarrotBonusEntry()
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                        CarrotConfig.mod(CelestialCoreCompat.UUID_HEART_FRAGMENT_CARROT,"heart_fragment_carrot_maxhp",0.20,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_REGENERATION_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_HEART_FRAGMENT_CARROT,"heart_fragment_carrot_regen",0.10,AttributeModifier.Operation.MULTIPLY_BASE)));

        // light_fragment_carrot 光明碎片胡萝卜
        map.put("ate_carrotlegacy_light_fragment_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_LUCK_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_LIGHT_FRAGMENT_CARROT,"light_fragment_carrot_luck",0.20,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_LIGHT_FRAGMENT_CARROT,"light_fragment_carrot_damage",0.10,AttributeModifier.Operation.MULTIPLY_BASE)));

        // midnight_fragment_carrot 午夜碎片胡萝卜
        map.put("ate_carrotlegacy_midnight_fragment_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_LUCK_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_MIDNIGHT_FRAGMENT_CARROT,"midnight_fragment_carrot_luck",0.10,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_MIDNIGHT_FRAGMENT_CARROT,"midnight_fragment_carrot_damage",0.10,AttributeModifier.Operation.MULTIPLY_BASE)));

        // ocean_essence_carrot 海洋精华胡萝卜
        map.put("ate_carrotlegacy_ocean_essence_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_SWIM_SPEED_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_OCEAN_ESSENCE_CARROT,"ocean_essence_carrot_swimspeed",0.20,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_OCEAN_ESSENCE_CARROT,"ocean_essence_carrot_armor",0.10,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_AQUATIC_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_OCEAN_ESSENCE_CARROT,"ocean_essence_carrot_aquatic",0.15,AttributeModifier.Operation.MULTIPLY_BASE)));

        // pure_nether_star_carrot 纯净下界之星胡萝卜
        map.put("ate_carrotlegacy_pure_nether_star_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_PURE_NETHER_STAR_CARROT,"pure_nether_star_carrot_toughness",0.10,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_PURE_NETHER_STAR_CARROT,"pure_nether_star_carrot_armor",0.10,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_FIRE_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_PURE_NETHER_STAR_CARROT,"pure_nether_star_carrot_fireresist",0.10,AttributeModifier.Operation.ADDITION))
                .addBonus(ModAttributes.GENERIC_NETHER_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_PURE_NETHER_STAR_CARROT,"pure_nether_star_carrot_nether_dmg",0.15,AttributeModifier.Operation.ADDITION)));

        // sakura_fragment_carrot 樱花碎片胡萝卜
        map.put("ate_carrotlegacy_sakura_fragment_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_LUCK_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_SAKURA_FRAGMENT_CARROT,"sakura_fragment_carrot_luck",0.10,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_SAKURA_FRAGMENT_CARROT,"sakura_fragment_carrot_damage",0.10,AttributeModifier.Operation.MULTIPLY_BASE)));

        // sakura_steel_carrot 樱花钢胡萝卜
        map.put("ate_carrotlegacy_sakura_steel_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_SAKURA_STEEL_CARROT,"sakura_steel_carrot_armor",0.10,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                        CarrotConfig.mod(CelestialCoreCompat.UUID_SAKURA_STEEL_CARROT,"sakura_steel_carrot_atkspeed",0.10,AttributeModifier.Operation.MULTIPLY_BASE)));

        // sakura_steel_block_carrot 樱花钢块附魔胡萝卜
        map.put("ate_carrotlegacy_sakura_steel_block_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_SAKURA_STEEL_BLOCK_CARROT,"sakura_steel_block_carrot_armor",0.20,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_SAKURA_STEEL_BLOCK_CARROT,"sakura_steel_block_carrot_toughness",0.10,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED,
                        CarrotConfig.mod(CelestialCoreCompat.UUID_SAKURA_STEEL_BLOCK_CARROT,"sakura_steel_block_carrot_atkspeed",0.20,AttributeModifier.Operation.MULTIPLY_BASE)));

        // shulker_scrap_carrot 潜影碎片胡萝卜
        map.put("ate_carrotlegacy_shulker_scrap_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_SHULKER_SCRAP_CARROT,"shulker_scrap_carrot_toughness",0.10,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_FALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_SHULKER_SCRAP_CARROT,"shulker_scrap_carrot_fallresist",0.20,AttributeModifier.Operation.ADDITION)));

        // soaring_wings_carrot 翱翔之翼胡萝卜
        map.put("ate_carrotlegacy_soaring_wings_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_FLY_SPEED_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_SOARING_WINGS_CARROT,"soaring_wings_carrot_fly_speed",0.20,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_FALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_SOARING_WINGS_CARROT,"soaring_wings_carrot_fallresist",0.10,AttributeModifier.Operation.ADDITION)));

        // the_end_dust_carrot 末地尘胡萝卜
        map.put("ate_carrotlegacy_the_end_dust_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_THE_END_DUST_CARROT,"the_end_dust_carrot_damage",0.10,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                        CarrotConfig.mod(CelestialCoreCompat.UUID_THE_END_DUST_CARROT,"the_end_dust_carrot_speed",0.05,AttributeModifier.Operation.MULTIPLY_BASE)));

        // virtual_gold_ingot_carrot 虚金锭胡萝卜
        map.put("ate_carrotlegacy_virtual_gold_ingot_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_LUCK_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_VIRTUAL_GOLD_INGOT_CARROT,"virtual_gold_ingot_carrot_luck",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_VIRTUAL_GOLD_INGOT_CARROT,"virtual_gold_ingot_carrot_damage",0.10,AttributeModifier.Operation.MULTIPLY_BASE)));

        // virtual_gold_block_carrot 虚金块附魔胡萝卜
        map.put("ate_carrotlegacy_virtual_gold_block_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_LUCK_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_VIRTUAL_GOLD_BLOCK_CARROT,"virtual_gold_block_carrot_luck",0.20,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_VIRTUAL_GOLD_BLOCK_CARROT,"virtual_gold_block_carrot_damage",0.20,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_VIRTUAL_GOLD_BLOCK_CARROT,"virtual_gold_block_carrot_armor",0.10,AttributeModifier.Operation.MULTIPLY_BASE)));

        // warden_sclerite_carrot 监守者骨片胡萝卜
        map.put("ate_carrotlegacy_warden_sclerite_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_WARDEN_SCLERITE_CARROT,"warden_sclerite_carrot_armor",0.14,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(CelestialCoreCompat.UUID_WARDEN_SCLERITE_CARROT,"warden_sclerite_carrot_toughness",0.11,AttributeModifier.Operation.MULTIPLY_BASE)));
        // ====================== 星月核心联动胡萝卜 结束 ======================
        // ====================== 灾变 Cataclysm 联动胡萝卜 开始 ======================
        // abyssal_egg_carrot 深渊之卵胡萝卜【普通无附魔】
        map.put("ate_carrotlegacy_abyssal_egg_carrot", new CarrotBonusEntry()
                //基础普通版4属性
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_ABYSSAL_EGG_CARROT, "abyssal_egg_all_dmg", 0.25, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_ABYSSAL_EGG_CARROT, "abyssal_egg_armor", 0.40, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_ABYSSAL_EGG_CARROT, "abyssal_egg_tough", 0.40, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_ABYSSAL_EGG_CARROT, "abyssal_egg_all_resist", 0.10, AttributeModifier.Operation.ADDITION))
                //专属
                .addBonus(ModAttributes.GENERIC_AQUATIC_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_ABYSSAL_EGG_CARROT, "abyssal_egg_aquatic", 0.40, AttributeModifier.Operation.MULTIPLY_BASE)));

        // ancient_metal_ingot_carrot 远古金属锭【普通】
        map.put("ate_carrotlegacy_ancient_metal_ingot_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_ANCIENT_METAL_INGOT_CARROT, "ancient_metal_ingot_all_dmg", 0.25, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_ANCIENT_METAL_INGOT_CARROT, "ancient_metal_ingot_armor", 0.40, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_ANCIENT_METAL_INGOT_CARROT, "ancient_metal_ingot_tough", 0.40, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_ANCIENT_METAL_INGOT_CARROT, "ancient_metal_ingot_all_resist", 0.10, AttributeModifier.Operation.ADDITION))
                //专属
                .addBonus(ModAttributes.GENERIC_REGENERATION_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_ANCIENT_METAL_INGOT_CARROT, "ancient_metal_ingot_regen", 0.20, AttributeModifier.Operation.MULTIPLY_BASE)));

        // ancient_metal_block_carrot 远古金属块【附魔】
        map.put("ate_carrotlegacy_ancient_metal_block_carrot", new CarrotBonusEntry()
                //附魔版基础4属性
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_ANCIENT_METAL_BLOCK_CARROT, "ancient_metal_block_all_dmg", 0.50, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_ANCIENT_METAL_BLOCK_CARROT, "ancient_metal_block_armor", 1.00, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_ANCIENT_METAL_BLOCK_CARROT, "ancient_metal_block_tough", 1.00, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_ANCIENT_METAL_BLOCK_CARROT, "ancient_metal_block_all_resist", 0.20, AttributeModifier.Operation.ADDITION))
                //专属
                .addBonus(ModAttributes.GENERIC_REGENERATION_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_ANCIENT_METAL_BLOCK_CARROT, "ancient_metal_block_regen", 0.30, AttributeModifier.Operation.MULTIPLY_BASE)));

        // cursium_ingot_carrot 诅咒锭【普通】
        map.put("ate_carrotlegacy_cursium_ingot_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_CURSIUM_INGOT_CARROT, "cursium_ingot_all_dmg", 0.25, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_CURSIUM_INGOT_CARROT, "cursium_ingot_armor", 0.40, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_CURSIUM_INGOT_CARROT, "cursium_ingot_tough", 0.40, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_CURSIUM_INGOT_CARROT, "cursium_ingot_all_resist", 0.10, AttributeModifier.Operation.ADDITION))
                //专属
                .addBonus(ModAttributes.GENERIC_LIFESTEAL_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_CURSIUM_INGOT_CARROT, "cursium_ingot_lifesteal", 0.25, AttributeModifier.Operation.ADDITION)));

        // cursium_block_carrot 诅咒块【附魔】
        map.put("ate_carrotlegacy_cursium_block_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_CURSIUM_BLOCK_CARROT, "cursium_block_all_dmg", 0.50, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_CURSIUM_BLOCK_CARROT, "cursium_block_armor", 1.00, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_CURSIUM_BLOCK_CARROT, "cursium_block_tough", 1.00, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_CURSIUM_BLOCK_CARROT, "cursium_block_all_resist", 0.20, AttributeModifier.Operation.ADDITION))
                //专属
                .addBonus(ModAttributes.GENERIC_LIFESTEAL_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_CURSIUM_BLOCK_CARROT, "cursium_block_lifesteal", 0.40, AttributeModifier.Operation.ADDITION)));

        // essence_of_the_storm_carrot 风暴精华【普通无附魔】
        map.put("ate_carrotlegacy_essence_storm_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_ESSENCE_STORM_CARROT, "essence_storm_all_dmg", 0.25, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_ESSENCE_STORM_CARROT, "essence_storm_armor", 0.40, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_ESSENCE_STORM_CARROT, "essence_storm_tough", 0.40, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_ESSENCE_STORM_CARROT, "essence_storm_all_resist", 0.10, AttributeModifier.Operation.ADDITION))
                //专属：攻击速度+水生伤害
                .addBonus(Attributes.ATTACK_SPEED,
                        CarrotConfig.mod(CataclysmCompat.UUID_ESSENCE_STORM_CARROT, "essence_storm_atkspd",0.20,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_AQUATIC_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_ESSENCE_STORM_CARROT, "essence_storm_aquatic",0.20,AttributeModifier.Operation.MULTIPLY_BASE)));

        // gauntlet_of_guard_carrot 守卫护手【普通无附魔】
        map.put("ate_carrotlegacy_gauntlet_guard_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_GAUNTLET_GUARD_CARROT, "gauntlet_guard_all_dmg", 0.25, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_GAUNTLET_GUARD_CARROT, "gauntlet_guard_armor", 0.40, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_GAUNTLET_GUARD_CARROT, "gauntlet_guard_tough", 0.40, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_GAUNTLET_GUARD_CARROT, "gauntlet_guard_all_resist", 0.10, AttributeModifier.Operation.ADDITION))
                //专属幸运
                .addBonus(ModAttributes.GENERIC_LUCK_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_GAUNTLET_GUARD_CARROT, "gauntlet_guard_luck",0.20,AttributeModifier.Operation.MULTIPLY_BASE)));

        // ignitium_ingot_carrot 烈焰锭【普通】
        map.put("ate_carrotlegacy_ignitium_ingot_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_IGNITIUM_INGOT_CARROT, "ignitium_ingot_all_dmg", 0.25, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_IGNITIUM_INGOT_CARROT, "ignitium_ingot_armor", 0.40, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_IGNITIUM_INGOT_CARROT, "ignitium_ingot_tough", 0.40, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_IGNITIUM_INGOT_CARROT, "ignitium_ingot_all_resist", 0.10, AttributeModifier.Operation.ADDITION))
                //专属：火焰抗性、燃烧目标增伤
                .addBonus(ModAttributes.GENERIC_FIRE_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_IGNITIUM_INGOT_CARROT, "ignitium_ingot_fireresist",0.20,AttributeModifier.Operation.ADDITION))
                .addBonus(ModAttributes.GENERIC_BURNING_TARGET_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_IGNITIUM_INGOT_CARROT, "ignitium_ingot_burning_dmg",0.20,AttributeModifier.Operation.MULTIPLY_BASE)));

        // ignitium_block_carrot 烈焰块【附魔】
        map.put("ate_carrotlegacy_ignitium_block_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_IGNITIUM_BLOCK_CARROT, "ignitium_block_all_dmg", 0.50, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_IGNITIUM_BLOCK_CARROT, "ignitium_block_armor", 1.00, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_IGNITIUM_BLOCK_CARROT, "ignitium_block_tough", 1.00, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_IGNITIUM_BLOCK_CARROT, "ignitium_block_all_resist", 0.20, AttributeModifier.Operation.ADDITION))
                //专属
                .addBonus(ModAttributes.GENERIC_FIRE_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_IGNITIUM_BLOCK_CARROT, "ignitium_block_fireresist",0.40,AttributeModifier.Operation.ADDITION))
                .addBonus(ModAttributes.GENERIC_BURNING_TARGET_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_IGNITIUM_BLOCK_CARROT, "ignitium_block_burning_dmg",0.20,AttributeModifier.Operation.MULTIPLY_BASE)));

        // monstrous_horn_carrot.josn 恶魔之角【普通无附魔】
        map.put("ate_carrotlegacy_monstrous_horn_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_MONSTROUS_HORN_CARROT, "monstrous_horn_all_dmg", 0.25, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_MONSTROUS_HORN_CARROT, "monstrous_horn_armor", 0.40, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_MONSTROUS_HORN_CARROT, "monstrous_horn_tough", 0.40, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_MONSTROUS_HORN_CARROT, "monstrous_horn_all_resist", 0.10, AttributeModifier.Operation.ADDITION))
                //专属：最大生命值+50%，再生+20%
                .addBonus(Attributes.MAX_HEALTH,
                        CarrotConfig.mod(CataclysmCompat.UUID_MONSTROUS_HORN_CARROT, "monstrous_horn_maxhp",0.50,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_REGENERATION_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_MONSTROUS_HORN_CARROT, "monstrous_horn_regen",0.20,AttributeModifier.Operation.MULTIPLY_BASE)));

        // witherite_ingot_carrot 凋灵合金锭【普通】
        map.put("ate_carrotlegacy_witherite_ingot_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_WITHERITE_INGOT_CARROT, "witherite_ingot_all_dmg", 0.25, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_WITHERITE_INGOT_CARROT, "witherite_ingot_armor", 0.40, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_WITHERITE_INGOT_CARROT, "witherite_ingot_tough", 0.40, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_WITHERITE_INGOT_CARROT, "witherite_ingot_all_resist", 0.10, AttributeModifier.Operation.ADDITION))
                //专属 凋灵抗性+飞行速度
                .addBonus(ModAttributes.GENERIC_WITHER_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_WITHERITE_INGOT_CARROT, "witherite_ingot_wither_resist",0.20,AttributeModifier.Operation.ADDITION))
                .addBonus(ModAttributes.GENERIC_FLY_SPEED_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_WITHERITE_INGOT_CARROT, "witherite_ingot_fly_speed",0.20,AttributeModifier.Operation.MULTIPLY_BASE)));

        // witherite_block_carrot 凋灵合金块【附魔】
        map.put("ate_carrotlegacy_witherite_block_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_WITHERITE_BLOCK_CARROT, "witherite_block_all_dmg", 0.50, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_WITHERITE_BLOCK_CARROT, "witherite_block_armor", 1.00, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_WITHERITE_BLOCK_CARROT, "witherite_block_tough", 1.00, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_WITHERITE_BLOCK_CARROT, "witherite_block_all_resist", 0.20, AttributeModifier.Operation.ADDITION))
                //专属
                .addBonus(ModAttributes.GENERIC_WITHER_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_WITHERITE_BLOCK_CARROT, "witherite_block_wither_resist",0.40,AttributeModifier.Operation.ADDITION))
                .addBonus(ModAttributes.GENERIC_FLY_SPEED_PERCENT.get(),
                        CarrotConfig.mod(CataclysmCompat.UUID_WITHERITE_BLOCK_CARROT, "witherite_block_fly_speed",0.40,AttributeModifier.Operation.MULTIPLY_BASE)));
        // ====================== 灾变联动胡萝卜 结束 ======================
        // ====================== IceAndFire 冰火传说联动胡萝卜 开始 ======================
        // --------【龙系10根：携带基础四属性】--------
        // dragonbone_carrot 龙骨‑普通
        map.put("ate_carrotlegacy_dragonbone_carrot", new CarrotBonusEntry()
                //普通版四基础
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONBONE_CARROT, "dragonbone_all_dmg",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONBONE_CARROT, "dragonbone_armor",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONBONE_CARROT, "dragonbone_tough",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONBONE_CARROT, "dragonbone_all_resist",0.10,AttributeModifier.Operation.ADDITION))
                //专属
                .addBonus(ModAttributes.GENERIC_UNDEAD_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONBONE_CARROT, "dragonbone_undead_dmg",0.30,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_NIGHT_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONBONE_CARROT, "dragonbone_night_dmg",0.25,AttributeModifier.Operation.MULTIPLY_BASE)));

        // dragonbone_block_carrot 龙骨‑附魔block
        map.put("ate_carrotlegacy_dragonbone_block_carrot", new CarrotBonusEntry()
                //附魔版四基础
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONBONE_BLOCK_CARROT, "dragonbone_block_all_dmg",0.50,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONBONE_BLOCK_CARROT, "dragonbone_block_armor",1.00,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONBONE_BLOCK_CARROT, "dragonbone_block_tough",1.00,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONBONE_BLOCK_CARROT, "dragonbone_block_all_resist",0.20,AttributeModifier.Operation.ADDITION))
                //专属
                .addBonus(ModAttributes.GENERIC_UNDEAD_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONBONE_BLOCK_CARROT, "dragonbone_block_undead_dmg",0.50,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_NIGHT_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONBONE_BLOCK_CARROT, "dragonbone_block_night_dmg",0.40,AttributeModifier.Operation.MULTIPLY_BASE)));

        // dragonsteel_fire_ingot_carrot 火龙钢锭普通
        map.put("ate_carrotlegacy_dragonsteel_fire_ingot_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_FIRE_INGOT_CARROT, "ds_fire_ingot_all_dmg",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_FIRE_INGOT_CARROT, "ds_fire_ingot_armor",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_FIRE_INGOT_CARROT, "ds_fire_ingot_tough",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_FIRE_INGOT_CARROT, "ds_fire_ingot_all_resist",0.10,AttributeModifier.Operation.ADDITION))
                //专属
                .addBonus(ModAttributes.GENERIC_DAY_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_FIRE_INGOT_CARROT, "ds_fire_ingot_day_dmg",0.30,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_BURNING_TARGET_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_FIRE_INGOT_CARROT, "ds_fire_ingot_burning_dmg",0.30,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_FIRE_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_FIRE_INGOT_CARROT, "ds_fire_ingot_fire_resist",0.25,AttributeModifier.Operation.ADDITION)));

        // dragonsteel_fire_block_carrot 火龙钢块附魔
        map.put("ate_carrotlegacy_dragonsteel_fire_block_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_FIRE_BLOCK_CARROT, "ds_fire_block_all_dmg",0.50,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_FIRE_BLOCK_CARROT, "ds_fire_block_armor",1.00,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_FIRE_BLOCK_CARROT, "ds_fire_block_tough",1.00,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_FIRE_BLOCK_CARROT, "ds_fire_block_all_resist",0.20,AttributeModifier.Operation.ADDITION))
                //专属
                .addBonus(ModAttributes.GENERIC_DAY_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_FIRE_BLOCK_CARROT, "ds_fire_block_day_dmg",0.50,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_BURNING_TARGET_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_FIRE_BLOCK_CARROT, "ds_fire_block_burning_dmg",0.50,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_FIRE_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_FIRE_BLOCK_CARROT, "ds_fire_block_fire_resist",0.45,AttributeModifier.Operation.ADDITION)));

        // dragonsteel_ice_ingot_carrot 冰龙钢锭普通
        map.put("ate_carrotlegacy_dragonsteel_ice_ingot_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_ICE_INGOT_CARROT, "ds_ice_ingot_all_dmg",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_ICE_INGOT_CARROT, "ds_ice_ingot_armor",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_ICE_INGOT_CARROT, "ds_ice_ingot_tough",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_ICE_INGOT_CARROT, "ds_ice_ingot_all_resist",0.10,AttributeModifier.Operation.ADDITION))
                //专属
                .addBonus(ModAttributes.GENERIC_NIGHT_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_ICE_INGOT_CARROT, "ds_ice_ingot_night_dmg",0.30,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_FALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_ICE_INGOT_CARROT, "ds_ice_ingot_fall_resist",0.25,AttributeModifier.Operation.ADDITION))
                .addBonus(ModAttributes.GENERIC_SWIM_SPEED_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_ICE_INGOT_CARROT, "ds_ice_ingot_swim",0.20,AttributeModifier.Operation.MULTIPLY_BASE)));

        // dragonsteel_ice_block_carrot 冰龙钢块附魔
        map.put("ate_carrotlegacy_dragonsteel_ice_block_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_ICE_BLOCK_CARROT, "ds_ice_block_all_dmg",0.50,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_ICE_BLOCK_CARROT, "ds_ice_block_armor",1.00,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_ICE_BLOCK_CARROT, "ds_ice_block_tough",1.00,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_ICE_BLOCK_CARROT, "ds_ice_block_all_resist",0.20,AttributeModifier.Operation.ADDITION))
                //专属
                .addBonus(ModAttributes.GENERIC_NIGHT_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_ICE_BLOCK_CARROT, "ds_ice_block_night_dmg",0.50,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_FALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_ICE_BLOCK_CARROT, "ds_ice_block_fall_resist",0.45,AttributeModifier.Operation.ADDITION))
                .addBonus(ModAttributes.GENERIC_SWIM_SPEED_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_ICE_BLOCK_CARROT, "ds_ice_block_swim",0.35,AttributeModifier.Operation.MULTIPLY_BASE)));

        // dragonsteel_lightning_ingot_carrot 闪电龙钢锭普通
        map.put("ate_carrotlegacy_dragonsteel_lightning_ingot_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_LIGHTNING_INGOT_CARROT, "ds_light_ingot_all_dmg",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_LIGHTNING_INGOT_CARROT, "ds_light_ingot_armor",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_LIGHTNING_INGOT_CARROT, "ds_light_ingot_tough",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_LIGHTNING_INGOT_CARROT, "ds_light_ingot_all_resist",0.10,AttributeModifier.Operation.ADDITION))
                //专属
                .addBonus(ModAttributes.GENERIC_DAY_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_LIGHTNING_INGOT_CARROT, "ds_light_ingot_day_dmg",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_NIGHT_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_LIGHTNING_INGOT_CARROT, "ds_light_ingot_night_dmg",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_MINING_SPEED_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_LIGHTNING_INGOT_CARROT, "ds_light_ingot_mining",0.25,AttributeModifier.Operation.MULTIPLY_BASE)));

        // dragonsteel_lightning_block_carrot 闪电龙钢块附魔
        map.put("ate_carrotlegacy_dragonsteel_lightning_block_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_LIGHTNING_BLOCK_CARROT, "ds_light_block_all_dmg",0.50,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_LIGHTNING_BLOCK_CARROT, "ds_light_block_armor",1.00,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_LIGHTNING_BLOCK_CARROT, "ds_light_block_tough",1.00,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_LIGHTNING_BLOCK_CARROT, "ds_light_block_all_resist",0.20,AttributeModifier.Operation.ADDITION))
                //专属
                .addBonus(ModAttributes.GENERIC_DAY_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_LIGHTNING_BLOCK_CARROT, "ds_light_block_day_dmg",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_NIGHT_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_LIGHTNING_BLOCK_CARROT, "ds_light_block_night_dmg",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_MINING_SPEED_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DRAGONSTEEL_LIGHTNING_BLOCK_CARROT, "ds_light_block_mining",0.45,AttributeModifier.Operation.MULTIPLY_BASE)));

        // fire_dragon_blood_carrot 火龙血普通
        map.put("ate_carrotlegacy_fire_dragon_blood_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_FIRE_DRAGON_BLOOD_CARROT, "fire_blood_all_dmg",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_FIRE_DRAGON_BLOOD_CARROT, "fire_blood_armor",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_FIRE_DRAGON_BLOOD_CARROT, "fire_blood_tough",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_FIRE_DRAGON_BLOOD_CARROT, "fire_blood_all_resist",0.10,AttributeModifier.Operation.ADDITION))
                //专属
                .addBonus(ModAttributes.GENERIC_DAY_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_FIRE_DRAGON_BLOOD_CARROT, "fire_blood_day_dmg",0.35,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_BURNING_TARGET_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_FIRE_DRAGON_BLOOD_CARROT, "fire_blood_burning_dmg",0.35,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_FIRE_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_FIRE_DRAGON_BLOOD_CARROT, "fire_blood_fire_resist",0.30,AttributeModifier.Operation.ADDITION)));

        // ice_dragon_blood_carrot 冰龙血普通
        map.put("ate_carrotlegacy_ice_dragon_blood_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_ICE_DRAGON_BLOOD_CARROT, "ice_blood_all_dmg",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_ICE_DRAGON_BLOOD_CARROT, "ice_blood_armor",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_ICE_DRAGON_BLOOD_CARROT, "ice_blood_tough",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_ICE_DRAGON_BLOOD_CARROT, "ice_blood_all_resist",0.10,AttributeModifier.Operation.ADDITION))
                //专属
                .addBonus(ModAttributes.GENERIC_NIGHT_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_ICE_DRAGON_BLOOD_CARROT, "ice_blood_night_dmg",0.35,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_FALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_ICE_DRAGON_BLOOD_CARROT, "ice_blood_fall_resist",0.30,AttributeModifier.Operation.ADDITION))
                .addBonus(ModAttributes.GENERIC_SWIM_SPEED_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_ICE_DRAGON_BLOOD_CARROT, "ice_blood_swim",0.25,AttributeModifier.Operation.MULTIPLY_BASE)));

        // lightning_dragon_blood_carrot 闪电龙血普通
        map.put("ate_carrotlegacy_lightning_dragon_blood_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_LIGHTNING_DRAGON_BLOOD_CARROT, "light_blood_all_dmg",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_LIGHTNING_DRAGON_BLOOD_CARROT, "light_blood_armor",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_LIGHTNING_DRAGON_BLOOD_CARROT, "light_blood_tough",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_LIGHTNING_DRAGON_BLOOD_CARROT, "light_blood_all_resist",0.10,AttributeModifier.Operation.ADDITION))
                //专属
                .addBonus(ModAttributes.GENERIC_DAY_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_LIGHTNING_DRAGON_BLOOD_CARROT, "light_blood_day_dmg",0.30,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_NIGHT_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_LIGHTNING_DRAGON_BLOOD_CARROT, "light_blood_night_dmg",0.30,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_MINING_SPEED_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_LIGHTNING_DRAGON_BLOOD_CARROT, "light_blood_mining",0.30,AttributeModifier.Operation.MULTIPLY_BASE)));

        // --------【非龙系11根：完全不添加那四套基础属性，只写专属】--------
        // cyclops_eye_carrot 独眼巨人之眼
        map.put("ate_carrotlegacy_cyclops_eye_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_UNDEAD_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_CYCLOPS_EYE_CARROT, "cyclops_eye_undead",0.20,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_CYCLOPS_EYE_CARROT, "cyclops_eye_alldmg",0.10,AttributeModifier.Operation.MULTIPLY_BASE)));

        // deathworm_tooth_carrot 死亡蠕虫牙
        map.put("ate_carrotlegacy_deathworm_tooth_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_LIFESTEAL_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DEATHWORM_TOOTH_CARROT, "deathworm_tooth_lifesteal",0.18,AttributeModifier.Operation.ADDITION))
                .addBonus(ModAttributes.GENERIC_MINING_SPEED_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_DEATHWORM_TOOTH_CARROT, "deathworm_tooth_mining",0.15,AttributeModifier.Operation.MULTIPLY_BASE)));

        // gorgon_head_carrot 蛇发女妖之首
        map.put("ate_carrotlegacy_gorgon_head_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_UNDEAD_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_GORGON_HEAD_CARROT, "gorgon_head_undead",0.22,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_GORGON_HEAD_CARROT, "gorgon_head_tough",0.15,AttributeModifier.Operation.MULTIPLY_BASE)));

        // hippocampus_fin_carrot 鹰马鳍
        map.put("ate_carrotlegacy_hippocampus_fin_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_SWIM_SPEED_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_HIPPOCAMPUS_FIN_CARROT, "hippo_fin_swim",0.30,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_AQUATIC_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_HIPPOCAMPUS_FIN_CARROT, "hippo_fin_aquatic",0.20,AttributeModifier.Operation.MULTIPLY_BASE)));

        // hydra_heart_carrot 九头蛇之心
        map.put("ate_carrotlegacy_hydra_heart_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_REGENERATION_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_HYDRA_HEART_CARROT, "hydra_heart_regen",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                        CarrotConfig.mod(IceAndFireCompat.UUID_HYDRA_HEART_CARROT, "hydra_heart_maxhp",0.20,AttributeModifier.Operation.MULTIPLY_BASE)));

        // sea_serpent_tooth_carrot 海蟒牙
        map.put("ate_carrotlegacy_sea_serpent_tooth_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_AQUATIC_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_SEA_SERPENT_TOOTH_CARROT, "seaserpent_tooth_aquatic",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_LIFESTEAL_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_SEA_SERPENT_TOOTH_CARROT, "seaserpent_tooth_lifesteal",0.15,AttributeModifier.Operation.ADDITION)));

        // siren_tear_carrot 塞壬之泪
        map.put("ate_carrotlegacy_siren_tear_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_LUCK_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_SIREN_TEAR_CARROT, "siren_tear_luck",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_SWIM_SPEED_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_SIREN_TEAR_CARROT, "siren_tear_swim",0.20,AttributeModifier.Operation.MULTIPLY_BASE)));

        // troll_skull_carrot 巨魔头骨
        map.put("ate_carrotlegacy_troll_skull_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_TROLL_SKULL_CARROT, "troll_skull_armor",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.KNOCKBACK_RESISTANCE,
                        CarrotConfig.mod(IceAndFireCompat.UUID_TROLL_SKULL_CARROT, "troll_skull_knockresist",0.10,AttributeModifier.Operation.ADDITION)));

        // silver_ingot_carrot 银锭普通（非龙，无基础四属性）
        map.put("ate_carrotlegacy_silver_ingot_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_UNDEAD_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_SILVER_INGOT_CARROT, "silver_ingot_undead",0.25,AttributeModifier.Operation.MULTIPLY_BASE)));

        // silver_block_carrot 银块附魔（非龙，无基础四属性）
        map.put("ate_carrotlegacy_silver_block_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_UNDEAD_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(IceAndFireCompat.UUID_SILVER_BLOCK_CARROT, "silver_block_undead",0.45,AttributeModifier.Operation.MULTIPLY_BASE)));
        // ====================== IceAndFire 冰火传说联动胡萝卜 结束 ======================
        // ====================== l2complements 莱特兰‑恶意扩展联动胡萝卜 开始 ======================
        // eternium_ingot_carrot｜永恒锭普通版（带全套四基础属性）
        map.put("ate_carrotlegacy_eternium_ingot_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(L2complementsCompat.UUID_ETERNIUM_INGOT_CARROT, "eternium_ingot_all_dmg",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(L2complementsCompat.UUID_ETERNIUM_INGOT_CARROT, "eternium_ingot_armor",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(L2complementsCompat.UUID_ETERNIUM_INGOT_CARROT, "eternium_ingot_tough",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(L2complementsCompat.UUID_ETERNIUM_INGOT_CARROT, "eternium_ingot_all_resist",0.10,AttributeModifier.Operation.ADDITION))
                //专属：幸运+15%
                .addBonus(ModAttributes.GENERIC_LUCK_PERCENT.get(),
                        CarrotConfig.mod(L2complementsCompat.UUID_ETERNIUM_INGOT_CARROT, "eternium_ingot_luck",0.15,AttributeModifier.Operation.MULTIPLY_BASE)));

        // eternium_block_carrot｜附魔永恒块（带全套四基础属性）
        map.put("ate_carrotlegacy_eternium_block_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(L2complementsCompat.UUID_ETERNIUM_BLOCK_CARROT, "eternium_block_all_dmg",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(L2complementsCompat.UUID_ETERNIUM_BLOCK_CARROT, "eternium_block_armor",0.60,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(L2complementsCompat.UUID_ETERNIUM_BLOCK_CARROT, "eternium_block_tough",0.60,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(L2complementsCompat.UUID_ETERNIUM_BLOCK_CARROT, "eternium_block_all_resist",0.15,AttributeModifier.Operation.ADDITION))
                //专属：幸运+25%
                .addBonus(ModAttributes.GENERIC_LUCK_PERCENT.get(),
                        CarrotConfig.mod(L2complementsCompat.UUID_ETERNIUM_BLOCK_CARROT, "eternium_block_luck",0.25,AttributeModifier.Operation.MULTIPLY_BASE)));

        // poseidite_ingot_carrot｜海神锭普通，无四基础，仅专属
        map.put("ate_carrotlegacy_poseidite_ingot_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_AQUATIC_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(L2complementsCompat.UUID_POSEIDITE_INGOT_CARROT, "poseidite_ingot_aquatic",0.30,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_SWIM_SPEED_PERCENT.get(),
                        CarrotConfig.mod(L2complementsCompat.UUID_POSEIDITE_INGOT_CARROT, "poseidite_ingot_swim",0.20,AttributeModifier.Operation.MULTIPLY_BASE)));

        // poseidite_block_carrot｜附魔海神块，无四基础，仅专属
        map.put("ate_carrotlegacy_poseidite_block_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_AQUATIC_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(L2complementsCompat.UUID_POSEIDITE_BLOCK_CARROT, "poseidite_block_aquatic",0.45,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_SWIM_SPEED_PERCENT.get(),
                        CarrotConfig.mod(L2complementsCompat.UUID_POSEIDITE_BLOCK_CARROT, "poseidite_block_swim",0.35,AttributeModifier.Operation.MULTIPLY_BASE)));

        // sculkium_ingot_carrot｜幽匿锭普通，无四基础，仅专属
        map.put("ate_carrotlegacy_sculkium_ingot_carrot", new CarrotBonusEntry()
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                        CarrotConfig.mod(L2complementsCompat.UUID_SCULKIUM_INGOT_CARROT, "sculkium_ingot_speed",0.20,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_UNDEAD_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(L2complementsCompat.UUID_SCULKIUM_INGOT_CARROT, "sculkium_ingot_undead",0.25,AttributeModifier.Operation.MULTIPLY_BASE)));

        // sculkium_block_carrot｜附魔幽匿块，无四基础，仅专属
        map.put("ate_carrotlegacy_sculkium_block_carrot", new CarrotBonusEntry()
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                        CarrotConfig.mod(L2complementsCompat.UUID_SCULKIUM_BLOCK_CARROT, "sculkium_block_speed",0.35,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_UNDEAD_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(L2complementsCompat.UUID_SCULKIUM_BLOCK_CARROT, "sculkium_block_undead",0.40,AttributeModifier.Operation.MULTIPLY_BASE)));

        // shulkerate_ingot_carrot｜潜影锭普通，无四基础，仅专属
        map.put("ate_carrotlegacy_shulkerate_ingot_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_FALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(L2complementsCompat.UUID_SHULKERATE_INGOT_CARROT, "shulkerate_ingot_fallresist",0.40,AttributeModifier.Operation.ADDITION)));

        // shulkerate_block_carrot｜附魔潜影块，无四基础，仅专属
        map.put("ate_carrotlegacy_shulkerate_block_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_FALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(L2complementsCompat.UUID_SHULKERATE_BLOCK_CARROT, "shulkerate_block_fallresist",0.60,AttributeModifier.Operation.ADDITION)));
        // ====================== l2complements 莱特兰‑恶意扩展联动胡萝卜 结束 ======================
        // ====================== MeetYourFight 迎战强敌联动胡萝卜 开始 ======================
        // mossy_tooth_carrot｜苔藓巨牙【前期BOSS，压低基础四属性】
        map.put("ate_carrotlegacy_mossy_tooth_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(MeetYourFightCompat.UUID_MOSSY_TOOTH_CARROT, "mossy_tooth_all_dmg",0.10,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(MeetYourFightCompat.UUID_MOSSY_TOOTH_CARROT, "mossy_tooth_armor",0.20,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(MeetYourFightCompat.UUID_MOSSY_TOOTH_CARROT, "mossy_tooth_tough",0.20,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(MeetYourFightCompat.UUID_MOSSY_TOOTH_CARROT, "mossy_tooth_all_resist",0.05,AttributeModifier.Operation.ADDITION))
                //专属：水生伤害+20%，亡灵伤害+15%
                .addBonus(ModAttributes.GENERIC_AQUATIC_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(MeetYourFightCompat.UUID_MOSSY_TOOTH_CARROT, "mossy_tooth_aquatic",0.20,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_UNDEAD_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(MeetYourFightCompat.UUID_MOSSY_TOOTH_CARROT, "mossy_tooth_undead",0.15,AttributeModifier.Operation.MULTIPLY_BASE)));

        // phantoplasm_carrot｜幽魂质【前期BOSS，压低基础四属性】
        map.put("ate_carrotlegacy_phantoplasm_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(MeetYourFightCompat.UUID_PHANTOPLASM_CARROT, "phantoplasm_all_dmg",0.10,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(MeetYourFightCompat.UUID_PHANTOPLASM_CARROT, "phantoplasm_armor",0.20,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(MeetYourFightCompat.UUID_PHANTOPLASM_CARROT, "phantoplasm_tough",0.20,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(MeetYourFightCompat.UUID_PHANTOPLASM_CARROT, "phantoplasm_all_resist",0.05,AttributeModifier.Operation.ADDITION))
                //专属：魔法伤害+20%，夜间伤害+15%
                .addBonus(ModAttributes.GENERIC_MAGIC_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(MeetYourFightCompat.UUID_PHANTOPLASM_CARROT, "phantoplasm_magic",0.20,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_NIGHT_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(MeetYourFightCompat.UUID_PHANTOPLASM_CARROT, "phantoplasm_night",0.15,AttributeModifier.Operation.MULTIPLY_BASE)));

        // fortunes_favor_carrot｜命运眷顾【中后期BOSS标准四基础】
        map.put("ate_carrotlegacy_fortunes_favor_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(MeetYourFightCompat.UUID_FORTUNES_FAVOR_CARROT, "fortunes_favor_all_dmg",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(MeetYourFightCompat.UUID_FORTUNES_FAVOR_CARROT, "fortunes_favor_armor",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(MeetYourFightCompat.UUID_FORTUNES_FAVOR_CARROT, "fortunes_favor_tough",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(MeetYourFightCompat.UUID_FORTUNES_FAVOR_CARROT, "fortunes_favor_all_resist",0.10,AttributeModifier.Operation.ADDITION))
                //专属：幸运+30%，全伤害额外+12%
                .addBonus(ModAttributes.GENERIC_LUCK_PERCENT.get(),
                        CarrotConfig.mod(MeetYourFightCompat.UUID_FORTUNES_FAVOR_CARROT, "fortunes_favor_luck",0.30,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(MeetYourFightCompat.UUID_FORTUNES_FAVOR_CARROT, "fortunes_favor_extra_dmg",0.12,AttributeModifier.Operation.MULTIPLY_BASE)));

        // violet_bloom_carrot｜紫罗兰绽花【中后期BOSS标准四基础】
        map.put("ate_carrotlegacy_violet_bloom_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(MeetYourFightCompat.UUID_VIOLET_BLOOM_CARROT, "violet_bloom_all_dmg",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(MeetYourFightCompat.UUID_VIOLET_BLOOM_CARROT, "violet_bloom_armor",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(MeetYourFightCompat.UUID_VIOLET_BLOOM_CARROT, "violet_bloom_tough",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(MeetYourFightCompat.UUID_VIOLET_BLOOM_CARROT, "violet_bloom_all_resist",0.10,AttributeModifier.Operation.ADDITION))
                //专属：飞行速度+22%，近战吸血+18%
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.FLYING_SPEED,
                        CarrotConfig.mod(MeetYourFightCompat.UUID_VIOLET_BLOOM_CARROT, "violet_bloom_speed",0.2,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_LIFESTEAL_PERCENT.get(),
                        CarrotConfig.mod(MeetYourFightCompat.UUID_VIOLET_BLOOM_CARROT, "violet_bloom_lifesteal",0.2,AttributeModifier.Operation.ADDITION)));
        // ====================== MeetYourFight 迎战强敌联动胡萝卜 结束 ======================
        // ====================== Aquaculture2 水产业2联动胡萝卜 开始 ======================
        // neptunium_ingot_carrot｜海王锭‑普通版【移除四基础，仅保留海洋专属】
        map.put("ate_carrotlegacy_neptunium_ingot_carrot", new CarrotBonusEntry()
                //专属，不再添加全伤害/护甲/韧性/全伤减免四件套
                .addBonus(ModAttributes.GENERIC_AQUATIC_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(Aquaculture2Compat.UUID_NEPTUNIUM_INGOT_CARROT, "neptunium_ingot_aquatic",0.30,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_SWIM_SPEED_PERCENT.get(),
                        CarrotConfig.mod(Aquaculture2Compat.UUID_NEPTUNIUM_INGOT_CARROT, "neptunium_ingot_swim",0.25,AttributeModifier.Operation.MULTIPLY_BASE)));

        // neptunium_block_carrot｜海王块‑附魔版【移除四基础，仅保留海洋专属】
        map.put("ate_carrotlegacy_neptunium_block_carrot", new CarrotBonusEntry()
                //专属，不再添加全伤害/护甲/韧性/全伤减免四件套
                .addBonus(ModAttributes.GENERIC_AQUATIC_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(Aquaculture2Compat.UUID_NEPTUNIUM_BLOCK_CARROT, "neptunium_block_aquatic",0.45,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_SWIM_SPEED_PERCENT.get(),
                        CarrotConfig.mod(Aquaculture2Compat.UUID_NEPTUNIUM_BLOCK_CARROT, "neptunium_block_swim",0.40,AttributeModifier.Operation.MULTIPLY_BASE)));
        // ====================== Aquaculture2 水产业2联动胡萝卜 结束 ======================
        // ====================== LegendaryMonsters 传奇怪物联动胡萝卜 开始 ======================
        // air_rune_carrot｜云魔【真BOSS完整四基础】
        map.put("ate_carrotlegacy_air_rune_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_AIR_RUNE_CARROT, "air_rune_all_dmg",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_AIR_RUNE_CARROT, "air_rune_armor",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_AIR_RUNE_CARROT, "air_rune_tough",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_AIR_RUNE_CARROT, "air_rune_all_resist",0.10,AttributeModifier.Operation.ADDITION))
                //专属：综合飞行速度+30%，移动速度+20%
                .addBonus(ModAttributes.GENERIC_FLY_SPEED_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_AIR_RUNE_CARROT, "air_rune_fly_speed",0.30,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_AIR_RUNE_CARROT, "air_rune_move_speed",0.20,AttributeModifier.Operation.MULTIPLY_BASE)));

        // corrupted_soul_carrot｜堕落圣骑【真BOSS完整四基础】
        map.put("ate_carrotlegacy_corrupted_soul_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_CORRUPTED_SOUL_CARROT, "corrupted_soul_all_dmg",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_CORRUPTED_SOUL_CARROT, "corrupted_soul_armor",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_CORRUPTED_SOUL_CARROT, "corrupted_soul_tough",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_CORRUPTED_SOUL_CARROT, "corrupted_soul_all_resist",0.10,AttributeModifier.Operation.ADDITION))
                //专属：亡灵伤害+35%，近战吸血倍率+20%
                .addBonus(ModAttributes.GENERIC_UNDEAD_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_CORRUPTED_SOUL_CARROT, "corrupted_soul_undead",0.35,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_LIFESTEAL_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_CORRUPTED_SOUL_CARROT, "corrupted_soul_lifesteal",0.20,AttributeModifier.Operation.ADDITION)));

        // anchor_handle_carrot｜湮灭构造体【真BOSS完整四基础】
        map.put("ate_carrotlegacy_anchor_handle_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_ANCHOR_HANDLE_CARROT, "anchor_handle_all_dmg",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_ANCHOR_HANDLE_CARROT, "anchor_handle_armor",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_ANCHOR_HANDLE_CARROT, "anchor_handle_tough",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_ANCHOR_HANDLE_CARROT, "anchor_handle_all_resist",0.10,AttributeModifier.Operation.ADDITION))
                //专属：吸血倍率+20%，凋零伤害抗性+30%
                .addBonus(ModAttributes.GENERIC_LIFESTEAL_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_ANCHOR_HANDLE_CARROT, "anchor_handle_lifesteal",0.20,AttributeModifier.Operation.ADDITION))
                .addBonus(ModAttributes.GENERIC_WITHER_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_ANCHOR_HANDLE_CARROT, "anchor_handle_wither_resist",0.30,AttributeModifier.Operation.ADDITION)));

        // chorus_crystal_carrot｜紫颂水晶【小BOSS削弱四基础】
        map.put("ate_carrotlegacy_chorus_crystal_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_CHORUS_CRYSTAL_CARROT, "chorus_crystal_all_dmg",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_CHORUS_CRYSTAL_CARROT, "chorus_crystal_armor",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_CHORUS_CRYSTAL_CARROT, "chorus_crystal_tough",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_CHORUS_CRYSTAL_CARROT, "chorus_crystal_all_resist",0.05,AttributeModifier.Operation.ADDITION))
                //专属：夜间伤害+25%，摔落伤害减免+20%
                .addBonus(ModAttributes.GENERIC_NIGHT_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_CHORUS_CRYSTAL_CARROT, "chorus_crystal_night",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_FALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_CHORUS_CRYSTAL_CARROT, "chorus_crystal_fallresist",0.20,AttributeModifier.Operation.ADDITION)));

        // crystal_of_sandstorm_carrot｜沙暴水晶【小BOSS削弱四基础】
        map.put("ate_carrotlegacy_crystal_of_sandstorm_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_CRYSTAL_OF_SANDSTORM_CARROT, "sandstorm_all_dmg",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_CRYSTAL_OF_SANDSTORM_CARROT, "sandstorm_armor",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_CRYSTAL_OF_SANDSTORM_CARROT, "sandstorm_tough",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_CRYSTAL_OF_SANDSTORM_CARROT, "sandstorm_all_resist",0.05,AttributeModifier.Operation.ADDITION))
                //专属：白天伤害+25%，移动速度+20%
                .addBonus(ModAttributes.GENERIC_DAY_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_CRYSTAL_OF_SANDSTORM_CARROT, "sandstorm_day",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_CRYSTAL_OF_SANDSTORM_CARROT, "sandstorm_speed",0.20,AttributeModifier.Operation.MULTIPLY_BASE)));

        // dinosaur_bone_carrot｜恐龙骨【小BOSS削弱四基础】
        map.put("ate_carrotlegacy_dinosaur_bone_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_DINOSAUR_BONE_CARROT, "dino_bone_all_dmg",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_DINOSAUR_BONE_CARROT, "dino_bone_armor",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_DINOSAUR_BONE_CARROT, "dino_bone_tough",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_DINOSAUR_BONE_CARROT, "dino_bone_all_resist",0.05,AttributeModifier.Operation.ADDITION))
                //专属：全部伤害额外+20%，挖掘速度+15%
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_DINOSAUR_BONE_CARROT, "dino_bone_extra_dmg",0.20,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_MINING_SPEED_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_DINOSAUR_BONE_CARROT, "dino_bone_mining",0.15,AttributeModifier.Operation.MULTIPLY_BASE)));

        // entity_warper_carrot｜实体扭曲物【小BOSS削弱四基础】
        map.put("ate_carrotlegacy_entity_warper_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_ENTITY_WARPER_CARROT, "warper_all_dmg",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_ENTITY_WARPER_CARROT, "warper_armor",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_ENTITY_WARPER_CARROT, "warper_tough",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_ENTITY_WARPER_CARROT, "warper_all_resist",0.05,AttributeModifier.Operation.ADDITION))
                //专属：魔法伤害+20%，夜间伤害+15%
                .addBonus(ModAttributes.GENERIC_MAGIC_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_ENTITY_WARPER_CARROT, "warper_magic",0.20,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_NIGHT_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_ENTITY_WARPER_CARROT, "warper_night",0.15,AttributeModifier.Operation.MULTIPLY_BASE)));

        // large_shulker_shell_carrot｜大潜影壳【小BOSS削弱四基础】
        map.put("ate_carrotlegacy_large_shulker_shell_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_LARGE_SHULKER_SHELL_CARROT, "shulker_shell_all_dmg",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_LARGE_SHULKER_SHELL_CARROT, "shulker_shell_armor",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_LARGE_SHULKER_SHELL_CARROT, "shulker_shell_tough",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_LARGE_SHULKER_SHELL_CARROT, "shulker_shell_all_resist",0.05,AttributeModifier.Operation.ADDITION))
                //专属：摔落伤害减免+25%，综合飞行速度+15%
                .addBonus(ModAttributes.GENERIC_FALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_LARGE_SHULKER_SHELL_CARROT, "shulker_shell_fallresist",0.25,AttributeModifier.Operation.ADDITION))
                .addBonus(ModAttributes.GENERIC_FLY_SPEED_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_LARGE_SHULKER_SHELL_CARROT, "shulker_shell_fly",0.15,AttributeModifier.Operation.MULTIPLY_BASE)));

        // lava_eaters_skin_carrot｜熔岩吞噬者外皮【小BOSS削弱四基础】
        map.put("ate_carrotlegacy_lava_eaters_skin_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_LAVA_EATERS_SKIN_CARROT, "lava_skin_all_dmg",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_LAVA_EATERS_SKIN_CARROT, "lava_skin_armor",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_LAVA_EATERS_SKIN_CARROT, "lava_skin_tough",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_LAVA_EATERS_SKIN_CARROT, "lava_skin_all_resist",0.05,AttributeModifier.Operation.ADDITION))
                //专属：对燃烧目标伤害+30%，火焰伤害抗性+30%
                .addBonus(ModAttributes.GENERIC_BURNING_TARGET_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_LAVA_EATERS_SKIN_CARROT, "lava_skin_burning",0.30,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_FIRE_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_LAVA_EATERS_SKIN_CARROT, "lava_skin_fire_resist",0.30,AttributeModifier.Operation.ADDITION)));

        // nature_crystal_lush_carrot｜繁茂自然水晶【小BOSS削弱四基础】
        map.put("ate_carrotlegacy_nature_crystal_lush_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_NATURE_CRYSTAL_LUSH_CARROT, "nature_crystal_all_dmg",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_NATURE_CRYSTAL_LUSH_CARROT, "nature_crystal_armor",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_NATURE_CRYSTAL_LUSH_CARROT, "nature_crystal_tough",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_NATURE_CRYSTAL_LUSH_CARROT, "nature_crystal_all_resist",0.05,AttributeModifier.Operation.ADDITION))
                //专属：再生倍率+15%，游泳速度+20%
                .addBonus(ModAttributes.GENERIC_REGENERATION_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_NATURE_CRYSTAL_LUSH_CARROT, "nature_crystal_regen",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_SWIM_SPEED_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_NATURE_CRYSTAL_LUSH_CARROT, "nature_crystal_swim",0.20,AttributeModifier.Operation.MULTIPLY_BASE)));

        // portal_shard_carrot｜传送门碎片【小BOSS削弱四基础】
        map.put("ate_carrotlegacy_portal_shard_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_PORTAL_SHARD_CARROT, "portal_shard_all_dmg",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_PORTAL_SHARD_CARROT, "portal_shard_armor",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_PORTAL_SHARD_CARROT, "portal_shard_tough",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_PORTAL_SHARD_CARROT, "portal_shard_all_resist",0.05,AttributeModifier.Operation.ADDITION))
                //专属：下界伤害抗性+25%，幸运倍率+15%
                .addBonus(ModAttributes.GENERIC_NETHER_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_PORTAL_SHARD_CARROT, "portal_shard_nether_resist",0.25,AttributeModifier.Operation.ADDITION))
                .addBonus(ModAttributes.GENERIC_LUCK_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_PORTAL_SHARD_CARROT, "portal_shard_luck",0.15,AttributeModifier.Operation.MULTIPLY_BASE)));

        // primal_ice_shard_carrot｜原始冰碎片【小BOSS削弱四基础】
        map.put("ate_carrotlegacy_primal_ice_shard_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_PRIMAL_ICE_SHARD_CARROT, "ice_shard_all_dmg",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_PRIMAL_ICE_SHARD_CARROT, "ice_shard_armor",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_PRIMAL_ICE_SHARD_CARROT, "ice_shard_tough",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_PRIMAL_ICE_SHARD_CARROT, "ice_shard_all_resist",0.05,AttributeModifier.Operation.ADDITION))
                //专属：摔落伤害减免+25%，游泳速度+18%
                .addBonus(ModAttributes.GENERIC_FALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_PRIMAL_ICE_SHARD_CARROT, "ice_shard_fallresist",0.25,AttributeModifier.Operation.ADDITION))
                .addBonus(ModAttributes.GENERIC_SWIM_SPEED_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_PRIMAL_ICE_SHARD_CARROT, "ice_shard_swim",0.18,AttributeModifier.Operation.MULTIPLY_BASE)));

        // withered_bone_carrot｜凋零骨【小BOSS削弱四基础】
        map.put("ate_carrotlegacy_withered_bone_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_WITHERED_BONE_CARROT, "withered_bone_all_dmg",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_WITHERED_BONE_CARROT, "withered_bone_armor",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_WITHERED_BONE_CARROT, "withered_bone_tough",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_WITHERED_BONE_CARROT, "withered_bone_all_resist",0.05,AttributeModifier.Operation.ADDITION))
                //专属：亡灵伤害+30%，凋零伤害抗性+20%
                .addBonus(ModAttributes.GENERIC_UNDEAD_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_WITHERED_BONE_CARROT, "withered_bone_undead",0.30,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_WITHER_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(LegendaryMonstersCompat.UUID_WITHERED_BONE_CARROT, "withered_bone_wither_resist",0.20,AttributeModifier.Operation.ADDITION)));
        // ====================== LegendaryMonsters 传奇怪物联动胡萝卜 结束 ======================
        // ====================== BossesOfMassDestruction 祸乱鬼魅联动胡萝卜 开始 ======================
        // ancient_anima_carrot｜远古灵骸【削弱版四基础】
        map.put("ate_carrotlegacy_ancient_anima_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(BossesOfMassDestructionCompat.UUID_ANCIENT_ANIMA_CARROT, "ancient_anima_all_dmg",0.10,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(BossesOfMassDestructionCompat.UUID_ANCIENT_ANIMA_CARROT, "ancient_anima_armor",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(BossesOfMassDestructionCompat.UUID_ANCIENT_ANIMA_CARROT, "ancient_anima_tough",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(BossesOfMassDestructionCompat.UUID_ANCIENT_ANIMA_CARROT, "ancient_anima_all_resist",0.04,AttributeModifier.Operation.ADDITION))
                //专属：再生倍率+18%，亡灵伤害+22%
                .addBonus(ModAttributes.GENERIC_REGENERATION_PERCENT.get(),
                        CarrotConfig.mod(BossesOfMassDestructionCompat.UUID_ANCIENT_ANIMA_CARROT, "ancient_anima_regen",0.18,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_UNDEAD_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(BossesOfMassDestructionCompat.UUID_ANCIENT_ANIMA_CARROT, "ancient_anima_undead",0.22,AttributeModifier.Operation.MULTIPLY_BASE)));

        // blazing_eye_carrot｜焚眼【削弱版四基础】
        map.put("ate_carrotlegacy_blazing_eye_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(BossesOfMassDestructionCompat.UUID_BLAZING_EYE_CARROT, "blazing_eye_all_dmg",0.10,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(BossesOfMassDestructionCompat.UUID_BLAZING_EYE_CARROT, "blazing_eye_armor",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(BossesOfMassDestructionCompat.UUID_BLAZING_EYE_CARROT, "blazing_eye_tough",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(BossesOfMassDestructionCompat.UUID_BLAZING_EYE_CARROT, "blazing_eye_all_resist",0.04,AttributeModifier.Operation.ADDITION))
                //专属：燃烧目标伤害+25%，火焰抗性+22%
                .addBonus(ModAttributes.GENERIC_BURNING_TARGET_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(BossesOfMassDestructionCompat.UUID_BLAZING_EYE_CARROT, "blazing_eye_burning",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_FIRE_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(BossesOfMassDestructionCompat.UUID_BLAZING_EYE_CARROT, "blazing_eye_fire_resist",0.22,AttributeModifier.Operation.ADDITION)));

        // obsidian_heart_carrot｜黑曜石之心【削弱版四基础】
        map.put("ate_carrotlegacy_obsidian_heart_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(BossesOfMassDestructionCompat.UUID_OBSIDIAN_HEART_CARROT, "obsidian_heart_all_dmg",0.10,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(BossesOfMassDestructionCompat.UUID_OBSIDIAN_HEART_CARROT, "obsidian_heart_armor",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(BossesOfMassDestructionCompat.UUID_OBSIDIAN_HEART_CARROT, "obsidian_heart_tough",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(BossesOfMassDestructionCompat.UUID_OBSIDIAN_HEART_CARROT, "obsidian_heart_all_resist",0.04,AttributeModifier.Operation.ADDITION))
                //专属：爆炸抗性+20%，韧性额外+12%
                .addBonus(ModAttributes.GENERIC_EXPLOSION_RESIST_PERCENT.get(),
                        CarrotConfig.mod(BossesOfMassDestructionCompat.UUID_OBSIDIAN_HEART_CARROT, "obsidian_heart_explosion",0.20,AttributeModifier.Operation.ADDITION))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(BossesOfMassDestructionCompat.UUID_OBSIDIAN_HEART_CARROT, "obsidian_heart_tough_extra",0.12,AttributeModifier.Operation.MULTIPLY_BASE)));

        // void_thorn_carrot｜虚空棘刺【削弱版四基础】
        map.put("ate_carrotlegacy_void_thorn_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(BossesOfMassDestructionCompat.UUID_VOID_THORN_CARROT, "void_thorn_all_dmg",0.10,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(BossesOfMassDestructionCompat.UUID_VOID_THORN_CARROT, "void_thorn_armor",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(BossesOfMassDestructionCompat.UUID_VOID_THORN_CARROT, "void_thorn_tough",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(BossesOfMassDestructionCompat.UUID_VOID_THORN_CARROT, "void_thorn_all_resist",0.04,AttributeModifier.Operation.ADDITION))
                //专属：凋零抗性+24%，移动速度+16%
                .addBonus(ModAttributes.GENERIC_WITHER_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(BossesOfMassDestructionCompat.UUID_VOID_THORN_CARROT, "void_thorn_wither_resist",0.24,AttributeModifier.Operation.ADDITION))
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                        CarrotConfig.mod(BossesOfMassDestructionCompat.UUID_VOID_THORN_CARROT, "void_thorn_speed",0.16,AttributeModifier.Operation.MULTIPLY_BASE)));
        // ====================== BossesOfMassDestruction 祸乱鬼魅联动胡萝卜 结束 ======================
        // ====================== MowziesMobs 穆兹生物联动胡萝卜 开始 ======================
        // grant_suns_blessing_carrot｜太阳祝福【削弱版四基础】
        map.put("ate_carrotlegacy_grant_suns_blessing_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(MowziesMobsCompat.UUID_GRANT_SUNS_BLESSING_CARROT, "sun_blessing_all_dmg",0.10,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(MowziesMobsCompat.UUID_GRANT_SUNS_BLESSING_CARROT, "sun_blessing_armor",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(MowziesMobsCompat.UUID_GRANT_SUNS_BLESSING_CARROT, "sun_blessing_tough",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(MowziesMobsCompat.UUID_GRANT_SUNS_BLESSING_CARROT, "sun_blessing_all_resist",0.04,AttributeModifier.Operation.ADDITION))
                //专属：白天伤害增幅+20%，火焰抗性+15%
                .addBonus(ModAttributes.GENERIC_DAY_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(MowziesMobsCompat.UUID_GRANT_SUNS_BLESSING_CARROT, "sun_blessing_day_dmg",0.20,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_FIRE_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(MowziesMobsCompat.UUID_GRANT_SUNS_BLESSING_CARROT, "sun_blessing_fire_resist",0.15,AttributeModifier.Operation.ADDITION)));

        // icecrystal_carrot｜冰晶【削弱版四基础】
        map.put("ate_carrotlegacy_icecrystal_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(MowziesMobsCompat.UUID_ICECRYSTAL_CARROT, "icecrystal_all_dmg",0.10,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(MowziesMobsCompat.UUID_ICECRYSTAL_CARROT, "icecrystal_armor",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(MowziesMobsCompat.UUID_ICECRYSTAL_CARROT, "icecrystal_tough",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(MowziesMobsCompat.UUID_ICECRYSTAL_CARROT, "icecrystal_all_resist",0.04,AttributeModifier.Operation.ADDITION))
                //专属：夜晚伤害增幅+20%，摔落抗性+15%
                .addBonus(ModAttributes.GENERIC_NIGHT_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(MowziesMobsCompat.UUID_ICECRYSTAL_CARROT, "icecrystal_night_dmg",0.20,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_FALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(MowziesMobsCompat.UUID_ICECRYSTAL_CARROT, "icecrystal_fall_resist",0.15,AttributeModifier.Operation.ADDITION)));

        // wrought_helmet_carrot｜锻铁头盔【削弱版四基础】
        map.put("ate_carrotlegacy_wrought_helmet_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(MowziesMobsCompat.UUID_WROUGHT_HELMET_CARROT, "wrought_all_dmg",0.10,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(MowziesMobsCompat.UUID_WROUGHT_HELMET_CARROT, "wrought_armor",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(MowziesMobsCompat.UUID_WROUGHT_HELMET_CARROT, "wrought_tough",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(MowziesMobsCompat.UUID_WROUGHT_HELMET_CARROT, "wrought_all_resist",0.04,AttributeModifier.Operation.ADDITION))
                //专属：护甲倍率+10%，击退抗性（原版ADDITION）
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(MowziesMobsCompat.UUID_WROUGHT_HELMET_CARROT, "wrought_armor_extra",0.10,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(Attributes.KNOCKBACK_RESISTANCE,
                        CarrotConfig.mod(MowziesMobsCompat.UUID_WROUGHT_HELMET_CARROT, "wrought_knockback_resist",0.15,AttributeModifier.Operation.ADDITION)));
        // ====================== MowziesMobs 穆兹生物联动胡萝卜 结束 ======================
        // ====================== EEEAB's Mobs eeeabsmobs 联动胡萝卜 开始 ======================
        // chain_gear_carrot｜锁链齿轮【慷慨版四基础】
        map.put("ate_carrotlegacy_chain_gear_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(EeeabsMobsCompat.UUID_CHAIN_GEAR, "chain_all_dmg",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(EeeabsMobsCompat.UUID_CHAIN_GEAR, "chain_armor",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(EeeabsMobsCompat.UUID_CHAIN_GEAR, "chain_tough",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(EeeabsMobsCompat.UUID_CHAIN_GEAR, "chain_resist",0.10,AttributeModifier.Operation.ADDITION))
                //专属：攻速+15%、亡灵伤害+20%
                .addBonus(Attributes.ATTACK_SPEED,
                        CarrotConfig.mod(EeeabsMobsCompat.UUID_CHAIN_GEAR, "chain_atk_speed",0.15,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_UNDEAD_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(EeeabsMobsCompat.UUID_CHAIN_GEAR, "chain_undead_dmg",0.20,AttributeModifier.Operation.MULTIPLY_BASE)));

        // guardian_core_carrot｜守卫核心【慷慨版四基础】
        map.put("ate_carrotlegacy_guardian_core_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(EeeabsMobsCompat.UUID_GUARDIAN_CORE, "core_all_dmg",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(EeeabsMobsCompat.UUID_GUARDIAN_CORE, "core_armor",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(EeeabsMobsCompat.UUID_GUARDIAN_CORE, "core_tough",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(EeeabsMobsCompat.UUID_GUARDIAN_CORE, "core_resist",0.10,AttributeModifier.Operation.ADDITION))
                //专属：吸血+15%、凋零抗性+20%
                .addBonus(ModAttributes.GENERIC_LIFESTEAL_PERCENT.get(),
                        CarrotConfig.mod(EeeabsMobsCompat.UUID_GUARDIAN_CORE, "core_lifesteal",0.15,AttributeModifier.Operation.ADDITION))
                .addBonus(ModAttributes.GENERIC_WITHER_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(EeeabsMobsCompat.UUID_GUARDIAN_CORE, "core_wither_resist",0.20,AttributeModifier.Operation.ADDITION)));

        // guardian_cube_carrot｜守卫方块【慷慨版四基础】
        map.put("ate_carrotlegacy_guardian_cube_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(EeeabsMobsCompat.UUID_GUARDIAN_CUBE, "cube_all_dmg",0.25,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(EeeabsMobsCompat.UUID_GUARDIAN_CUBE, "cube_armor",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(EeeabsMobsCompat.UUID_GUARDIAN_CUBE, "cube_tough",0.40,AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(EeeabsMobsCompat.UUID_GUARDIAN_CUBE, "cube_resist",0.10,AttributeModifier.Operation.ADDITION))
                //专属：原版击退抗性、爆炸伤害减免20%
                .addBonus(Attributes.KNOCKBACK_RESISTANCE,
                        CarrotConfig.mod(EeeabsMobsCompat.UUID_GUARDIAN_CUBE, "cube_knockback",0.20,AttributeModifier.Operation.ADDITION))
                .addBonus(ModAttributes.GENERIC_EXPLOSION_RESIST_PERCENT.get(),
                        CarrotConfig.mod(EeeabsMobsCompat.UUID_GUARDIAN_CUBE, "cube_explosion_resist",0.20,AttributeModifier.Operation.ADDITION)));
        // ====================== EEEAB's Mobs 联动胡萝卜 结束 ======================

        // ====================== 莱特兰-恶意 联动胡萝卜 开始 ======================
        // 材料胡萝卜：伤害高、但带来额外承伤（addPenalty 允许负减免，不做绝对值归一）
        map.put("ate_l2hostility_chaos_ingot_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(UUID_L2H_CHAOS_INGOT, "l2h_chaos_ingot_damage", 0.25D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_CHAOS_INGOT, "l2h_chaos_ingot_resist", 0.10D, AttributeModifier.Operation.ADDITION)));

        map.put("ate_l2hostility_miracle_ingot_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(UUID_L2H_MIRACLE_INGOT, "l2h_miracle_ingot_damage", 0.25D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_MIRACLE_INGOT, "l2h_miracle_ingot_resist", 0.10D, AttributeModifier.Operation.ADDITION)));

        map.put("ate_l2hostility_miracle_powder_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(UUID_L2H_MIRACLE_POWDER, "l2h_miracle_powder_damage", 0.12D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_MIRACLE_POWDER, "l2h_miracle_powder_resist", 0.05D, AttributeModifier.Operation.ADDITION)));

        map.put("ate_l2hostility_hostility_essence_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(UUID_L2H_HOSTILITY_ESSENCE, "l2h_essence_damage", 0.12D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_HOSTILITY_ESSENCE, "l2h_essence_resist", 0.05D, AttributeModifier.Operation.ADDITION)));

        map.put("ate_l2hostility_chaos_block_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(UUID_L2H_CHAOS_BLOCK, "l2h_chaos_block_damage", 0.40D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_CHAOS_BLOCK, "l2h_chaos_block_resist", 0.18D, AttributeModifier.Operation.ADDITION)));

        map.put("ate_l2hostility_miracle_block_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(UUID_L2H_MIRACLE_BLOCK, "l2h_miracle_block_damage", 0.40D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_MIRACLE_BLOCK, "l2h_miracle_block_resist", 0.18D, AttributeModifier.Operation.ADDITION)));

        // 词条胡萝卜
        map.put("ate_l2hostility_regenerate_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_REGENERATION_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_REGENERATE, "l2h_regenerate_regen", 0.15D, AttributeModifier.Operation.MULTIPLY_BASE)));

        map.put("ate_l2hostility_protection_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_PROTECTION, "l2h_protection_resist", 0.05D, AttributeModifier.Operation.ADDITION)));

        map.put("ate_l2hostility_speedy_carrot", new CarrotBonusEntry()
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                        CarrotConfig.mod(UUID_L2H_SPEEDY, "l2h_speedy_speed", 0.03D, AttributeModifier.Operation.MULTIPLY_BASE)));

        map.put("ate_l2hostility_tank_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_TANK, "l2h_tank_armor", 0.08D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_TANK, "l2h_tank_toughness", 0.10D, AttributeModifier.Operation.MULTIPLY_BASE)));

        map.put("ate_l2hostility_withering_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_WITHER_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_WITHERING, "l2h_withering_resist", 0.15D, AttributeModifier.Operation.ADDITION)));

        map.put("ate_l2hostility_flame_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_BURNING_TARGET_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_FIERY, "l2h_fiery_damage", 0.10D, AttributeModifier.Operation.MULTIPLY_BASE)));

        map.put("ate_l2hostility_drain_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_DEBUFFED_TARGET_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_DRAIN, "l2h_drain_damage", 0.10D, AttributeModifier.Operation.MULTIPLY_BASE)));

        map.put("ate_l2hostility_reflect_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_DAMAGE_REFLECT_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_REFLECT, "l2h_reflect_ratio", 0.20D, AttributeModifier.Operation.ADDITION)));

        map.put("ate_l2hostility_dementor_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_PHYSICAL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_DEMENTOR, "l2h_dementor_resist", 1.00D, AttributeModifier.Operation.ADDITION)));

        map.put("ate_l2hostility_dispelling_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_MAGIC_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_DISPELLING, "l2h_dispelling_resist", 1.00D, AttributeModifier.Operation.ADDITION)));

        map.put("ate_l2hostility_freezing_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_FREEZE_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_FREEZING, "l2h_freezing_resist", 0.25D, AttributeModifier.Operation.ADDITION)));

        map.put("ate_l2hostility_adaptive_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_ADAPTIVE, "l2h_adaptive_resist", 0.10D, AttributeModifier.Operation.ADDITION)));

        map.put("ate_l2hostility_corrosion_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ARMOR_PIERCE_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_CORROSION, "l2h_corrosion_pierce", 0.08D, AttributeModifier.Operation.ADDITION)));

        map.put("ate_l2hostility_erosion_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_ARMOR_PIERCE_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_EROSION, "l2h_erosion_pierce", 0.15D, AttributeModifier.Operation.ADDITION)));

        map.put("ate_l2hostility_undying_carrot", new CarrotBonusEntry()
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,
                        CarrotConfig.mod(UUID_L2H_UNDYING, "l2h_undying_health", 0.25D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_UNDYING, "l2h_undying_resist", 0.10D, AttributeModifier.Operation.ADDITION)));

        map.put("ate_l2hostility_cursed_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_UNDEAD_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_CURSED, "l2h_cursed_undead_damage", 0.10D, AttributeModifier.Operation.MULTIPLY_BASE)));

        map.put("ate_l2hostility_soul_burner_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_BURNING_TARGET_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_SOUL_BURNER, "l2h_soul_burner_damage", 0.20D, AttributeModifier.Operation.MULTIPLY_BASE)));

        // ===== 恶意词条：负面目标增伤主题，各带一项主题属性 =====
        map.put("ate_l2hostility_gravity_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_DEBUFFED_TARGET_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_GRAVITY, "l2h_gravity_debuff_damage", 0.10D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.KNOCKBACK_RESISTANCE,
                        CarrotConfig.mod(UUID_L2H_GRAVITY, "l2h_gravity_knock_resist", 0.10D, AttributeModifier.Operation.MULTIPLY_BASE)));

        map.put("ate_l2hostility_blindness_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_DEBUFFED_TARGET_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_BLINDNESS, "l2h_blindness_debuff_damage", 0.10D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_BLINDNESS, "l2h_blindness_toughness", 0.10D, AttributeModifier.Operation.MULTIPLY_BASE)));

        map.put("ate_l2hostility_weakness_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_DEBUFFED_TARGET_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_WEAKNESS, "l2h_weakness_debuff_damage", 0.10D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ALL_DAMAGE.get(),
                        CarrotConfig.mod(UUID_L2H_WEAKNESS, "l2h_weakness_alldamage", 0.08D, AttributeModifier.Operation.MULTIPLY_BASE)));

        map.put("ate_l2hostility_levitation_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_DEBUFFED_TARGET_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_LEVITATION, "l2h_levitation_debuff_damage", 0.10D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ELYTRA_SPEED_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_LEVITATION, "l2h_levitation_elytra", 0.10D, AttributeModifier.Operation.MULTIPLY_BASE)));

        map.put("ate_l2hostility_moonwalk_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_DEBUFFED_TARGET_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_MOONWALK, "l2h_moonwalk_debuff_damage", 0.10D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,
                        CarrotConfig.mod(UUID_L2H_MOONWALK, "l2h_moonwalk_speed", 0.03D, AttributeModifier.Operation.MULTIPLY_BASE)));

        map.put("ate_l2hostility_nausea_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_DEBUFFED_TARGET_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_NAUSEA, "l2h_nausea_debuff_damage", 0.10D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_LIFESTEAL_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_NAUSEA, "l2h_nausea_lifesteal", 0.06D, AttributeModifier.Operation.ADDITION)));

        map.put("ate_l2hostility_poison_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_DEBUFFED_TARGET_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_POISON, "l2h_poison_debuff_damage", 0.10D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_REGENERATION_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_POISON, "l2h_poison_regen", 0.10D, AttributeModifier.Operation.MULTIPLY_BASE)));

        map.put("ate_l2hostility_slowness_carrot", new CarrotBonusEntry()
                .addBonus(ModAttributes.GENERIC_DEBUFFED_TARGET_DAMAGE_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_SLOWNESS, "l2h_slowness_debuff_damage", 0.10D, AttributeModifier.Operation.MULTIPLY_BASE))
                .addBonus(ModAttributes.GENERIC_ARMOR_PERCENT.get(),
                        CarrotConfig.mod(UUID_L2H_SLOWNESS, "l2h_slowness_armor", 0.08D, AttributeModifier.Operation.MULTIPLY_BASE)));
        // ====================== 莱特兰-恶意 联动胡萝卜 结束 ======================

        return map;
    }

    public static void reloadAllCarrotBonuses(Player player) {
        if (player.level().isClientSide()) return;
        clearAllCarrotModifiers(player);
        for (Map.Entry<String, CarrotBonusEntry> entry : carrotBonusMap().entrySet()) {
            String nbtKey = entry.getKey();
            if (PlayerCarrotData.hasAteCarrot(player, nbtKey)) {
                CarrotBonusEntry bonus = entry.getValue();
                bonus.apply(player);
            }
        }
        // 特殊减速胡萝卜的层数独立于"仅一次"体系，需一并重载
        refreshSlowStacks(player);
        // 动态数值胡萝卜（生长/诸神黄昏/复印）不在静态表里，单独从玩家数据恢复
        L2hostilityCompat.reapplyDynamic(player);
        // 诡厄巫法联动：属性按已吃标记重新挂载
        GoetyCompat.reapply(player);
    }

    // ======================= 特殊上限胡萝卜（每根都生效，可无限叠加） =======================
    /**
     * 迟缓胡萝卜（陆地）：食用第 1 根把移动速度上限压到 0.05（原版 0.1 的一半），
     * 此后每多吃一根上限 +0.05；吃到第 2 根时上限回到原版速度，再吃则是放宽。
     */
    public static final double SLOW_MOVE_CAP_BASE = 0.05D;
    public static final double SLOW_MOVE_CAP_STEP = 0.05D;
    /**
     * 滞水胡萝卜（游泳）：食用第 1 根把游泳速度倍率上限压到 1.0（回到原速，抹平所有加速），
     * 此后每多吃一根上限 +0.1。
     */
    public static final double SLOW_SWIM_CAP_BASE = 1.0D;
    public static final double SLOW_SWIM_CAP_STEP = 0.1D;

    private static final String SLOW_MOVE_MODIFIER_NAME = "carrotlegacy_slow_move_cap";
    private static final String SLOW_SWIM_MODIFIER_NAME = "carrotlegacy_slow_swim_cap";
    private static final UUID SLOW_MOVE_MODIFIER_ID =
            UUID.nameUUIDFromBytes(SLOW_MOVE_MODIFIER_NAME.getBytes(StandardCharsets.UTF_8));
    private static final UUID SLOW_SWIM_MODIFIER_ID =
            UUID.nameUUIDFromBytes(SLOW_SWIM_MODIFIER_NAME.getBytes(StandardCharsets.UTF_8));

    /** 旧版"每根 -90%"使用的修饰符名，重载时顺手清掉 */
    private static final String LEGACY_SLOW_MOVE_NAME = "carrotlegacy_slow_move";
    private static final String LEGACY_SLOW_SWIM_NAME = "carrotlegacy_slow_swim";

    /**
     * 计算当前层数对应的速度上限
     * @return 层数 <= 0 时返回 -1，表示不设上限
     */
    public static double getSlowCap(int stacks, boolean swim) {
        if (stacks <= 0) return -1.0D;
        if (swim) {
            double base = CarrotConfig.value("slow_swim_cap_base", SLOW_SWIM_CAP_BASE);
            double step = CarrotConfig.value("slow_swim_cap_step", SLOW_SWIM_CAP_STEP);
            return base + (stacks - 1) * step;
        }
        double base = CarrotConfig.value("slow_move_cap_base", SLOW_MOVE_CAP_BASE);
        double step = CarrotConfig.value("slow_move_cap_step", SLOW_MOVE_CAP_STEP);
        return base + (stacks - 1) * step;
    }

    /**
     * 食用一根上限胡萝卜：层数 +1，并按新层数收紧/放宽上限
     * @return 叠加后的总层数
     */
    public static int addSlowStack(Player player, boolean swim) {
        int stacks = PlayerCarrotData.addSlowStack(player, swim);
        applySlowCap(player, swim, stacks);
        return stacks;
    }

    /** 按已记录的层数重新应用上限（登录、复活、切换维度时调用，Transient修饰符需要重建） */
    public static void refreshSlowStacks(Player player) {
        applySlowCap(player, false, PlayerCarrotData.getSlowStacks(player, false));
        applySlowCap(player, true, PlayerCarrotData.getSlowStacks(player, true));
    }

    /** 读取当前层数（swim=true 为滞水胡萝卜，false 为迟缓胡萝卜） */
    public static int getSlowStacks(Player player, boolean swim) {
        return PlayerCarrotData.getSlowStacks(player, swim);
    }

    /** 清空层数：重置计数并移除上限修饰符 */
    public static void clearSlowStacks(Player player, boolean swim) {
        PlayerCarrotData.clearSlowStacks(player, swim);
        applySlowCap(player, swim, 0);
    }

    /**
     * 把属性值压到上限之内。
     * <p>
     * 属性最终值 = clamp(base + ΣADDITION, min, max) × Π(1 + MULTIPLY_*)，
     * 因此用一条 ADDITION 修饰符反解出"刚好落到上限"的加法量：
     * base + addOthers + target = cap / Π(1 + MULTIPLY_*)。
     * 之后再叠加的加移速修饰符（药水、其它模组）都会被这条修饰符抵消，上限依然成立。
     */
    private static void applySlowCap(Player player, boolean swim, int stacks) {
        Attribute attribute = swim ? ModAttributes.GENERIC_SWIM_SPEED_PERCENT.get() : Attributes.MOVEMENT_SPEED;
        AttributeInstance instance = player.getAttribute(attribute);
        if (instance == null) return;

        UUID id = swim ? SLOW_SWIM_MODIFIER_ID : SLOW_MOVE_MODIFIER_ID;
        String name = swim ? SLOW_SWIM_MODIFIER_NAME : SLOW_MOVE_MODIFIER_NAME;
        String legacyName = swim ? LEGACY_SLOW_SWIM_NAME : LEGACY_SLOW_MOVE_NAME;

        removeModifiersByName(instance, legacyName);

        double cap = getSlowCap(stacks, swim);
        AttributeModifier existing = instance.getModifier(id);
        if (cap < 0) {
            if (existing != null) instance.removeModifier(id);
            return;
        }

        // 没有上限修饰符且当前值本来就低于上限：不用做任何事
        double currentValue = instance.getValue();
        if (existing == null && currentValue <= cap + 1.0E-6) return;

        double base = instance.getBaseValue();
        double addOthers = 0.0D;
        for (AttributeModifier modifier : instance.getModifiers()) {
            if (modifier.getOperation() == AttributeModifier.Operation.ADDITION && !id.equals(modifier.getId())) {
                addOthers += modifier.getAmount();
            }
        }
        double previous = existing == null ? 0.0D : existing.getAmount();
        double additiveNow = base + addOthers + previous;
        double multiplier = additiveNow > 1.0E-9 ? currentValue / additiveNow : 0.0D;
        if (multiplier <= 1.0E-9) return;

        double target = cap / multiplier - (base + addOthers);
        // 上限本身就等于当前速度时不需要任何修饰符
        if (Math.abs(target) < 1.0E-7) {
            if (existing != null) instance.removeModifier(id);
            return;
        }
        // 数值没变就别反复增删，避免每 20 tick 都发一次属性同步包
        if (existing != null && Math.abs(existing.getAmount() - target) < 1.0E-7) return;
        if (existing != null) instance.removeModifier(id);
        instance.addTransientModifier(new AttributeModifier(id, name, target, AttributeModifier.Operation.ADDITION));
    }

    private static void removeModifiersByName(AttributeInstance instance, String name) {
        List<UUID> toRemove = new ArrayList<>();
        for (AttributeModifier modifier : instance.getModifiers()) {
            if (name.equals(modifier.getName())) {
                toRemove.add(modifier.getId());
            }
        }
        for (UUID id : toRemove) {
            instance.removeModifier(id);
        }
    }

    public static void clearAllCarrotModifiers(Player player) {
        var attMap = player.getAttributes();
        for (CarrotBonusEntry entry : carrotBonusMap().values()) {
            entry.removeAll(attMap);
        }
    }

    // ======================= 配置文件（数值可由 config/carrotlegacy-bonuses.toml 修改） =======================

    /** 服务端启动时构建属性表并生成/补全配置文件 */
    public static void initConfig() {
        writeConfig(carrotBonusMap());
    }

    /** 热重载：重新读取配置文件并重建属性表（调用方需随后对各玩家调用 reloadAllCarrotBonuses） */
    public static void reloadFromConfig() {
        CarrotConfig.reload();
        carrotBonusMapInstance = null;
        writeConfig(carrotBonusMap());
    }

    // ======================= 配置文件中文注释：名称解析 =======================

    /** 原版属性的中文名（键 = Attribute#getDescriptionId()），模组属性直接取自 zh_cn.json */
    private static final Map<String, String> VANILLA_ATTRIBUTE_LABELS = Map.of(
            "attribute.name.generic.movement_speed", "移动速度",
            "attribute.name.generic.flying_speed", "飞行速度",
            "attribute.name.generic.attack_damage", "攻击伤害",
            "attribute.name.generic.attack_speed", "攻击速度",
            "attribute.name.generic.max_health", "最大生命值",
            "attribute.name.generic.knockback_resistance", "击退抗性");

    /** 少数标识与物品ID不一致的胡萝卜：直接给出中文名，其余按前缀 + 物品ID自动解析 */
    private static final Map<String, String> CARROT_ALIASES = Map.of(
            "ate_vanilla_golden_carrot", "金胡萝卜",
            "ate_carrotlegacy_essence_storm_carrot", "风暴精华胡萝卜",
            "ate_carrotlegacy_gauntlet_guard_carrot", "守卫护手胡萝卜");

    private static Map<String, String> chineseLang;

    /** 读取模组自带的 zh_cn.json（失败时注释回退为英文标识，不影响功能） */
    private static Map<String, String> chineseLang() {
        if (chineseLang == null) {
            Map<String, String> map = new HashMap<>();
            try (java.io.InputStream in = CarrotAttributeHelper.class
                    .getResourceAsStream("/assets/carrotlegacy/lang/zh_cn.json")) {
                if (in != null) {
                    try (java.io.Reader reader = new java.io.InputStreamReader(in, StandardCharsets.UTF_8)) {
                        JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();
                        for (Map.Entry<String, JsonElement> entry : json.entrySet()) {
                            map.put(entry.getKey(), entry.getValue().getAsString());
                        }
                    }
                }
            } catch (Exception e) {
                CarrotLegacy.LOGGER.warn("读取中文语言文件失败，配置注释将回退为英文标识", e);
            }
            chineseLang = map;
        }
        return chineseLang;
    }

    /** 属性中文名 */
    private static String attributeLabel(Attribute attribute) {
        if (attribute == null) return "未知属性";
        String id = attribute.getDescriptionId();
        String label = VANILLA_ATTRIBUTE_LABELS.get(id);
        if (label == null) label = chineseLang().get(id);
        return label != null ? label : id;
    }

    /** 胡萝卜中文名 */
    private static String carrotLabel(String nbtKey) {
        String alias = CARROT_ALIASES.get(nbtKey);
        if (alias != null) return alias;
        String id = nbtKey;
        for (String prefix : new String[]{"ate_vanilla_", "ate_carrotlegacy_", "ate_l2hostility_", "ate_mod_"}) {
            if (id.startsWith(prefix)) {
                id = id.substring(prefix.length());
                break;
            }
        }
        String label = chineseLang().get("item.carrotlegacy." + id);
        if (label == null && id.startsWith("ench_")) {
            label = chineseLang().get("item.carrotlegacy.enchanted_" + id.substring("ench_".length()));
        }
        return label != null ? label : nbtKey;
    }

    /** 把当前全部加成数值写入/补全配置文件（已存在的键保留用户数值，缺失的补默认值） */
    private static void writeConfig(Map<String, CarrotBonusEntry> map) {
        for (Map.Entry<String, CarrotBonusEntry> entry : map.entrySet()) {
            String carrotName = carrotLabel(entry.getKey());
            for (Map.Entry<Attribute, AttributeModifier> bonus : entry.getValue().bonusMap().entrySet()) {
                CarrotConfig.put(carrotName, attributeLabel(bonus.getKey()), bonus.getValue());
            }
        }
        // 特殊上限胡萝卜：每层的速度上限也纳入配置
        CarrotConfig.putIfMissing("slow_move_cap_base", SLOW_MOVE_CAP_BASE,
                "迟缓胡萝卜：食用第1根后的移动速度上限（0.05 = 原版 0.1 的一半）");
        CarrotConfig.putIfMissing("slow_move_cap_step", SLOW_MOVE_CAP_STEP,
                "迟缓胡萝卜：之后每多吃一根，移动速度上限的增加量");
        CarrotConfig.putIfMissing("slow_swim_cap_base", SLOW_SWIM_CAP_BASE,
                "滞水胡萝卜：食用第1根后的游泳速度倍率上限（1.0 = 原速）");
        CarrotConfig.putIfMissing("slow_swim_cap_step", SLOW_SWIM_CAP_STEP,
                "滞水胡萝卜：之后每多吃一根，游泳速度倍率上限的增加量");
        CarrotConfig.save();
    }

    public static void markAteCarrot(Player player, String nbtKey) {
        PlayerCarrotData.markAteCarrot(player, nbtKey);
        reloadAllCarrotBonuses(player);
    }

    /** 食用完成即时联动回调（如 goety 灵魂能量回复），由胡萝卜物品 finishUsingItem 调用。 */
    public static void onConsumeCarrot(Player player, String nbtKey) {
        GoetyCompat.consumeCarrot(player, nbtKey);
    }

    public static class CarrotBonusEntry {
        private final Map<Attribute, AttributeModifier> bonuses = new HashMap<>();

        public CarrotBonusEntry addBonus(Attribute attr, AttributeModifier mod) {
            bonuses.put(attr, normalizeResist(attr, mod));
            return this;
        }

        /**
         * 减伤类属性（*_damage_resist_percent）统一为「减免比例」语义：base=0，数值即减免百分比。
         * 旧配置可能残留负数（旧版「×承受倍率」写法下手动修正的写法），这里取绝对值兼容，
         * 否则会被 RangedAttribute 夹到 0，减伤直接失效。
         */
        private static AttributeModifier normalizeResist(Attribute attr, AttributeModifier mod) {
            if (attr.getDescriptionId().endsWith("_damage_resist_percent") && mod.getAmount() < 0.0D) {
                return new AttributeModifier(mod.getId(), mod.getName(), Math.abs(mod.getAmount()), mod.getOperation());
            }
            return mod;
        }

        public void apply(Player player) {
            var attMap = player.getAttributes();
            for (var entry : bonuses.entrySet()) {
                var instance = attMap.getInstance(entry.getKey());
                if(instance != null && !instance.hasModifier(entry.getValue())){
                    //✅修复！使用addTransientModifier，public公开方法，不再报private错误
                    instance.addTransientModifier(entry.getValue());
                }
            }
        }

        /** 该胡萝卜附加的属性与修饰符（用于生成配置文件，键为属性以便生成中文注释） */
        public Map<Attribute, AttributeModifier> bonusMap() {
            return bonuses;
        }

        public void removeAll(net.minecraft.world.entity.ai.attributes.AttributeMap attributeMap) {
            for(var entry : bonuses.entrySet()){
                var instance = attributeMap.getInstance(entry.getKey());
                if(instance != null){
                    instance.removeModifier(entry.getValue());
                }
            }
        }
    }
}
