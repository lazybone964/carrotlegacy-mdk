package com.lazybones.carrotlegacy.compat.goety;

import com.lazybones.carrotlegacy.CarrotLegacy;
import com.lazybones.carrotlegacy.compat.CompatManager;
import com.lazybones.carrotlegacy.init.ModAttributes;
import com.lazybones.carrotlegacy.init.ModFoods;
import com.lazybones.carrotlegacy.init.ModItems;
import com.lazybones.carrotlegacy.item.LegacyCarrotItem;
import com.lazybones.carrotlegacy.util.PlayerCarrotData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * 诡厄巫法（goety）本体联动胡萝卜。
 * <p>
 * 每根胡萝卜携带四项永久属性（首次食用后持久生效，重登/重生由 {@code reloadAllCarrotBonuses} 恢复）：
 * <ul>
 *     <li><b>甲 强效等级</b>：加法挂到 goety 原生 {@code spell_potency}（通用）或对应学派 {@code *_potency}；</li>
 *     <li><b>乙 聚晶效果强化</b>：挂自建 {@link ModAttributes#GOETY_SPELL_POWER} 倍率属性；</li>
 *     <li><b>冷却缩减</b>：goety 原生 {@code cooldown_discount}；</li>
 *     <li><b>吟唱缩减</b>：goety 原生 {@code casting_speed}。</li>
 * </ul>
 * 数值梯度：低 +1 / +10% / 5% / 5%；中 +2 / +15% / 8% / 8%；高 +3 / +20% / 12% / 12%。
 * <p>
 * 注意：goety 冷却/吟唱属性的取值口径为 {@code 1 - 属性值}，正负方向需进游戏实测兜底；
 * 第三方属性若未挂进玩家默认集合，{@code getAttribute} 返回 null 时跳过该属性。
 */
public class GoetyCompat {

    public static final DeferredRegister<Item> GOETY_COMPAT_ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, CarrotLegacy.MOD_ID);
    public static final List<RegistryObject<Item>> GOETY_CARROT_LIST = new ArrayList<>();

    /** UUID 段 d0000001（避开 l2h c0000001、l2c b0000001、eeeab f3000001） */
    private static final List<Entry> ENTRIES = new ArrayList<>();

    // ============ 梯度常量 ============
    /** 低档：强效等级 / 聚晶强化 / 冷却缩减 / 吟唱缩减 / buff 时长 */
    private static final double[] LOW  = {1.0D, 0.10D, 0.05D, 0.05D, 160.0D};
    private static final double[] MID  = {2.0D, 0.15D, 0.08D, 0.08D, 200.0D};
    private static final double[] HIGH = {3.0D, 0.20D, 0.12D, 0.12D, 300.0D};

    /** 仆从流中档：学派强效等级 / 仆从伤害倍率（不挂冷却、吟唱） */
    private static final double[] SERVANT_MID = {2.0D, 0.15D};

    /** 高档法术流胡萝卜追加的仆从伤害倍率（高于仆从聚晶中档 0.15，对齐高档强化档） */
    private static final double HIGH_SERVANT_POWER = 0.20D;

    private record Entry(String nbtKey, String id, String potencyPath, boolean foil,
                         double potencyLevel, double spellPowerPct, double cdDiscount, double castDiscount,
                         double servantPower,
                         List<MobEffectInstance> effects, UUID uuid, String name, int soulEnergy) {}

    public static void registerItems() {
        if (!CompatManager.isGoetyLoaded()) {
            CarrotLegacy.LOGGER.info("goety not loaded, skip goety compat carrots.");
            return;
        }
        CarrotLegacy.LOGGER.info("goety detected, registering goety compat carrots.");

        // ===== 低档：布料 / 锭 / 宝石 / 聚晶灵质 / 黑暗魔杖（通用 spell_potency）=====
        define("dark_fabric_carrot", null, false, LOW,
                eff(MobEffects.DAMAGE_RESISTANCE, 160, 1));
        define("magic_fabric_carrot", null, false, LOW,
                eff(MobEffects.MOVEMENT_SPEED, 160, 1));
        define("occult_fabric_carrot", null, false, LOW,
                eff(MobEffects.DAMAGE_RESISTANCE, 160, 0));
        define("spirit_fabric_carrot", null, false, LOW,
                eff(MobEffects.HEALTH_BOOST, 160, 1));
        define("gale_fabric_carrot", null, false, LOW,
                eff(MobEffects.MOVEMENT_SPEED, 160, 1));
        define("chill_fabric_carrot", null, false, LOW,
                eff(MobEffects.HEALTH_BOOST, 160, 0));
        define("unholy_fabric_carrot", null, false, LOW,
                eff(MobEffects.DAMAGE_RESISTANCE, 160, 1));
        define("cursed_metal_carrot", null, false, LOW, 1000,
                eff(MobEffects.DAMAGE_BOOST, 160, 1));
        define("dark_metal_carrot", null, false, LOW, 10000,
                eff(MobEffects.DAMAGE_RESISTANCE, 160, 0));
        define("pale_steel_carrot", null, false, LOW,
                eff(MobEffects.HEALTH_BOOST, 160, 1));
        define("jade_carrot", null, false, LOW,
                eff(MobEffects.HEALTH_BOOST, 160, 0));
        define("magic_emerald_carrot", null, false, LOW,
                eff(MobEffects.DAMAGE_RESISTANCE, 160, 1));
        define("soul_emerald_carrot", null, false, LOW,
                eff(MobEffects.REGENERATION, 160, 0));
        define("empty_focus_carrot", null, false, LOW,
                eff(MobEffects.MOVEMENT_SPEED, 160, 0));
        define("ectoplasm_carrot", null, false, LOW, 500,
                eff(MobEffects.HEALTH_BOOST, 160, 0));
        define("dark_wand_carrot", null, false, LOW,
                eff(MobEffects.DAMAGE_BOOST, 160, 0));

        // ===== 中档 · 块（通用 spell_potency，附魔光效）=====
        define("enchanted_cursed_metal_carrot", null, true, MID, 5000,
                eff(MobEffects.DAMAGE_RESISTANCE, 200, 1));
        define("enchanted_dark_metal_carrot", null, true, MID, 100000,
                eff(MobEffects.HEALTH_BOOST, 200, 1));
        define("enchanted_pale_steel_carrot", null, true, MID,
                eff(MobEffects.DAMAGE_RESISTANCE, 200, 1));
        define("enchanted_jade_carrot", null, true, MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));
        define("enchanted_magic_emerald_carrot", null, true, MID,
                eff(MobEffects.DAMAGE_RESISTANCE, 200, 2));

        // ===== 中档 · 学派杖（对应学派 *_potency）=====
        define("necro_staff_carrot", "necromancy_potency", false, MID,
                eff(MobEffects.DAMAGE_BOOST, 200, 1));
        define("nether_staff_carrot", "nether_potency", false, MID,
                eff(MobEffects.FIRE_RESISTANCE, 200, 0));
        define("frost_staff_carrot", "frost_potency", false, MID,
                eff(MobEffects.DAMAGE_RESISTANCE, 200, 1));
        define("geo_staff_carrot", "geomancy_potency", false, MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));
        define("wind_staff_carrot", "wind_potency", false, MID,
                eff(MobEffects.MOVEMENT_SPEED, 200, 1));
        define("storm_staff_carrot", "storm_potency", false, MID,
                eff(MobEffects.DAMAGE_BOOST, 200, 1));
        define("wild_staff_carrot", "wild_potency", false, MID,
                eff(MobEffects.REGENERATION, 200, 1));
        define("abyss_staff_carrot", "abyss_potency", false, MID,
                eff(MobEffects.DAMAGE_RESISTANCE, 200, 1));
        define("void_staff_carrot", "void_potency", false, MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));

        // ===== 高档（通用 spell_potency，附魔光效）=====
        define("pure_unholy_blood_carrot", null, true, HIGH, 0, HIGH_SERVANT_POWER,
                eff(MobEffects.HEALTH_BOOST, 300, 2), eff(MobEffects.DAMAGE_RESISTANCE, 300, 1));
        define("soul_ruby_carrot", null, true, HIGH, 0, HIGH_SERVANT_POWER,
                eff(MobEffects.DAMAGE_BOOST, 300, 2));
        define("void_echo_carrot", null, true, HIGH, 0, HIGH_SERVANT_POWER,
                eff(MobEffects.DAMAGE_RESISTANCE, 300, 2));
        define("ominous_orb_carrot", null, true, HIGH, 0, HIGH_SERVANT_POWER,
                eff(MobEffects.DAMAGE_BOOST, 300, 2));
        define("ominous_staff_carrot", null, true, HIGH, 0, HIGH_SERVANT_POWER,
                eff(MobEffects.DAMAGE_BOOST, 300, 1));
        define("nameless_staff_carrot", null, true, HIGH, 0, HIGH_SERVANT_POWER,
                eff(MobEffects.HEALTH_BOOST, 300, 2));

        // ===== 仆从流：召唤仆从聚晶（学派强效 + 仆从伤害倍率，中档）=====
        // —— 亡灵学派 ——
        defineServant("blackguard_carrot", "necromancy_potency", false, SERVANT_MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));
        defineServant("skull_carrot", "necromancy_potency", false, SERVANT_MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));
        defineServant("phantasm_carrot", "necromancy_potency", false, SERVANT_MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));
        defineServant("reaping_carrot", "necromancy_potency", false, SERVANT_MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));
        defineServant("osseous_carrot", "necromancy_potency", false, SERVANT_MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));
        defineServant("vanguard_carrot", "necromancy_potency", false, SERVANT_MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));
        defineServant("spooky_carrot", "necromancy_potency", false, SERVANT_MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));
        defineServant("rotting_carrot", "necromancy_potency", false, SERVANT_MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));
        // —— 荒野学派 ——
        defineServant("carrion_carrot", "wild_potency", false, SERVANT_MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));
        defineServant("hunting_carrot", "wild_potency", false, SERVANT_MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));
        defineServant("leaping_carrot", "wild_potency", false, SERVANT_MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));
        defineServant("mauling_carrot", "wild_potency", false, SERVANT_MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));
        defineServant("slimy_carrot", "wild_potency", false, SERVANT_MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));
        defineServant("whispering_carrot", "wild_potency", false, SERVANT_MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));
        // —— 下界学派 ——
        defineServant("blazing_carrot", "nether_potency", false, SERVANT_MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));
        defineServant("ghastly_carrot", "nether_potency", false, SERVANT_MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));
        // —— 虚空学派 ——
        defineServant("blasting_carrot", "void_potency", false, SERVANT_MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));
        defineServant("snaring_carrot", "void_potency", false, SERVANT_MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));
        defineServant("watching_carrot", "void_potency", false, SERVANT_MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));
        // —— 深渊 / 地脉 / 冰霜 / 风暴 / 幻厄 ——
        defineServant("guardian_carrot", "abyss_potency", false, SERVANT_MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));
        defineServant("ministrous_carrot", "geomancy_potency", false, SERVANT_MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));
        defineServant("frostborn_carrot", "frost_potency", false, SERVANT_MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));
        defineServant("sprightly_carrot", "storm_potency", false, SERVANT_MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));
        defineServant("vexing_carrot", null, false, SERVANT_MID,
                eff(MobEffects.HEALTH_BOOST, 200, 1));

        ModItems.CARROT_ITEMS.addAll(GOETY_CARROT_LIST);
    }

    private static void define(String id, String potencyPath, boolean foil, double[] tier,
                               MobEffectInstance... effects) {
        define(id, potencyPath, foil, tier, 0, 0.0D, effects);
    }

    private static void define(String id, String potencyPath, boolean foil, double[] tier,
                               int soulEnergy, MobEffectInstance... effects) {
        define(id, potencyPath, foil, tier, soulEnergy, 0.0D, effects);
    }

    private static void define(String id, String potencyPath, boolean foil, double[] tier,
                               int soulEnergy, double servantPower, MobEffectInstance... effects) {
        String nbtKey = "ate_goety_" + id;
        int index = ENTRIES.size() + 1;
        UUID uuid = UUID.fromString("d0000001-0000-0000-0000-" + String.format("%012d", index));
        Entry entry = new Entry(nbtKey, id, potencyPath, foil,
                tier[0], tier[1], tier[2], tier[3],
                servantPower,
                List.of(effects), uuid, "goety_" + id, soulEnergy);
        ENTRIES.add(entry);
        RegistryObject<Item> obj = GOETY_COMPAT_ITEMS.register(id, () -> new LegacyCarrotItem(
                new Item.Properties().food(ModFoods.CARROT_FOOD).rarity(Rarity.COMMON),
                nbtKey, foil, entry.effects, Map.of()));
        GOETY_CARROT_LIST.add(obj);
    }

    private static MobEffectInstance eff(MobEffect effect, int duration, int amplifier) {
        return new MobEffectInstance(effect, duration, amplifier);
    }

    /**
     * 仆从流条目：仅挂 学派强效 + 仆从伤害倍率（GOETY_SERVANT_POWER），不挂冷却/吟唱。
     * servantTier = {强效等级, 仆从伤害倍率}。
     */
    private static void defineServant(String id, String potencyPath, boolean foil, double[] servantTier,
                                      MobEffectInstance... effects) {
        defineServant(id, potencyPath, foil, servantTier, 0, effects);
    }

    private static void defineServant(String id, String potencyPath, boolean foil, double[] servantTier,
                                      int soulEnergy, MobEffectInstance... effects) {
        String nbtKey = "ate_goety_" + id;
        int index = ENTRIES.size() + 1;
        UUID uuid = UUID.fromString("d0000001-0000-0000-0000-" + String.format("%012d", index));
        Entry entry = new Entry(nbtKey, id, potencyPath, foil,
                servantTier[0], 0.0D, 0.0D, 0.0D,
                servantTier[1],
                List.of(effects), uuid, "goety_" + id, soulEnergy);
        ENTRIES.add(entry);
        RegistryObject<Item> obj = GOETY_COMPAT_ITEMS.register(id, () -> new LegacyCarrotItem(
                new Item.Properties().food(ModFoods.CARROT_FOOD).rarity(Rarity.COMMON),
                nbtKey, foil, entry.effects, Map.of()));
        GOETY_CARROT_LIST.add(obj);
    }

    // ============ 属性应用 / 恢复（reloadAllCarrotBonuses 入口调用） ============

    /** 重登、重生、换维度后恢复：先清掉本联动旧加成，再按已吃标记重新挂上。 */
    public static void reapply(Player player) {
        if (!CompatManager.isGoetyLoaded() || player.level().isClientSide()) {
            return;
        }
        clear(player);
        for (Entry entry : ENTRIES) {
            if (!PlayerCarrotData.hasAteCarrot(player, entry.nbtKey)) {
                continue;
            }
            applyEntry(player, entry);
        }
    }

    /**
     * 食用完成回调：按 nbtKey 匹配条目，回复该胡萝卜自带的灵魂能量（每次食用都生效，
     * goety 内部按 MaxArcaSouls 钳制上限并同步客户端）。
     */
    public static void consumeCarrot(Player player, String nbtKey) {
        if (!CompatManager.isGoetyLoaded() || player.level().isClientSide()) {
            return;
        }
        for (Entry entry : ENTRIES) {
            if (entry.nbtKey().equals(nbtKey)) {
                applySoulEnergy(player, entry.soulEnergy());
                return;
            }
        }
    }

    // 反射缓存 SEHelper.increaseSouls(Player, int)；goety 不在编译 classpath。
    // 官方兼容入口：先走增益事件，已激活巫术写玩家能力并同步，未激活写入身上 totem 容器。
    private static Class<?> seHelperClass;
    private static Method increaseSoulsMethod;
    private static boolean seResolved = false;

    private static void applySoulEnergy(Player player, int amount) {
        if (amount <= 0) {
            return;
        }
        try {
            if (!seResolved) {
                seResolved = true;
                seHelperClass = Class.forName("com.Polarice3.Goety.utils.SEHelper");
                increaseSoulsMethod = seHelperClass.getMethod("increaseSouls", Player.class, int.class);
            }
            if (increaseSoulsMethod != null) {
                increaseSoulsMethod.invoke(null, player, amount);
            }
        } catch (Throwable t) {
            CarrotLegacy.LOGGER.warn("goety soul energy reply failed: {}", t.getMessage());
        }
    }

    private static void applyEntry(Player player, Entry entry) {
        Attribute potency = resolve(entry.potencyPath());
        if (potency != null) {
            addMod(player, potency, entry.uuid(), entry.name() + "_potency",
                    entry.potencyLevel(), AttributeModifier.Operation.ADDITION);
        }
        addMod(player, ModAttributes.GOETY_SPELL_POWER.get(), entry.uuid(), entry.name() + "_power",
                entry.spellPowerPct(), AttributeModifier.Operation.MULTIPLY_BASE);
        if (entry.servantPower() > 0) {
            addMod(player, ModAttributes.GOETY_SERVANT_POWER.get(), entry.uuid(), entry.name() + "_servant",
                    entry.servantPower(), AttributeModifier.Operation.MULTIPLY_BASE);
        }
        Attribute cooldown = resolve("cooldown_discount");
        if (cooldown != null) {
            addMod(player, cooldown, entry.uuid(), entry.name() + "_cooldown",
                    entry.cdDiscount(), AttributeModifier.Operation.ADDITION);
        }
        Attribute casting = resolve("casting_speed");
        if (casting != null) {
            addMod(player, casting, entry.uuid(), entry.name() + "_casting",
                    entry.castDiscount(), AttributeModifier.Operation.ADDITION);
        }
    }

    private static void clear(Player player) {
        for (Entry entry : ENTRIES) {
            removeMod(player, resolve(entry.potencyPath()), entry.uuid());
            removeMod(player, ModAttributes.GOETY_SPELL_POWER.get(), entry.uuid());
            removeMod(player, ModAttributes.GOETY_SERVANT_POWER.get(), entry.uuid());
            removeMod(player, resolve("cooldown_discount"), entry.uuid());
            removeMod(player, resolve("casting_speed"), entry.uuid());
        }
    }

    private static Attribute resolve(String path) {
        String resolved = (path == null) ? "spell_potency" : path;
        return ForgeRegistries.ATTRIBUTES.getValue(ResourceLocation.tryParse("goety:" + resolved));
    }

    private static void addMod(Player player, Attribute attr, UUID uuid, String name,
                               double amount, AttributeModifier.Operation operation) {
        AttributeInstance instance = player.getAttribute(attr);
        if (instance == null || instance.getModifier(uuid) != null) {
            return;
        }
        instance.addTransientModifier(new AttributeModifier(uuid, name, amount, operation));
    }

    private static void removeMod(Player player, Attribute attr, UUID uuid) {
        AttributeInstance instance = player.getAttribute(attr);
        if (instance != null && instance.getModifier(uuid) != null) {
            instance.removeModifier(uuid);
        }
    }
}
