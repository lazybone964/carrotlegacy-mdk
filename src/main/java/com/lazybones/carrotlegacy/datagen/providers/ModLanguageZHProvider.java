package com.lazybones.carrotlegacy.datagen.providers;

import com.lazybones.carrotlegacy.CarrotLegacy;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

public class ModLanguageZHProvider extends LanguageProvider {
    public ModLanguageZHProvider(PackOutput output) {
        super(output, CarrotLegacy.MOD_ID, "zh_cn");
    }

    @Override
    protected void addTranslations() {
        add("itemGroup.carrotlegacy.carrot_legacy","胡萝卜遗泽");
        //模组Logo（仅作创造标签图标）
        add("item.carrotlegacy.carrot_legacy_logo","胡萝卜遗产Logo");
        //物品
        add("item.carrotlegacy.coal_carrot","煤炭胡萝卜");
        add("item.carrotlegacy.enchanted_coal_carrot","附魔煤炭胡萝卜");
        add("item.carrotlegacy.copper_carrot","铜胡萝卜");
        add("item.carrotlegacy.enchanted_copper_carrot","附魔铜胡萝卜");
        add("item.carrotlegacy.iron_carrot","铁胡萝卜");
        add("item.carrotlegacy.enchanted_iron_carrot","附魔铁胡萝卜");
        add("item.carrotlegacy.lapis_carrot","青金石胡萝卜");
        add("item.carrotlegacy.enchanted_lapis_carrot","附魔青金石胡萝卜");
        add("item.carrotlegacy.redstone_carrot","红石胡萝卜");
        add("item.carrotlegacy.enchanted_redstone_carrot","附魔红石胡萝卜");
        add("item.carrotlegacy.amethyst_carrot","紫水晶胡萝卜");
        add("item.carrotlegacy.enchanted_amethyst_carrot","附魔紫水晶胡萝卜");
        add("item.carrotlegacy.diamond_carrot","钻石胡萝卜");
        add("item.carrotlegacy.enchanted_diamond_carrot","附魔钻石胡萝卜");
        add("item.carrotlegacy.emerald_carrot","绿宝石胡萝卜");
        add("item.carrotlegacy.enchanted_emerald_carrot","附魔绿宝石胡萝卜");
        add("item.carrotlegacy.netherite_carrot","下界合金胡萝卜");
        add("item.carrotlegacy.enchanted_netherite_carrot","附魔下界合金胡萝卜");
        add("item.carrotlegacy.enchanted_golden_carrot","附魔金胡萝卜");
        add("item.carrotlegacy.nether_star_carrot","下界之星胡萝卜");
        add("item.carrotlegacy.echo_shard_carrot","回响碎片胡萝卜");
        add("item.carrotlegacy.dragon_egg_carrot","龙蛋胡萝卜");
        add("item.carrotlegacy.heart_of_the_sea_carrot","海洋之心胡萝卜");
        add("item.carrotlegacy.obsidian_carrot","黑曜石胡萝卜");
        add("item.carrotlegacy.crying_obsidian_carrot","哭泣黑曜石胡萝卜");
        // ===== 暮色森林联动物品 =====
        add("item.carrotlegacy.ironwood_carrot","铁木胡萝卜");
        add("item.carrotlegacy.enchanted_ironwood_carrot","附魔铁木胡萝卜");
        add("item.carrotlegacy.steeleaf_carrot","钢叶胡萝卜");
        add("item.carrotlegacy.enchanted_steeleaf_carrot","附魔钢叶胡萝卜");
        add("item.carrotlegacy.fiery_carrot","炽铁胡萝卜");
        add("item.carrotlegacy.enchanted_fiery_carrot","附魔炽铁胡萝卜");
        add("item.carrotlegacy.knightmetal_carrot","骑士金属胡萝卜");
        add("item.carrotlegacy.enchanted_knightmetal_carrot","附魔骑士金属胡萝卜");
        add("item.carrotlegacy.naga_carrot","娜迦胡萝卜");
        add("item.carrotlegacy.lich_carrot","巫妖胡萝卜");
        add("item.carrotlegacy.hydra_carrot","九头蛇胡萝卜");
        add("item.carrotlegacy.minotaur_carrot","米诺陶胡萝卜");
        add("item.carrotlegacy.phantom_knight_carrot","幻影骑士胡萝卜");
        add("item.carrotlegacy.twilight_ghast_carrot","暮色恶魂胡萝卜");
        add("item.carrotlegacy.snow_yeti_carrot","雪怪首领胡萝卜");
        add("item.carrotlegacy.snow_queen_carrot","冰雪女王胡萝卜");
        add("item.carrotlegacy.cloud_carrot","云胡萝卜");
        // ========= Enigmatic Legacy Compat 【中文翻译】 =========
        add("attribute.carrotlegacy.generic_lifesteal_percent","近战吸血倍率");

        add("item.carrotlegacy.etherium_carrot","以太胡萝卜");
        add("item.carrotlegacy.enchanted_etherium_carrot","附魔以太胡萝卜");

        add("item.carrotlegacy.stardust_carrot","星尘胡萝卜");
        add("item.carrotlegacy.enchanted_stardust_carrot","附魔星尘胡萝卜");

        add("item.carrotlegacy.infernium_carrot","极恶胡萝卜");
        add("item.carrotlegacy.enchanted_infernium_carrot","附魔极恶胡萝卜");

        add("item.carrotlegacy.artifact_stone_carrot","术石胡萝卜");
        add("item.carrotlegacy.scroll_carrot","卷轴胡萝卜");
        add("item.carrotlegacy.ancient_tome_carrot","古书胡萝卜");
        add("item.carrotlegacy.elixir_carrot","灵液胡萝卜");
        add("item.carrotlegacy.cosmic_accessory_carrot","寰宇饰品胡萝卜");
        // ========= Celestial Core 星月核心 联动物品【中文】 =========
        add("item.carrotlegacy.death_essence_carrot","死亡精华胡萝卜");
        add("item.carrotlegacy.earth_core_carrot","大地核心胡萝卜");
        add("item.carrotlegacy.fire_essence_carrot","火焰精华胡萝卜");
        add("item.carrotlegacy.guardian_ocean_ingot_carrot","海洋守卫胡萝卜");
        add("item.carrotlegacy.guardian_ocean_block_carrot","附魔海洋守卫胡萝卜");
        add("item.carrotlegacy.heart_fragment_carrot","心脏碎片胡萝卜");
        add("item.carrotlegacy.light_fragment_carrot","光明碎片胡萝卜");
        add("item.carrotlegacy.midnight_fragment_carrot","午夜碎片胡萝卜");
        add("item.carrotlegacy.ocean_essence_carrot","海洋精华胡萝卜");
        add("item.carrotlegacy.pure_nether_star_carrot","纯净之星胡萝卜");
        add("item.carrotlegacy.sakura_fragment_carrot","樱花碎片胡萝卜");
        add("item.carrotlegacy.sakura_steel_carrot","樱花胡萝卜");
        add("item.carrotlegacy.sakura_steel_block_carrot","附魔樱花胡萝卜");
        add("item.carrotlegacy.shulker_scrap_carrot","潜影破片胡萝卜");
        add("item.carrotlegacy.soaring_wings_carrot","飞升之翼胡萝卜");
        add("item.carrotlegacy.the_end_dust_carrot","终焉之尘胡萝卜");
        add("item.carrotlegacy.virtual_gold_ingot_carrot","虚金胡萝卜");
        add("item.carrotlegacy.virtual_gold_block_carrot","附魔虚金胡萝卜");
        add("item.carrotlegacy.warden_sclerite_carrot","监守者骨片胡萝卜");
        // ========= Cataclysm 灾变联动【中文】 =========
        add("item.carrotlegacy.abyssal_egg_carrot","深渊之卵胡萝卜");
        add("item.carrotlegacy.ancient_metal_ingot_carrot","远古金属胡萝卜");
        add("item.carrotlegacy.ancient_metal_block_carrot","附魔远古金属胡萝卜");
        add("item.carrotlegacy.cursium_ingot_carrot","咒魂胡萝卜");
        add("item.carrotlegacy.cursium_block_carrot","附魔咒魂胡萝卜");
        add("item.carrotlegacy.essence_of_the_storm_carrot","风暴精华胡萝卜");
        add("item.carrotlegacy.gauntlet_of_guard_carrot","守卫护手胡萝卜");
        add("item.carrotlegacy.ignitium_ingot_carrot","滕炎胡萝卜");
        add("item.carrotlegacy.ignitium_block_carrot","附魔滕炎胡萝卜");
        add("item.carrotlegacy.monstrous_horn_carrot","恶魔犄角胡萝卜");
        add("item.carrotlegacy.witherite_ingot_carrot","凋灵合金胡萝卜");
        add("item.carrotlegacy.witherite_block_carrot","附魔凋灵合金胡萝卜");
        // ========= IceAndFire 冰火传说联动【中文】 =========
        add("item.carrotlegacy.dragonbone_carrot","龙骨胡萝卜");
        add("item.carrotlegacy.dragonbone_block_carrot","附魔龙骨胡萝卜");
        add("item.carrotlegacy.dragonsteel_fire_ingot_carrot","龙炎钢胡萝卜");
        add("item.carrotlegacy.dragonsteel_fire_block_carrot","附魔龙炎钢胡萝卜");
        add("item.carrotlegacy.dragonsteel_ice_ingot_carrot","龙霜钢胡萝卜");
        add("item.carrotlegacy.dragonsteel_ice_block_carrot","附魔龙霜钢胡萝卜");
        add("item.carrotlegacy.dragonsteel_lightning_ingot_carrot","龙霆钢胡萝卜");
        add("item.carrotlegacy.dragonsteel_lightning_block_carrot","附魔龙霆钢胡萝卜");
        add("item.carrotlegacy.fire_dragon_blood_carrot","火龙血胡萝卜");
        add("item.carrotlegacy.ice_dragon_blood_carrot","冰龙血胡萝卜");
        add("item.carrotlegacy.lightning_dragon_blood_carrot","雷龙血胡萝卜");
        add("item.carrotlegacy.cyclops_eye_carrot","独眼巨人胡萝卜");
        add("item.carrotlegacy.deathworm_tooth_carrot","死亡蠕虫胡萝卜");
        add("item.carrotlegacy.gorgon_head_carrot","蛇发女妖胡萝卜");
        add("item.carrotlegacy.hippocampus_fin_carrot","海马胡萝卜");
        add("item.carrotlegacy.hydra_heart_carrot","九头蛇胡萝卜");
        add("item.carrotlegacy.sea_serpent_tooth_carrot","海蟒胡萝卜");
        add("item.carrotlegacy.siren_tear_carrot","塞壬胡萝卜");
        add("item.carrotlegacy.troll_skull_carrot","食人妖胡萝卜");
        add("item.carrotlegacy.silver_ingot_carrot","银胡萝卜");
        add("item.carrotlegacy.silver_block_carrot","附魔银胡萝卜");
        // ========= l2complements 莱特兰扩展【中文】 =========
        add("item.carrotlegacy.eternium_ingot_carrot","永恒胡萝卜");
        add("item.carrotlegacy.eternium_block_carrot","附魔永恒胡萝卜");
        add("item.carrotlegacy.poseidite_ingot_carrot","海神胡萝卜");
        add("item.carrotlegacy.poseidite_block_carrot","附魔海神胡萝卜");
        add("item.carrotlegacy.sculkium_ingot_carrot","幽匿胡萝卜");
        add("item.carrotlegacy.sculkium_block_carrot","附魔幽匿胡萝卜");
        add("item.carrotlegacy.shulkerate_ingot_carrot","潜影胡萝卜");
        add("item.carrotlegacy.shulkerate_block_carrot","附魔潜影胡萝卜");
        // ========= MeetYourFight 迎战强敌【中文】 =========
        add("item.carrotlegacy.mossy_tooth_carrot","化石胡萝卜");
        add("item.carrotlegacy.phantoplasm_carrot","幽魂胡萝卜");
        add("item.carrotlegacy.fortunes_favor_carrot","赌注胡萝卜");
        add("item.carrotlegacy.violet_bloom_carrot","暮光胡萝卜");
        // ========= Aquaculture2 水产业2【中文】 =========
        add("item.carrotlegacy.neptunium_ingot_carrot","海王胡萝卜");
        add("item.carrotlegacy.neptunium_block_carrot","附魔海王胡萝卜");
        // ========= LegendaryMonsters 传奇怪物【中文】 =========
        add("item.carrotlegacy.air_rune_carrot","云筑魔像胡萝卜");
        add("item.carrotlegacy.corrupted_soul_carrot","堕落圣骑胡萝卜");
        add("item.carrotlegacy.anchor_handle_carrot","荒古守卫者胡萝卜");
        add("item.carrotlegacy.chorus_crystal_carrot","末影遣使胡萝卜");
        add("item.carrotlegacy.crystal_of_sandstorm_carrot","沙丘哨兵胡萝卜");
        add("item.carrotlegacy.dinosaur_bone_carrot","骷髅蜥龙胡萝卜");
        add("item.carrotlegacy.entity_warper_carrot","诡疑君胡萝卜");
        add("item.carrotlegacy.large_shulker_shell_carrot","潜影拟态者胡萝卜");
        add("item.carrotlegacy.lava_eaters_skin_carrot","熔岩食者胡萝卜");
        add("item.carrotlegacy.nature_crystal_lush_carrot","蔓生巨像胡萝卜");
        add("item.carrotlegacy.portal_shard_carrot","湮灭构造体胡萝卜");
        add("item.carrotlegacy.primal_ice_shard_carrot","霜冻傀儡胡萝卜");
        add("item.carrotlegacy.withered_bone_carrot","凋灵恶煞胡萝卜");
        // ========= BossesOfMassDestruction 祸乱鬼魅【中文】 =========
        add("item.carrotlegacy.ancient_anima_carrot","暗夜巫妖胡萝卜");
        add("item.carrotlegacy.blazing_eye_carrot","下界铁掌胡萝卜");
        add("item.carrotlegacy.obsidian_heart_carrot","黑曜巨石柱胡萝卜");
        add("item.carrotlegacy.void_thorn_carrot","虚空之花胡萝卜");
        // ========= MowziesMobs 穆兹生物【中文】 =========
        add("item.carrotlegacy.grant_suns_blessing_carrot","太阳鸟胡萝卜");
        add("item.carrotlegacy.icecrystal_carrot","霜冻巨兽胡萝卜");
        add("item.carrotlegacy.wrought_helmet_carrot","钢铁守护者胡萝卜");
        // EEEAB's Mobs
        add("item.carrotlegacy.chain_gear_carrot","遗迹歼击者胡萝卜");
        add("item.carrotlegacy.guardian_core_carrot","无名守卫者胡萝卜");
        add("item.carrotlegacy.guardian_cube_carrot","界域戍卫胡萝卜");
        // ===== 诡厄巫法 goety 联动【中文】 =====
        add("attribute.carrotlegacy.generic_goety_spell_power","聚晶效果强化倍率");
        add("item.carrotlegacy.dark_fabric_carrot","黑暗布料胡萝卜");
        add("item.carrotlegacy.magic_fabric_carrot","魔法布料胡萝卜");
        add("item.carrotlegacy.occult_fabric_carrot","神秘布料胡萝卜");
        add("item.carrotlegacy.spirit_fabric_carrot","精神布料胡萝卜");
        add("item.carrotlegacy.gale_fabric_carrot","烈风布料胡萝卜");
        add("item.carrotlegacy.chill_fabric_carrot","寒冷布料胡萝卜");
        add("item.carrotlegacy.unholy_fabric_carrot","不洁布料胡萝卜");
        add("item.carrotlegacy.cursed_metal_carrot","诅咒金属胡萝卜");
        add("item.carrotlegacy.dark_metal_carrot","黑暗金属胡萝卜");
        add("item.carrotlegacy.pale_steel_carrot","苍白金属胡萝卜");
        add("item.carrotlegacy.jade_carrot","玉胡萝卜");
        add("item.carrotlegacy.magic_emerald_carrot","觉醒绿宝石胡萝卜");
        add("item.carrotlegacy.soul_emerald_carrot","浓缩绿宝石胡萝卜");
        add("item.carrotlegacy.empty_focus_carrot","空法术聚晶胡萝卜");
        add("item.carrotlegacy.ectoplasm_carrot","灵质胡萝卜");
        add("item.carrotlegacy.dark_wand_carrot","黑暗魔杖胡萝卜");
        add("item.carrotlegacy.enchanted_cursed_metal_carrot","附魔诅咒金属胡萝卜");
        add("item.carrotlegacy.enchanted_dark_metal_carrot","附魔黑暗金属胡萝卜");
        add("item.carrotlegacy.enchanted_pale_steel_carrot","附魔苍白金属胡萝卜");
        add("item.carrotlegacy.enchanted_jade_carrot","附魔玉胡萝卜");
        add("item.carrotlegacy.enchanted_magic_emerald_carrot","附魔觉醒绿宝石胡萝卜");
        add("item.carrotlegacy.necro_staff_carrot","死灵魔杖胡萝卜");
        add("item.carrotlegacy.nether_staff_carrot","下界魔杖胡萝卜");
        add("item.carrotlegacy.frost_staff_carrot","霜冻魔杖胡萝卜");
        add("item.carrotlegacy.geo_staff_carrot","地卜魔杖胡萝卜");
        add("item.carrotlegacy.wind_staff_carrot","风之魔杖胡萝卜");
        add("item.carrotlegacy.storm_staff_carrot","风暴魔杖胡萝卜");
        add("item.carrotlegacy.wild_staff_carrot","荒野魔杖胡萝卜");
        add("item.carrotlegacy.abyss_staff_carrot","深渊魔杖胡萝卜");
        add("item.carrotlegacy.void_staff_carrot","虚空魔杖胡萝卜");
        add("item.carrotlegacy.pure_unholy_blood_carrot","至纯之血胡萝卜");
        add("item.carrotlegacy.soul_ruby_carrot","灵魂红宝石胡萝卜");
        add("item.carrotlegacy.void_echo_carrot","虚空回响胡萝卜");
        add("item.carrotlegacy.ominous_orb_carrot","不祥核心胡萝卜");
        add("item.carrotlegacy.ominous_staff_carrot","不祥之杖胡萝卜");
        add("item.carrotlegacy.nameless_staff_carrot","无名魔杖胡萝卜");
        // ===== 仆从流：召唤仆从聚晶胡萝卜 =====
        add("item.carrotlegacy.blackguard_carrot","暗卫聚晶胡萝卜");
        add("item.carrotlegacy.skull_carrot","头颅聚晶胡萝卜");
        add("item.carrotlegacy.phantasm_carrot","幻散聚晶胡萝卜");
        add("item.carrotlegacy.reaping_carrot","收割聚晶胡萝卜");
        add("item.carrotlegacy.osseous_carrot","骨质聚晶胡萝卜");
        add("item.carrotlegacy.vanguard_carrot","先锋聚晶胡萝卜");
        add("item.carrotlegacy.spooky_carrot","骇人聚晶胡萝卜");
        add("item.carrotlegacy.rotting_carrot","腐烂聚晶胡萝卜");
        add("item.carrotlegacy.carrion_carrot","腐蝇聚晶胡萝卜");
        add("item.carrotlegacy.hunting_carrot","狩猎聚晶胡萝卜");
        add("item.carrotlegacy.leaping_carrot","腾叶聚晶胡萝卜");
        add("item.carrotlegacy.mauling_carrot","猛击聚晶胡萝卜");
        add("item.carrotlegacy.slimy_carrot","黏泞聚晶胡萝卜");
        add("item.carrotlegacy.whispering_carrot","唤藤聚晶胡萝卜");
        add("item.carrotlegacy.blazing_carrot","燃烧聚晶胡萝卜");
        add("item.carrotlegacy.ghastly_carrot","阴森聚晶胡萝卜");
        add("item.carrotlegacy.blasting_carrot","爆破聚晶胡萝卜");
        add("item.carrotlegacy.snaring_carrot","迷惑聚晶胡萝卜");
        add("item.carrotlegacy.watching_carrot","看守聚晶胡萝卜");
        add("item.carrotlegacy.guardian_carrot","守卫聚晶胡萝卜");
        add("item.carrotlegacy.ministrous_carrot","小兽聚晶胡萝卜");
        add("item.carrotlegacy.frostborn_carrot","霜裔聚晶胡萝卜");
        add("item.carrotlegacy.sprightly_carrot","轻灵聚晶胡萝卜");
        add("item.carrotlegacy.vexing_carrot","恼鬼聚晶胡萝卜");
        //新增两个属性翻译
        add("attribute.carrotlegacy.generic_regeneration_percent","自然再生倍率");
        add("attribute.carrotlegacy.generic_fall_damage_resist_percent","摔落伤害减免");

        // ===== 属性 =====
        add("attribute.carrotlegacy.generic_armor_percent","护甲倍率");
        add("attribute.carrotlegacy.generic_toughness_percent","盔甲韧性倍率");
        add("attribute.carrotlegacy.generic_all_damage","全部伤害倍率");
        add("attribute.carrotlegacy.generic_luck_percent","幸运倍率");
        add("attribute.carrotlegacy.generic_magic_damage_percent","魔法伤害倍率");
        add("attribute.carrotlegacy.generic_mining_speed_percent","挖掘速度加成");
        add("attribute.carrotlegacy.generic_fire_damage_resist_percent","火焰伤害减免");
        add("attribute.carrotlegacy.generic_elytra_speed_percent","鞘翅飞行速度倍率");
        add("attribute.carrotlegacy.generic_fly_speed_percent","综合飞行速度倍率");
        add("attribute.carrotlegacy.generic_swim_speed_percent","游泳速度倍率");
        add("attribute.carrotlegacy.generic_aquatic_damage_percent","水下攻击伤害倍率");
        add("attribute.carrotlegacy.generic_all_damage_resist_percent","全伤害减免");
        add("attribute.carrotlegacy.generic_explosion_resist_percent","爆炸伤害减免");
        add("attribute.carrotlegacy.generic_nether_damage_resist_percent","下界伤害减免");
        add("attribute.carrotlegacy.generic_burning_target_damage_percent","对燃烧目标伤害倍率");
        add("attribute.carrotlegacy.generic_wither_damage_resist_percent","凋零伤害减免");
        add("attribute.carrotlegacy.generic_day_damage_percent","白天伤害倍率");
        add("attribute.carrotlegacy.generic_night_damage_percent","夜晚伤害倍率");
        add("attribute.carrotlegacy.generic_undead_damage_percent","对亡灵生物伤害倍率");
        add("attribute.carrotlegacy.generic_physical_damage_resist_percent","物理伤害减免");
        add("attribute.carrotlegacy.generic_magic_damage_resist_percent","魔法伤害减免");
        add("attribute.carrotlegacy.generic_freeze_damage_resist_percent","寒冰伤害减免");
        add("attribute.carrotlegacy.generic_armor_pierce_percent","护甲穿透");
        add("attribute.carrotlegacy.generic_damage_reflect_percent","伤害反弹");
        add("attribute.carrotlegacy.generic_debuffed_target_damage_percent","对负面效果目标伤害倍率");

        add("tooltip.carrotlegacy.eat_once","每个玩家仅可获得一次永久加成");
        add("tooltip.carrotlegacy.ate_new","你吸收了%s的力量！");
        add("tooltip.carrotlegacy.already_ate","你已经吸收过%s的力量，本次仅获得临时效果。");

        // ===== 特殊减速胡萝卜 =====
        add("item.carrotlegacy.slow_move_carrot","迟缓胡萝卜");
        add("item.carrotlegacy.slow_swim_carrot","滞水胡萝卜");
        add("item.carrotlegacy.growth_carrot","生长胡萝卜");
        add("item.carrotlegacy.ragnarok_carrot","诸神黄昏胡萝卜");
        add("item.carrotlegacy.reprint_carrot","复印胡萝卜");
        add("item.carrotlegacy.soul_burner_carrot","业火胡萝卜");
        add("item.carrotlegacy.gravity_carrot","重力胡萝卜");
        add("item.carrotlegacy.blindness_carrot","致盲胡萝卜");
        add("item.carrotlegacy.weakness_carrot","虚弱胡萝卜");
        add("item.carrotlegacy.levitation_carrot","升空胡萝卜");
        add("item.carrotlegacy.moonwalk_carrot","月步胡萝卜");
        add("item.carrotlegacy.nausea_carrot","扭曲胡萝卜");
        add("item.carrotlegacy.poison_carrot","剧毒胡萝卜");
        add("item.carrotlegacy.slowness_carrot","流沙胡萝卜");
        add("tooltip.carrotlegacy.cursed_window","诅咒窗口已开启：8 秒内命中会给目标附加诅咒");
        add("item.carrotlegacy.chaos_ingot_carrot","混沌锭胡萝卜");
        add("item.carrotlegacy.miracle_ingot_carrot","奇迹锭胡萝卜");
        add("item.carrotlegacy.miracle_powder_carrot","奇迹粉末胡萝卜");
        add("item.carrotlegacy.hostility_essence_carrot","恶意精华胡萝卜");
        add("item.carrotlegacy.chaos_block_carrot","附魔混沌胡萝卜");
        add("item.carrotlegacy.miracle_block_carrot","附魔奇迹胡萝卜");
        add("item.carrotlegacy.regenerate_carrot","再生胡萝卜");
        add("item.carrotlegacy.protection_carrot","保护胡萝卜");
        add("item.carrotlegacy.speedy_carrot","神速胡萝卜");
        add("item.carrotlegacy.tank_carrot","重装胡萝卜");
        add("item.carrotlegacy.withering_carrot","凋零胡萝卜");
        add("item.carrotlegacy.flame_carrot","烈焰胡萝卜");
        add("item.carrotlegacy.drain_carrot","嗜魔胡萝卜");
        add("item.carrotlegacy.reflect_carrot","反射胡萝卜");
        add("item.carrotlegacy.dementor_carrot","摄魂胡萝卜");
        add("item.carrotlegacy.dispelling_carrot","破魔胡萝卜");
        add("item.carrotlegacy.freezing_carrot","寒流胡萝卜");
        add("item.carrotlegacy.adaptive_carrot","适应胡萝卜");
        add("item.carrotlegacy.corrosion_carrot","腐蚀胡萝卜");
        add("item.carrotlegacy.erosion_carrot","风蚀胡萝卜");
        add("item.carrotlegacy.undying_carrot","不死胡萝卜");
        add("item.carrotlegacy.cursed_carrot","诅咒胡萝卜");
        add("tooltip.carrotlegacy.undying_totem","获得 1 个不死图腾");
        add("tooltip.carrotlegacy.undying_repeatable","每次食用都会获得一个不死图腾（不限次）");
        add("tooltip.carrotlegacy.growth_desc","按你在本世界的累计游玩时长增加全属性，满 %1$s 小时达到 +%2$s%% 上限");
        add("tooltip.carrotlegacy.growth_repeat","可以重复食用，后一次会按当时的游玩时长重新结算并覆盖");
        add("tooltip.carrotlegacy.growth_applied","生长：全属性 +%1$s");
        add("tooltip.carrotlegacy.ragnarok_desc","永久获得全属性 +%1$s%%（一次性）");
        add("tooltip.carrotlegacy.ragnarok_applied","诸神黄昏：全属性 +%1$s");
        add("tooltip.carrotlegacy.reprint_desc","记录生物 %1$s%% 的攻击、生命与护甲");
        add("tooltip.carrotlegacy.reprint_howto","手持胡萝卜左键攻击生物记录，吃下后永久获得记录值");
        add("tooltip.carrotlegacy.reprint_recorded","已记录 %1$s 的属性");
        add("tooltip.carrotlegacy.reprint_nothing","%1$s 没有可复制的属性");
        add("tooltip.carrotlegacy.reprint_empty","还没有记录任何生物，先左键攻击一个生物");
        add("tooltip.carrotlegacy.reprint_applied","复印：已获得记录到的属性加成");
        add("tooltip.carrotlegacy.slow_move_desc","食用后把移动速度上限压到 0.05（原版的一半），此后每吃一根上限 +0.05");
        add("tooltip.carrotlegacy.slow_swim_desc","食用后把游泳速度上限压到 1.0 倍（原速），此后每吃一根上限 +0.1 倍");
        add("tooltip.carrotlegacy.slow_move_applied","你的行动变得迟缓……（移动速度上限：%s）");
        add("tooltip.carrotlegacy.slow_swim_applied","你的身体在水中变得沉重……（游泳速度上限：%s 倍）");

        // ===== 减速层数相关指令 =====
        add("commands.carrotlegacy.clearslow.move","已清除 %s 的移动速度减速层数");
        add("commands.carrotlegacy.clearslow.swim","已清除 %s 的游泳速度减速层数");
        add("commands.carrotlegacy.query.move","%s 的移动减速层数：%s");
        add("commands.carrotlegacy.query.swim","%s 的游泳减速层数：%s");
        add("commands.carrotlegacy.reload","已重新加载属性数值配置，并已刷新 %s 名在线玩家");
    }
}
