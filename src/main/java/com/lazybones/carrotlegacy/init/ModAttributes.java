package com.lazybones.carrotlegacy.init;

import com.lazybones.carrotlegacy.CarrotLegacy;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraftforge.event.entity.EntityAttributeModificationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(modid = CarrotLegacy.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModAttributes {

    public static final DeferredRegister<Attribute> ATTRIBUTES
            = DeferredRegister.create(ForgeRegistries.ATTRIBUTES, CarrotLegacy.MOD_ID);

    /**
     * 护甲百分比倍率，base=1.0 → 1.0=100%原版护甲；+0.12 MULTIPLY_BASE → ×1.12护甲
     */
    public static final RegistryObject<Attribute> GENERIC_ARMOR_PERCENT = ATTRIBUTES.register("generic_armor_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_armor_percent",
                    1.0D, 0.0D, 10.0D).setSyncable(true));

    /**
     * 盔甲韧性百分比倍率，base=1.0
     */
    public static final RegistryObject<Attribute> GENERIC_TOUGHNESS_PERCENT = ATTRIBUTES.register("generic_toughness_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_toughness_percent",
                    1.0D, 0.0D, 10.0D).setSyncable(true));

    /**
     * 全部伤害输出倍率，base=1.0；+0.16 → ×1.16全部伤害
     */
    public static final RegistryObject<Attribute> GENERIC_ALL_DAMAGE = ATTRIBUTES.register("generic_all_damage",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_all_damage",
                    1.0D, 0.0D, 10.0D).setSyncable(true));

    /**
     * 幸运效果百分比倍率，base=1.0；绿宝石胡萝卜使用
     * 事件中读取该倍率放大原版 LUCK 属性数值
     */
    public static final RegistryObject<Attribute> GENERIC_LUCK_PERCENT = ATTRIBUTES.register("generic_luck_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_luck_percent",
                    1.0D, 0.0D, 10.0D).setSyncable(true));

    /**
     * 挖掘速度百分比倍率，base=1.0
     */

//【新增】挖掘速度倍率 base=1.0
    public static final RegistryObject<Attribute> GENERIC_MINING_SPEED_PERCENT = ATTRIBUTES.register("generic_mining_speed_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_mining_speed_percent", 1.0D, 0.0D, 10.0D).setSyncable(true));
    // ==========新增 BOSS胡萝卜用到的两个自定义属性==========
    /** 火焰伤害减免比例 base=0.0，0.2 → 受到火焰伤害*0.8，减免20% */
    public static final RegistryObject<Attribute> GENERIC_FIRE_DAMAGE_RESIST_PERCENT = ATTRIBUTES.register("generic_fire_damage_resist_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_fire_damage_resist_percent", 0.0D, 0.0D, 1.0D).setSyncable(true));

    /** 鞘翅飞行速度倍率 base=1.0，+0.2 → ×1.2，飞行速度+20% */
    public static final RegistryObject<Attribute> GENERIC_ELYTRA_SPEED_PERCENT = ATTRIBUTES.register("generic_elytra_speed_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_elytra_speed_percent", 1.0D, 0.1D, 5.0D).setSyncable(true));
    /** 游泳速度倍率 base=1.0，仅玩家处于水中生效 */
    public static final RegistryObject<Attribute> GENERIC_SWIM_SPEED_PERCENT = ATTRIBUTES.register("generic_swim_speed_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_swim_speed_percent", 1.0D,0.0D,10.0D).setSyncable(true));

    /** 对水生生物伤害倍率 base=1.0，攻击水生目标增伤 */
    public static final RegistryObject<Attribute> GENERIC_AQUATIC_DAMAGE_PERCENT = ATTRIBUTES.register("generic_aquatic_damage_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_aquatic_damage_percent", 1.0D,0.0D,10.0D).setSyncable(true));
    /** 全部伤害减免比例 base=0.0；0.08 → 受到所有伤害 ×0.92，全伤害减免8% */
    public static final RegistryObject<Attribute> GENERIC_ALL_DAMAGE_RESIST_PERCENT = ATTRIBUTES.register("generic_all_damage_resist_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_all_damage_resist_percent",0.0D,0.0D,1.0D).setSyncable(true));

    /** 爆炸伤害减免比例 base=0.0；0.10 → 爆炸伤害 ×0.9，爆炸减免10% */
    public static final RegistryObject<Attribute> GENERIC_EXPLOSION_RESIST_PERCENT = ATTRIBUTES.register("generic_explosion_resist_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_explosion_resist_percent",0.0D,0.0D,1.0D).setSyncable(true));

    /** 下界维度伤害减免比例 base=0.0；仅处于下界生效，0.06 → 下界受到全部伤害 ×0.94，减免6% */
    public static final RegistryObject<Attribute> GENERIC_NETHER_DAMAGE_RESIST_PERCENT = ATTRIBUTES.register("generic_nether_damage_resist_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_nether_damage_resist_percent",0.0D,0.0D,1.0D).setSyncable(true));
    /**
     * 综合飞行速度倍率 base=1.0；同时作用于【创造飞行】与【鞘翅滑翔】
     * 与旧 GENERIC_ELYTRA_SPEED_PERCENT（仅鞘翅）互相独立，互不覆盖
     */
    public static final RegistryObject<Attribute> GENERIC_FLY_SPEED_PERCENT = ATTRIBUTES.register("generic_fly_speed_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_fly_speed_percent",
                    1.0D, 0.1D, 5.0D).setSyncable(true));

    /**
     * 魔法伤害输出倍率 base=1.0；预留给第三方魔法模组，原版MC无魔法伤害判定
     */
    public static final RegistryObject<Attribute> GENERIC_MAGIC_DAMAGE_PERCENT = ATTRIBUTES.register("generic_magic_damage_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_magic_damage_percent",
                    1.0D, 0.0D, 10.0D).setSyncable(true));
    /**
     * 吸血倍率【自建独立属性，不依赖任何第三方模组】
     * 含义：近战物理攻击造成伤害的百分比转化为自身生命值回复
     * base=0.0D：无吸血；上限0.30D，最高30%吸血
     * 仅近战物理伤害生效；魔法、投射物伤害不会触发吸血
     */
    public static final RegistryObject<Attribute> GENERIC_LIFESTEAL_PERCENT = ATTRIBUTES.register("generic_lifesteal_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_lifesteal_percent",
                    0.0D,
                    0.0D,
                    0.30D)
                    .setSyncable(true));
    /**
     * 再生倍率 base=1.0；+0.1 → ×1.1，生命恢复速度+10%
     */
    public static final RegistryObject<Attribute> GENERIC_REGENERATION_PERCENT = ATTRIBUTES.register("generic_regeneration_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_regeneration_percent",
                    1.0D, 0.1D, 10.0D).setSyncable(true));

    /**
     * 摔落伤害减免比例 base=0.0；0.2 → 摔落伤害 ×0.8，减免20%摔落伤害
     */
    public static final RegistryObject<Attribute> GENERIC_FALL_DAMAGE_RESIST_PERCENT = ATTRIBUTES.register("generic_fall_damage_resist_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_fall_damage_resist_percent",
                    0.0D, 0.0D, 1.0D).setSyncable(true));
    /**
     * 对正在着火的目标伤害输出倍率 base=1.0；
     * 仅当被攻击目标 isBurning() = true 才生效；+0.2 → ×1.2伤害
     */
    public static final RegistryObject<Attribute> GENERIC_BURNING_TARGET_DAMAGE_PERCENT = ATTRIBUTES.register("generic_burning_target_damage_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_burning_target_damage_percent",
                    1.0D, 0.0D, 10.0D).setSyncable(true));
    /**
     * 凋零伤害抗性倍率，只对凋零伤害生效
     */
    public static final RegistryObject<Attribute> GENERIC_WITHER_DAMAGE_RESIST_PERCENT = ATTRIBUTES.register("generic_wither_damage_resist_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_wither_damage_resist_percent",
                    0.0D, 0.0D, 0.9D).setSyncable(true));
    /**
     * 白天伤害输出倍率 base=1.0；仅主世界白天生效；+0.2 → ×1.2白天伤害
     */
    public static final RegistryObject<Attribute> GENERIC_DAY_DAMAGE_PERCENT = ATTRIBUTES.register("generic_day_damage_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_day_damage_percent",
                    1.0D, 0.0D, 10.0D).setSyncable(true));

    /**
     * 夜晚伤害输出倍率 base=1.0；仅主世界夜晚生效；+0.2 → ×1.2夜晚伤害
     */
    public static final RegistryObject<Attribute> GENERIC_NIGHT_DAMAGE_PERCENT = ATTRIBUTES.register("generic_night_damage_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_night_damage_percent",
                    1.0D, 0.0D, 10.0D).setSyncable(true));

    /**
     * 对亡灵生物伤害输出倍率 base=1.0；攻击亡灵类实体才生效；+0.2 → ×1.2亡灵伤害
     */
    public static final RegistryObject<Attribute> GENERIC_UNDEAD_DAMAGE_PERCENT = ATTRIBUTES.register("generic_undead_damage_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_undead_damage_percent",
                    1.0D, 0.0D, 10.0D).setSyncable(true));

    // ======================= 莱特兰-恶意 联动新增 =======================

    /**
     * 物理伤害减免比例 base=0.0；1.0 → 完全免疫物理伤害
     * 判定口径：伤害来源存在造成伤害的实体（近战、投射物、爆炸等），且不属于魔法伤害
     */
    public static final RegistryObject<Attribute> GENERIC_PHYSICAL_DAMAGE_RESIST_PERCENT = ATTRIBUTES.register("generic_physical_damage_resist_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_physical_damage_resist_percent",
                    0.0D, 0.0D, 1.0D).setSyncable(true));

    /** 魔法伤害减免比例 base=0.0；1.0 → 完全免疫魔法伤害（瞬间伤害、末影珍珠等） */
    public static final RegistryObject<Attribute> GENERIC_MAGIC_DAMAGE_RESIST_PERCENT = ATTRIBUTES.register("generic_magic_damage_resist_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_magic_damage_resist_percent",
                    0.0D, 0.0D, 1.0D).setSyncable(true));

    /** 寒冰伤害减免比例 base=0.0；0.25 → 细雪等寒冰伤害 ×0.75 */
    public static final RegistryObject<Attribute> GENERIC_FREEZE_DAMAGE_RESIST_PERCENT = ATTRIBUTES.register("generic_freeze_damage_resist_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_freeze_damage_resist_percent",
                    0.0D, 0.0D, 1.0D).setSyncable(true));

    /** 护甲穿透比例 base=0.0；0.08 → 攻击时无视目标 8% 护甲（等效降低其护甲值） */
    public static final RegistryObject<Attribute> GENERIC_ARMOR_PIERCE_PERCENT = ATTRIBUTES.register("generic_armor_pierce_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_armor_pierce_percent",
                    0.0D, 0.0D, 1.0D).setSyncable(true));

    /** 伤害反弹比例 base=0.0；0.2 → 承受伤害的 20% 反弹给伤害来源 */
    public static final RegistryObject<Attribute> GENERIC_DAMAGE_REFLECT_PERCENT = ATTRIBUTES.register("generic_damage_reflect_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_damage_reflect_percent",
                    0.0D, 0.0D, 1.0D).setSyncable(true));

    /** 对带负面效果目标的伤害倍率 base=1.0；+0.1 → ×1.1 */
    public static final RegistryObject<Attribute> GENERIC_DEBUFFED_TARGET_DAMAGE_PERCENT = ATTRIBUTES.register("generic_debuffed_target_damage_percent",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_debuffed_target_damage_percent",
                    1.0D, 0.0D, 10.0D).setSyncable(true));

    /**
     * 诡厄巫法聚晶效果强化倍率 base=1.0；+0.10 → ×1.10
     * 覆盖伤害类聚晶增伤、仆从伤害、辅助类效果（弱化层数/铁皮护甲/治疗量等）。
     * 仅作用于法术投射物与法术，不影响玩家普通近战；仆从伤害后续独立处理。
     */
    public static final RegistryObject<Attribute> GOETY_SPELL_POWER = ATTRIBUTES.register("generic_goety_spell_power",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_goety_spell_power",
                    1.0D, 0.0D, 10.0D).setSyncable(true));

    /**
     * 诡厄巫法仆从伤害倍率 base=1.0；+0.10 → ×1.10
     * 仅作用于玩家召唤的 goety 常驻仆从（Owned/Summoned 体系）近战伤害，
     * 不影响玩家普通近战，也不与法术乙属性 {@link #GOETY_SPELL_POWER} 耦合。
     * 挂在玩家身上，仆从攻击时经主人回溯读取；读取层隔离，将来若改挂仆从自身只需调整 Mixin 取值。
     */
    public static final RegistryObject<Attribute> GOETY_SERVANT_POWER = ATTRIBUTES.register("generic_goety_servant_power",
            () -> new RangedAttribute("attribute.carrotlegacy.generic_goety_servant_power",
                    1.0D, 0.0D, 10.0D).setSyncable(true));

    @SubscribeEvent
    public static void addPlayerAttributes(EntityAttributeModificationEvent event) {
        var playerType = EntityType.PLAYER;
        // 如果已经注册过，直接返回防止重复添加
        if(event.has(playerType, GENERIC_ARMOR_PERCENT.get())){
            return;
        }
        event.add(playerType, GENERIC_ARMOR_PERCENT.get());
        event.add(playerType, GENERIC_TOUGHNESS_PERCENT.get());
        event.add(playerType, GENERIC_ALL_DAMAGE.get());
        // 新增幸运倍率属性挂载到玩家
        event.add(playerType, GENERIC_LUCK_PERCENT.get());
        event.add(playerType, GENERIC_MINING_SPEED_PERCENT.get());
        event.add(playerType, GENERIC_FIRE_DAMAGE_RESIST_PERCENT.get());
        event.add(playerType, GENERIC_ELYTRA_SPEED_PERCENT.get());
        event.add(playerType, GENERIC_SWIM_SPEED_PERCENT.get());
        event.add(playerType, GENERIC_AQUATIC_DAMAGE_PERCENT.get());
        event.add(playerType, GENERIC_ALL_DAMAGE_RESIST_PERCENT.get());
        event.add(playerType, GENERIC_EXPLOSION_RESIST_PERCENT.get());
        event.add(EntityType.PLAYER, GENERIC_NETHER_DAMAGE_RESIST_PERCENT.get());
        event.add(playerType, GENERIC_FLY_SPEED_PERCENT.get());
        event.add(playerType, GENERIC_MAGIC_DAMAGE_PERCENT.get());
        event.add(playerType, GENERIC_LIFESTEAL_PERCENT.get());
        event.add(playerType, GENERIC_REGENERATION_PERCENT.get());
        event.add(playerType, GENERIC_FALL_DAMAGE_RESIST_PERCENT.get());
        event.add(playerType, GENERIC_BURNING_TARGET_DAMAGE_PERCENT.get());
        event.add(playerType, GENERIC_WITHER_DAMAGE_RESIST_PERCENT.get());
        event.add(playerType, GENERIC_DAY_DAMAGE_PERCENT.get());
        event.add(playerType, GENERIC_NIGHT_DAMAGE_PERCENT.get());
        event.add(playerType, GENERIC_UNDEAD_DAMAGE_PERCENT.get());
        event.add(playerType, GENERIC_PHYSICAL_DAMAGE_RESIST_PERCENT.get());
        event.add(playerType, GENERIC_MAGIC_DAMAGE_RESIST_PERCENT.get());
        event.add(playerType, GENERIC_FREEZE_DAMAGE_RESIST_PERCENT.get());
        event.add(playerType, GENERIC_ARMOR_PIERCE_PERCENT.get());
        event.add(playerType, GENERIC_DAMAGE_REFLECT_PERCENT.get());
        event.add(playerType, GENERIC_DEBUFFED_TARGET_DAMAGE_PERCENT.get());
        event.add(playerType, GOETY_SPELL_POWER.get());
        event.add(playerType, GOETY_SERVANT_POWER.get());
    }
}
