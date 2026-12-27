package com.lazybones.carrotlegacy.compat.l2hostility;

import com.lazybones.carrotlegacy.CarrotLegacy;
import com.lazybones.carrotlegacy.compat.CompatManager;
import com.lazybones.carrotlegacy.init.ModFoods;
import com.lazybones.carrotlegacy.init.ModItems;
import com.lazybones.carrotlegacy.item.GrowthCarrotItem;
import com.lazybones.carrotlegacy.item.RagnarokCarrotItem;
import com.lazybones.carrotlegacy.item.ReprintCarrotItem;
import com.lazybones.carrotlegacy.item.UndyingCarrotItem;
import com.lazybones.carrotlegacy.util.AllAttributeBonusHelper;
import com.lazybones.carrotlegacy.util.PlayerCarrotData;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * 莱特兰-恶意 l2hostility 联动胡萝卜（动态数值部分）。
 * <p>
 * 目前负责三根「一次性按参数结算」的胡萝卜：
 * <ul>
 *     <li>生长 growth：按玩家在本世界的累计游玩时长折算全属性加成，可重复吃、覆盖式；</li>
 *     <li>诸神黄昏 ragnarok：固定 50% 全属性，一次性；</li>
 *     <li>复印 reprint：左键记录生物 20% 的攻击/生命/护甲，吃下后加到自身，可重复覆盖。</li>
 * </ul>
 * 这三根不在静态加成表里，重登/重生时由 {@link #reapplyDynamic(Player)} 从玩家数据恢复。
 */
public class L2hostilityCompat {

    // ========= UUID 全局唯一（c0000001 段，避开 l2complements 使用的 b0000001 段） =========
    public static final UUID UUID_GROWTH_CARROT = UUID.fromString("c0000001-0000-0000-0000-000000000001");
    public static final UUID UUID_RAGNAROK_CARROT = UUID.fromString("c0000001-0000-0000-0000-000000000002");
    public static final UUID UUID_REPRINT_CARROT = UUID.fromString("c0000001-0000-0000-0000-000000000003");

    public static final String MODIFIER_GROWTH = "carrotlegacy_growth";
    public static final String MODIFIER_RAGNAROK = "carrotlegacy_ragnarok";
    public static final String MODIFIER_REPRINT = "carrotlegacy_reprint";

    public static final String NBT_GROWTH = "ate_l2hostility_growth_carrot";
    public static final String NBT_RAGNAROK = "ate_l2hostility_ragnarok_carrot";
    public static final String NBT_REPRINT = "ate_l2hostility_reprint_carrot";

    public static final DeferredRegister<Item> L2HOSTILITY_COMPAT_ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, CarrotLegacy.MOD_ID);
    public static final List<RegistryObject<Item>> L2HOSTILITY_CARROT_LIST = new ArrayList<>();

    public static RegistryObject<Item> GROWTH_CARROT;
    public static RegistryObject<Item> RAGNAROK_CARROT;
    public static RegistryObject<Item> REPRINT_CARROT;
    public static RegistryObject<Item> UNDYING_CARROT;

    /** 生成一次性永久加成胡萝卜（属性走 CarrotAttributeHelper 静态表） */
    private static RegistryObject<Item> staticCarrot(String id, boolean foil,
                                                     net.minecraft.world.effect.MobEffectInstance... effects) {
        return register(id, () -> new com.lazybones.carrotlegacy.item.LegacyCarrotItem(
                new Item.Properties().food(ModFoods.CARROT_FOOD).rarity(Rarity.COMMON),
                "ate_l2hostility_" + id,
                foil,
                List.of(effects),
                java.util.Map.of()));
    }

    public static void registerItems() {
        if (!CompatManager.isL2hostilityLoaded()) {
            CarrotLegacy.LOGGER.info("l2hostility not loaded, skip l2hostility compat carrots.");
            return;
        }
        CarrotLegacy.LOGGER.info("l2hostility detected, registering l2hostility compat carrots.");

        GROWTH_CARROT = register("growth_carrot", () -> new GrowthCarrotItem(
                new Item.Properties().food(ModFoods.CARROT_FOOD).rarity(Rarity.COMMON),
                NBT_GROWTH, UUID_GROWTH_CARROT, MODIFIER_GROWTH));

        RAGNAROK_CARROT = register("ragnarok_carrot", () -> new RagnarokCarrotItem(
                new Item.Properties().food(ModFoods.CARROT_FOOD).rarity(Rarity.COMMON),
                NBT_RAGNAROK, UUID_RAGNAROK_CARROT, MODIFIER_RAGNAROK));

        REPRINT_CARROT = register("reprint_carrot", () -> new ReprintCarrotItem(
                new Item.Properties().food(ModFoods.CARROT_FOOD).rarity(Rarity.COMMON),
                UUID_REPRINT_CARROT, MODIFIER_REPRINT));

        // ===== 材料胡萝卜（伤害高、额外承伤）=====
        staticCarrot("chaos_ingot_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_BOOST, 200, 1));
        staticCarrot("miracle_ingot_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE, 200, 1));
        staticCarrot("miracle_powder_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_BOOST, 160, 0));
        staticCarrot("hostility_essence_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_BOOST, 160, 0));
        // 唯二带附魔光效的两根：混沌块 / 奇迹块
        staticCarrot("chaos_block_carrot", true,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_BOOST, 300, 2));
        staticCarrot("miracle_block_carrot", true,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE, 300, 2));

        // ===== 词条胡萝卜 =====
        staticCarrot("regenerate_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.REGENERATION, 160, 1));
        staticCarrot("protection_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE, 200, 0));
        staticCarrot("speedy_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED, 160, 1));
        staticCarrot("tank_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.HEALTH_BOOST, 200, 1));
        staticCarrot("withering_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE, 160, 0));
        staticCarrot("flame_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.FIRE_RESISTANCE, 160, 0));
        staticCarrot("drain_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_BOOST, 160, 0));
        staticCarrot("reflect_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE, 160, 0));
        staticCarrot("dementor_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE, 200, 1));
        staticCarrot("dispelling_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE, 200, 1));
        staticCarrot("freezing_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE, 160, 1));
        staticCarrot("adaptive_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE, 240, 1));
        staticCarrot("corrosion_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE, 160, 0));
        staticCarrot("erosion_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE, 160, 0));
        // 诅咒：属性走静态表，另带 8 秒「命中挂诅咒」窗口
        register("cursed_carrot", () -> new com.lazybones.carrotlegacy.item.CursedCarrotItem(
                new Item.Properties().food(ModFoods.CARROT_FOOD).rarity(Rarity.COMMON),
                "ate_l2hostility_cursed_carrot"));
        staticCarrot("soul_burner_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.FIRE_RESISTANCE, 1200, 0));

        // ===== 恶意词条（负面目标增伤主题，各带一项主题属性与临时 buff）=====
        staticCarrot("gravity_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.HEALTH_BOOST, 200, 2));
        staticCarrot("blindness_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE, 160, 0));
        staticCarrot("weakness_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_BOOST, 160, 0));
        staticCarrot("levitation_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.JUMP, 200, 1));
        staticCarrot("moonwalk_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED, 160, 1));
        staticCarrot("nausea_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE, 160, 0));
        staticCarrot("poison_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.REGENERATION, 160, 0));
        staticCarrot("slowness_carrot", false,
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE, 160, 0));

        // 不死：每次吃都给一个不死图腾，属性只在首次生效
        UNDYING_CARROT = register("undying_carrot", () -> new UndyingCarrotItem(
                new Item.Properties().food(ModFoods.CARROT_FOOD).rarity(Rarity.COMMON),
                "ate_l2hostility_undying_carrot"));

        ModItems.CARROT_ITEMS.addAll(L2HOSTILITY_CARROT_LIST);
    }

    private static RegistryObject<Item> register(String id, java.util.function.Supplier<Item> supplier) {
        RegistryObject<Item> obj = L2HOSTILITY_COMPAT_ITEMS.register(id, supplier);
        L2HOSTILITY_CARROT_LIST.add(obj);
        return obj;
    }

    // ===== 诅咒效果（来自 L2Complements，按注册表运行时查表，软依赖）=====
    private static net.minecraft.world.effect.MobEffect cursedEffect;
    private static boolean cursedResolved;

    /** 取 l2complements:cursed，找不到返回 null（此时诅咒胡萝卜只保留永久属性） */
    public static net.minecraft.world.effect.MobEffect getCursedEffect() {
        if (!cursedResolved) {
            cursedResolved = true;
            cursedEffect = ForgeRegistries.MOB_EFFECTS.getValue(
                    net.minecraft.resources.ResourceLocation.tryParse("l2complements:cursed"));
            if (cursedEffect == null) {
                CarrotLegacy.LOGGER.warn("effect l2complements:cursed not found, cursed carrot window disabled.");
            }
        }
        return cursedEffect;
    }

    /**
     * 从玩家持久数据恢复三根动态胡萝卜的加成。
     * 属性修饰符是 transient 的，重登/重生后必须重新挂上去，入口在
     * {@code CarrotAttributeHelper#reloadAllCarrotBonuses}。
     */
    public static void reapplyDynamic(Player player) {
        if (!CompatManager.isL2hostilityLoaded() || player.level().isClientSide()) {
            return;
        }
        // 生长：数值直接存在玩家数据里，0 表示没吃过
        double growth = PlayerCarrotData.getDouble(player, GrowthCarrotItem.NBT_BONUS);
        AllAttributeBonusHelper.apply(player, UUID_GROWTH_CARROT, MODIFIER_GROWTH, growth);

        // 诸神黄昏：一次性标记
        if (PlayerCarrotData.hasAteCarrot(player, NBT_RAGNAROK)) {
            AllAttributeBonusHelper.apply(player, UUID_RAGNAROK_CARROT, MODIFIER_RAGNAROK, RagnarokCarrotItem.RATIO);
        }

        // 复印：有记录才恢复
        boolean hasCopy = PlayerCarrotData.getDouble(player, ReprintCarrotItem.NBT_ATTACK) > 0.0D
                || PlayerCarrotData.getDouble(player, ReprintCarrotItem.NBT_HEALTH) > 0.0D
                || PlayerCarrotData.getDouble(player, ReprintCarrotItem.NBT_ARMOR) > 0.0D;
        if (hasCopy) {
            ReprintCarrotItem.applyCopy(player, UUID_REPRINT_CARROT, MODIFIER_REPRINT);
        }
    }
}