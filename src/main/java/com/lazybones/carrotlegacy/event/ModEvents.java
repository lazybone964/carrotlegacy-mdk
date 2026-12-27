package com.lazybones.carrotlegacy.event;

import com.lazybones.carrotlegacy.CarrotLegacy;
import com.lazybones.carrotlegacy.compat.CompatManager;
import com.lazybones.carrotlegacy.init.ModAttributes;
import com.lazybones.carrotlegacy.util.CarrotAttributeHelper;
import com.lazybones.carrotlegacy.util.PlayerCarrotData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.resources.ResourceKey;

import java.util.Optional;
import java.util.Set;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = CarrotLegacy.MOD_ID)
public class ModEvents {
    // region 原版金胡萝卜食用
    @SubscribeEvent
    public static void onItemFinishUse(LivingEntityUseItemEvent.Finish event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if(player.level().isClientSide()) return;
        var stack = event.getItem();
        if(stack.getItem() == Items.GOLDEN_CARROT) {
            final String GOLDEN_CARROT_KEY = "ate_vanilla_golden_carrot";
            if(!PlayerCarrotData.hasAteCarrot(player, GOLDEN_CARROT_KEY)) {
                CarrotAttributeHelper.markAteCarrot(player, GOLDEN_CARROT_KEY);
            }
        }
    }
    // endregion

    // region 属性重载：登录、复活、切换维度
    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        Player player = event.getEntity();
        if(player.level().isClientSide()) return;
        CarrotAttributeHelper.reloadAllCarrotBonuses(player);
    }
    @SubscribeEvent
    public static void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent event) {
        Player player = event.getEntity();
        if(player.level().isClientSide()) return;
        CarrotAttributeHelper.reloadAllCarrotBonuses(player);
    }
    @SubscribeEvent
    public static void onDimensionChange(PlayerEvent.PlayerChangedDimensionEvent event) {
        Player player = event.getEntity();
        if(player.level().isClientSide()) return;
        CarrotAttributeHelper.reloadAllCarrotBonuses(player);
    }
    /**
     * 死亡重生时把胡萝卜相关的持久数据带到新玩家实体。
     * 不复制的话，生长/复印这类按参数结算的胡萝卜（以及所有“已吃过”标记）会在死亡后归零。
     */
    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        if(event.isWasDeath()) {
            event.getEntity().getPersistentData().merge(event.getOriginal().getPersistentData());
        }
    }
    // endregion

    // region 受伤事件：输出伤害、护甲韧性近似倍率、火焰减伤
    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event){
        var victim = event.getEntity();
        if(victim.level().isClientSide()) return;
        // 玩家输出伤害：全部伤害倍率
        if(event.getSource().getEntity() instanceof Player attacker){
            double mul = attacker.getAttributeValue(ModAttributes.GENERIC_ALL_DAMAGE.get());
            event.setAmount((float)(event.getAmount() * mul));
        }
        if(victim instanceof Player player){
            float dmg = event.getAmount();
            // 火焰伤害减免
            boolean fireDmg = event.getSource().is(DamageTypes.IN_FIRE)
                    || event.getSource().is(DamageTypes.LAVA)
                    || event.getSource().is(DamageTypes.ON_FIRE)
                    || event.getSource().is(DamageTypes.HOT_FLOOR);
            if(fireDmg){
                double fireResist = Math.min(1.0D, Math.max(0.0D,
                        player.getAttributeValue(ModAttributes.GENERIC_FIRE_DAMAGE_RESIST_PERCENT.get())));
                dmg = (float)(dmg * (1.0D - fireResist));
            }
            //摔落伤害抗性
            if(event.getSource().is(DamageTypes.FALL)){
                double fallResist = Math.min(1.0D, Math.max(0.0D,
                        player.getAttributeValue(ModAttributes.GENERIC_FALL_DAMAGE_RESIST_PERCENT.get())));
                dmg = (float)(dmg * (1.0D - fallResist));
            }
            // ----【修复双重计算BUG】简易近似方案：对已经护甲计算后的伤害做缩放，不重跑原版护甲公式
            double armMul = player.getAttributeValue(ModAttributes.GENERIC_ARMOR_PERCENT.get());
            double toughMul = player.getAttributeValue(ModAttributes.GENERIC_TOUGHNESS_PERCENT.get());
            double combineScale = (armMul + toughMul) / 2.0D;
            if(combineScale > 1.0D){
                dmg = (float)(dmg / combineScale);
            }
            event.setAmount(Math.max(dmg, 1.0F)); //保底至少1点伤害，防止无敌
        }
    }
    // endregion
    /**
     * GENERIC_DAY_DAMAGE_PERCENT：白天伤害倍率
     * 仅主世界 && 白天才触发倍率
     */
    @SubscribeEvent
    public static void dayDamageBoost(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof Player attacker)) return;
        if (attacker.level().isClientSide()) return;
        // 必须是主世界，下界末地无昼夜
        if (!attacker.level().dimension().equals(net.minecraft.world.level.Level.OVERWORLD)) return;
        long dayTime = attacker.level().getDayTime() % 24000L;
        // 0~11999 白天
        if (!(dayTime < 12000L)) return;
        var attr = attacker.getAttribute(ModAttributes.GENERIC_DAY_DAMAGE_PERCENT.get());
        if (attr == null) return;
        double mul = attr.getValue();
        event.setAmount((float)(event.getAmount() * mul));
    }

    /**
     * GENERIC_NIGHT_DAMAGE_PERCENT：夜晚伤害倍率
     * 仅主世界 && 夜晚才触发倍率
     */
    @SubscribeEvent
    public static void nightDamageBoost(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof Player attacker)) return;
        if (attacker.level().isClientSide()) return;
        long dayTime = attacker.level().getDayTime() % 24000L;
        // 12000~23999 夜晚
        if (!(dayTime >= 12000L)) return;
        var attr = attacker.getAttribute(ModAttributes.GENERIC_NIGHT_DAMAGE_PERCENT.get());
        if (attr == null) return;
        double mul = attr.getValue();
        event.setAmount((float)(event.getAmount() * mul));
    }


    /**
     * GENERIC_UNDEAD_DAMAGE_PERCENT：对亡灵生物增伤
     * 判断目标实体的枚举生物类别是UNDEAD亡灵
     */
    @SubscribeEvent
    public static void undeadDamageBoost(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof Player attacker)) return;
        if (attacker.level().isClientSide()) return;
        var victim = event.getEntity();
        // 实体类别为亡灵(Zombie、Skeleton、Wither等)
        if(victim.getMobType() != net.minecraft.world.entity.MobType.UNDEAD){
            return;
        }
        var attr = attacker.getAttribute(ModAttributes.GENERIC_UNDEAD_DAMAGE_PERCENT.get());
        if (attr == null) return;
        double mul = attr.getValue();
        event.setAmount((float)(event.getAmount() * mul));
    }
    // endregion
    // region 挖掘速度倍率
    @SubscribeEvent
    public static void onBreakSpeed(PlayerEvent.BreakSpeed event){
        Player player = event.getEntity();
        var attr = player.getAttribute(ModAttributes.GENERIC_MINING_SPEED_PERCENT.get());
        if(attr != null){
            float newSpeed = (float)(event.getNewSpeed() * attr.getValue());
            event.setNewSpeed(newSpeed);
        }
    }
    // endregion

    // 飞行/鞘翅速度倍率：移动在客户端本地模拟，必须在客户端处理 → 见 ClientModEvents.localPlayerSpeedTick

    // 游泳速度倍率：同上，客户端处理 → 见 ClientModEvents.localPlayerSwimSpeedTick

    /** 海洋之心胡萝卜：玩家处于水下时，攻击获得额外伤害加成 */
    @SubscribeEvent
    public static void aquaticDamageBoost(LivingHurtEvent event){
        // 获取攻击者玩家
        if(!(event.getSource().getEntity() instanceof Player player)) return;
        if(player.level().isClientSide()) return;

        // ✅关键判断：攻击者玩家本人是否处在水中
        if(player.isInWater()){
            var aquaDmgAttr = player.getAttribute(ModAttributes.GENERIC_AQUATIC_DAMAGE_PERCENT.get());
            if(aquaDmgAttr != null){
                event.setAmount((float)(event.getAmount() * aquaDmgAttr.getValue()));
            }
        }
    }
    // endregion
    /**黑曜石胡萝卜：全伤害减免 */
    @SubscribeEvent
    public static void allDamageResistEvent(LivingHurtEvent event){
        if(!(event.getEntity() instanceof Player player)) return;
        if(player.level().isClientSide()) return;
        float dmg = event.getAmount();
        var resistAttr = player.getAttribute(ModAttributes.GENERIC_ALL_DAMAGE_RESIST_PERCENT.get());
        if(resistAttr != null){
            double resist = Math.min(1.0D, Math.max(0.0D, resistAttr.getValue()));
            dmg = (float)(dmg * (1.0D - resist));
        }
        event.setAmount(Math.max(dmg,1.0F));
    }

    /**哭泣黑曜石胡萝卜：爆炸伤害减免 */
    @SubscribeEvent
    public static void explosionResistEvent(LivingHurtEvent event){
        if(!(event.getEntity() instanceof Player player)) return;
        if(player.level().isClientSide()) return;
        if(!event.getSource().is(DamageTypes.EXPLOSION) && !event.getSource().is(DamageTypes.PLAYER_EXPLOSION)){
            return;
        }
        float dmg = event.getAmount();
        var expResistAttr = player.getAttribute(ModAttributes.GENERIC_EXPLOSION_RESIST_PERCENT.get());
        if(expResistAttr != null){
            double resist = Math.min(1.0D, Math.max(0.0D, expResistAttr.getValue()));
            dmg = (float)(dmg * (1.0D - resist));
        }
        event.setAmount(Math.max(dmg,1.0F));
    }
    // endregion

    /**哭泣黑曜石胡萝卜：在下界维度时全部伤害减免 */
    @SubscribeEvent
    public static void netherDamageResistEvent(LivingHurtEvent event){
        if(!(event.getEntity() instanceof Player player)) return;
        if(player.level().isClientSide()) return;
        //只在下界生效
        if(!player.level().dimension().equals(net.minecraft.world.level.Level.NETHER)){
            return;
        }
        float dmg = event.getAmount();
        var netherResistAttr = player.getAttribute(ModAttributes.GENERIC_NETHER_DAMAGE_RESIST_PERCENT.get());
        if(netherResistAttr != null){
            double resist = Math.min(1.0D, Math.max(0.0D, netherResistAttr.getValue()));
            dmg = (float)(dmg * (1.0D - resist));
        }
        event.setAmount(Math.max(dmg,1.0F));
    }
    // endregion
    /**
     * GENERIC_MAGIC_DAMAGE_PERCENT：魔法伤害倍率
     * 生效：原版magic / indirect_magic（药水、中毒、唤魔尖牙、暮色巫妖权杖）
     * 注意：自建DamageType的魔法模组(铁魔法等)不会被捕获，预留兼容口子
     */
    private static int magicBoostLogCount = 0;
    private static int magicDiagCount = 0;

    @SubscribeEvent
    public static void magicDamageBoost(LivingHurtEvent event) {
        var src = event.getSource();
        Entity attacker = resolveAttacker(src);
        boolean magic = isMagicDamage(src);

        String diagKey = src.typeHolder().unwrapKey().map(k -> k.location().toString()).orElse("?");
        boolean diagGoety = diagKey.startsWith("goety:");
        if ((attacker != null || diagGoety) && magicDiagCount < 50) {
            magicDiagCount++;
            CarrotLegacy.LOGGER.info("[carrotlegacy] magicDiag srcClass={} key={} direct={} entity={} attacker={} magic={} player={}",
                    src.getClass().getName(), diagKey,
                    nullSafeName(src.getDirectEntity()), nullSafeName(src.getEntity()),
                    attacker == null ? "null" : attacker.getClass().getName(),
                    magic, attacker instanceof Player);
        }

        if(!(attacker instanceof Player player)) return;
        if(player.level().isClientSide()) return;
        if(!magic){
            return;
        }

        var magicAttr = player.getAttribute(ModAttributes.GENERIC_MAGIC_DAMAGE_PERCENT.get());
        if(magicAttr == null) return;

        double mul = magicAttr.getValue();
        if (magicBoostLogCount < 10) {
            magicBoostLogCount++;
            CarrotLegacy.LOGGER.info("[carrotlegacy] magicBoost player={} source={} attacker={} magicMul={} amount={}",
                    player.getName().getString(),
                    src.typeHolder().unwrapKey().map(k -> k.location().toString()).orElse("?"),
                    attacker.getClass().getName(), mul, event.getAmount());
        }
        event.setAmount((float)(event.getAmount() * mul));
    }

    private static String nullSafeName(Entity e) {
        return e == null ? "null" : e.getClass().getName();
    }

    /**
     * 从伤害源回溯真正的施害实体。
     * 投射物伤害源里两个标准字段分别装投射物和主人（不同伤害源/模组顺序不一致），
     * goety 自定义源还把主人存在 {@code getOwner()}。这里把所有候选字段都取出来，
     * 优先返回其中的玩家；没有玩家再返回第一个非空实体。软依赖不硬引 goety 类。
     */
    private static Entity resolveAttacker(DamageSource src) {
        if (src == null) return null;
        Entity[] candidates = { src.getEntity(), src.getDirectEntity(), reflectOwner(src) };
        for (Entity e : candidates) {
            if (e instanceof Player) return e;
        }
        for (Entity e : candidates) {
            if (e != null) return e;
        }
        return null;
    }

    private static Entity reflectOwner(DamageSource src) {
        try {
            var m = src.getClass().getMethod("getOwner");
            Object owner = m.invoke(src);
            if (owner instanceof Entity e) return e;
        } catch (ReflectiveOperationException ignored) {
        }
        return null;
    }
    // endregion
    /**
     * GENERIC_LIFESTEAL_PERCENT 近战吸血事件
     * 仅玩家近战物理攻击生效；投射物、魔法伤害不触发吸血
     */
    @SubscribeEvent(priority = EventPriority.NORMAL)
    public static void onMeleeLifesteal(LivingHurtEvent event)
    {
        // 攻击者必须是玩家
        if (!(event.getSource().getEntity() instanceof Player attacker))
        {
            return;
        }
        // 客户端直接跳过，只服务端执行回血逻辑
        if (attacker.level().isClientSide())
        {
            return;
        }

        DamageSource src = event.getSource();

        AttributeInstance lifestealAttr = attacker.getAttribute(ModAttributes.GENERIC_LIFESTEAL_PERCENT.get());
        if(lifestealAttr == null || lifestealAttr.getValue() <= 0.0D)
        {
            return;
        }

        float dealtDamage = event.getAmount();
        float healValue = (float) (dealtDamage * lifestealAttr.getValue());
        attacker.heal(healValue);
    }
    // endregion
    /**
     * GENERIC_REGENERATION_PERCENT 再生倍率
     * 只放大原版饥饿满时自然回血；药水再生不受干扰
     */
    @SubscribeEvent
    public static void onPlayerTickRegen(TickEvent.PlayerTickEvent event){
        Player player = event.player;
        if(event.phase != TickEvent.Phase.END) return;
        if(player.level().isClientSide()) return;
        //饥饿满、血量不满才执行额外回血
        if(player.getFoodData().getFoodLevel() >= 20 && player.getHealth() < player.getMaxHealth()){
            var regenAttr = player.getAttribute(ModAttributes.GENERIC_REGENERATION_PERCENT.get());
            if(regenAttr != null){
                double mul = regenAttr.getValue();
                if(mul > 1.0D){
                    //每20tick执行一次，多出倍率部分做额外治疗
                    if(player.tickCount % 20 == 0){
                        float extraHeal = (float) (1.0F * (mul - 1.0D));
                        player.heal(extraHeal);
                    }
                }
            }
        }
    }
    // endregion
    /**
     * 特殊上限胡萝卜（迟缓 / 滞水）：每 20 tick 复查一次上限。
     * 药水、其它模组等外部来源给的速度修饰符会改变属性值，这里把它重新压回上限之内。
     * 未食用过上限胡萝卜的玩家直接跳过。
     */
    @SubscribeEvent
    public static void onPlayerTickSlowCap(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Player player = event.player;
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return;
        if (CarrotAttributeHelper.getSlowStacks(player, false) > 0
                || CarrotAttributeHelper.getSlowStacks(player, true) > 0) {
            CarrotAttributeHelper.refreshSlowStacks(player);
        }
    }
    /**
     * GENERIC_BURNING_TARGET_DAMAGE_PERCENT：对正在燃烧的目标增伤
     * 仅目标实体剩余燃烧tick>0才会触发倍率；目标没着火属性无效果
     */
    @SubscribeEvent
    public static void burningTargetDamageBoost(LivingHurtEvent event) {
        //攻击者必须是玩家
        if (!(event.getSource().getEntity() instanceof Player attacker)) return;
        if(attacker.level().isClientSide()) return;
        //获取被打的实体
        var victim = event.getEntity();
        //1.20.1 没有isBurning()，改用getRemainingFireTicks()
        if(victim.getRemainingFireTicks() <= 0){
            return;
        }
        var burnDmgAttr = attacker.getAttribute(ModAttributes.GENERIC_BURNING_TARGET_DAMAGE_PERCENT.get());
        if(burnDmgAttr == null) return;
        double mul = burnDmgAttr.getValue();
        event.setAmount((float)(event.getAmount() * mul));
    }
    // endregion

    @SubscribeEvent
    public static void witherResistBoost(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;
        if (!event.getSource().is(DamageTypes.WITHER)) return;

        var attr = player.getAttribute(ModAttributes.GENERIC_WITHER_DAMAGE_RESIST_PERCENT.get());
        if (attr == null) return;
        double resist = attr.getValue();
        double finalMultiplier = 1.0 - resist;
        event.setAmount((float) (event.getAmount() * finalMultiplier));
    }
    // endregion

    // ==================== 莱特兰-恶意 联动：伤害口径事件 ====================

    /** 反射事件的防递归标记（打在攻击者身上，反射伤害不会再次触发反射） */
    private static final String REFLECT_MARK = "carrotlegacy_reflecting";

    /** goety 中按仆从近战 / 爆炸处理、不纳入通用魔法增伤的伤害类型 */
    private static final Set<String> GOETY_NON_MAGIC = Set.of("summon", "loot_explode", "loot_explode_owned");

    private static boolean isMagicDamage(DamageSource src) {
        return src.is(DamageTypes.MAGIC) || src.is(DamageTypes.INDIRECT_MAGIC) || isGoetySpellDamage(src);
    }

    /**
     * goety 自建伤害类型：除仆从近战（summon）、爆炸（loot_explode 系列）外，
     * 其余元素 / 灵魂 / 魔法火 / 酸毒刺 / 闪电等按法术魔法伤害计入通用魔法增伤。
     * 未安装 goety 时直接返回 false，不触碰其类。
     */
    private static boolean isGoetySpellDamage(DamageSource src) {
        if (!CompatManager.isGoetyLoaded()) return false;
        Optional<ResourceKey<DamageType>> opt = src.typeHolder().unwrapKey();
        if (opt.isEmpty()) return false;
        ResourceLocation loc = opt.get().location();
        if (!"goety".equals(loc.getNamespace())) return false;
        return !GOETY_NON_MAGIC.contains(loc.getPath());
    }

    /** 摄魂：物理伤害减免（有伤害实体、且非魔法/非寒冰/非凋零的都算物理） */
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void physicalDamageResist(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof Player player) || player.level().isClientSide()) return;
        var src = event.getSource();
        if (isMagicDamage(src) || src.is(DamageTypes.FREEZE) || src.is(DamageTypes.WITHER)) return;
        if (src.getEntity() == null) return;
        var attr = player.getAttribute(ModAttributes.GENERIC_PHYSICAL_DAMAGE_RESIST_PERCENT.get());
        if (attr == null) return;
        double resist = net.minecraft.util.Mth.clamp(attr.getValue(), 0.0D, 1.0D);
        if (Math.abs(resist) < 1.0E-4D) return;
        event.setAmount((float) (event.getAmount() * (1.0D - resist)));
    }

    /** 破魔：魔法伤害减免 */
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void magicDamageResist(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof Player player) || player.level().isClientSide()) return;
        if (!isMagicDamage(event.getSource())) return;
        var attr = player.getAttribute(ModAttributes.GENERIC_MAGIC_DAMAGE_RESIST_PERCENT.get());
        if (attr == null) return;
        double resist = net.minecraft.util.Mth.clamp(attr.getValue(), 0.0D, 1.0D);
        if (Math.abs(resist) < 1.0E-4D) return;
        event.setAmount((float) (event.getAmount() * (1.0D - resist)));
    }

    /** 寒流：寒冰伤害减免（细雪等） */
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void freezeDamageResist(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof Player player) || player.level().isClientSide()) return;
        if (!event.getSource().is(DamageTypes.FREEZE)) return;
        var attr = player.getAttribute(ModAttributes.GENERIC_FREEZE_DAMAGE_RESIST_PERCENT.get());
        if (attr == null) return;
        double resist = net.minecraft.util.Mth.clamp(attr.getValue(), 0.0D, 1.0D);
        if (Math.abs(resist) < 1.0E-4D) return;
        event.setAmount((float) (event.getAmount() * (1.0D - resist)));
    }

    /**
     * 腐蚀 / 风蚀：护甲穿透。
     * 在护甲结算之前（LivingHurtEvent）把伤害预放大，使最终结果等效于目标护甲降低 X%。
     */
    @SubscribeEvent
    public static void armorPierceBoost(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof Player player) || player.level().isClientSide()) return;
        var attr = player.getAttribute(ModAttributes.GENERIC_ARMOR_PIERCE_PERCENT.get());
        if (attr == null) return;
        double pierce = net.minecraft.util.Mth.clamp(attr.getValue(), 0.0D, 1.0D);
        if (pierce <= 1.0E-4D) return;
        net.minecraft.world.entity.LivingEntity target = event.getEntity();
        float armor = target.getArmorValue();
        if (armor <= 0.0F) return;
        float toughness = (float) target.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS);
        float raw = event.getAmount();
        float after = net.minecraft.world.damagesource.CombatRules.getDamageAfterAbsorb(raw, armor, toughness);
        float afterPierce = net.minecraft.world.damagesource.CombatRules.getDamageAfterAbsorb(
                raw, (float) (armor * (1.0D - pierce)), toughness);
        if (after <= 1.0E-4F) return;
        event.setAmount(raw * (afterPierce / after));
    }

    /** 反射：把承受伤害的一定比例反弹给伤害来源 */
    @SubscribeEvent
    public static void damageReflect(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof Player player) || player.level().isClientSide()) return;
        var attr = player.getAttribute(ModAttributes.GENERIC_DAMAGE_REFLECT_PERCENT.get());
        if (attr == null) return;
        double ratio = net.minecraft.util.Mth.clamp(attr.getValue(), 0.0D, 1.0D);
        if (ratio <= 1.0E-4D) return;
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == player) return;
        if (attacker.getPersistentData().getBoolean(REFLECT_MARK)) return;
        float dmg = (float) (event.getAmount() * ratio);
        if (dmg <= 0.0F) return;
        attacker.getPersistentData().putBoolean(REFLECT_MARK, true);
        try {
            attacker.hurt(player.damageSources().thorns(player), dmg);
        } finally {
            attacker.getPersistentData().remove(REFLECT_MARK);
        }
    }

    /** 嗜魔：对带有负面效果的目标增伤 */
    @SubscribeEvent
    public static void debuffedTargetDamageBoost(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof Player player) || player.level().isClientSide()) return;
        net.minecraft.world.entity.LivingEntity target = event.getEntity();
        var attr = player.getAttribute(ModAttributes.GENERIC_DEBUFFED_TARGET_DAMAGE_PERCENT.get());
        if (attr == null) return;
        double mult = attr.getValue();
        if (Math.abs(mult - 1.0D) < 1.0E-4D) return;
        boolean debuffed = target.getActiveEffects().stream()
                .anyMatch(e -> !e.getEffect().isBeneficial());
        if (!debuffed) return;
        event.setAmount((float) (event.getAmount() * mult));
    }

    /**
     * 诅咒胡萝卜：食用后 8 秒内，攻击命中给目标挂 l2complements:cursed。
     */
    @SubscribeEvent
    public static void cursedWindowHit(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof Player player) || player.level().isClientSide()) return;
        double until = PlayerCarrotData.getDouble(player, com.lazybones.carrotlegacy.item.CursedCarrotItem.NBT_CURSED_UNTIL);
        if (until <= 0.0D) return;
        if (player.level().getGameTime() > until) return;
        var effect = com.lazybones.carrotlegacy.compat.l2hostility.L2hostilityCompat.getCursedEffect();
        if (effect == null) return;
        net.minecraft.world.entity.LivingEntity target = event.getEntity();
        if (target == player) return;
        target.addEffect(new net.minecraft.world.effect.MobEffectInstance(effect, 200, 0));
    }

    // ==================== 不死图腾：背包任意位置生效 ====================

    /** 防止同一 tick 内多次触发（多段伤害 / 连续死亡事件） */
    private static final Map<UUID, Long> TOTEM_LAST_USE = new HashMap<>();

    /**
     * 首选拦截点：在扣血之前就把致命伤害吃掉，玩家根本不会进入死亡流程。
     * 用 LOW 优先级是刻意的——排在减伤处理之后，拿到的是最终数值，
     * 否则高减伤角色会被“原始致命伤害”误判，白掉一个图腾。
     */
    @SubscribeEvent(priority = EventPriority.LOW)
    public static void inventoryTotemHurt(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof Player player) || player.level().isClientSide()) return;
        float amount = event.getAmount();
        if (amount <= 0.0F) return;
        // 连血量 + 伤害吸收都打不穿，不触发
        if (amount < player.getHealth() + player.getAbsorptionAmount()) return;
        if (!tryConsumeTotem(player)) return;

        event.setAmount(0.0F);
        event.setCanceled(true);
        applyTotemRescue(player);
    }

    /** 兜底：绕过 hurt 直接判定死亡的路径（如虚空）仍走这里 */
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void inventoryTotemRescue(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof Player player) || player.level().isClientSide()) return;
        if (!tryConsumeTotem(player)) return;
        event.setCanceled(true);
        applyTotemRescue(player);
    }

    /** 冷却检查 + 在背包任意格子找一个图腾并消耗，成功返回 true */
    private static boolean tryConsumeTotem(Player player) {
        // 只有吃过不死胡萝卜的玩家才享受“背包任意位置触发”
        if (!PlayerCarrotData.hasAteCarrot(player, "ate_l2hostility_undying_carrot")) return false;
        long now = player.level().getGameTime();
        Long last = TOTEM_LAST_USE.get(player.getUUID());
        if (last != null && now - last < 20L) return false;

        var inventory = player.getInventory();
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            if (inventory.getItem(i).is(Items.TOTEM_OF_UNDYING)) {
                inventory.getItem(i).shrink(1);
                TOTEM_LAST_USE.put(player.getUUID(), now);
                return true;
            }
        }
        return false;
    }

    /** 图腾触发表现，与原版一致 */
    private static void applyTotemRescue(Player player) {
        player.setHealth(1.0F);
        player.removeAllEffects();
        player.addEffect(new net.minecraft.world.effect.MobEffectInstance(
                net.minecraft.world.effect.MobEffects.REGENERATION, 900, 1));
        player.addEffect(new net.minecraft.world.effect.MobEffectInstance(
                net.minecraft.world.effect.MobEffects.ABSORPTION, 100, 1));
        player.addEffect(new net.minecraft.world.effect.MobEffectInstance(
                net.minecraft.world.effect.MobEffects.FIRE_RESISTANCE, 800, 0));
        player.level().broadcastEntityEvent(player, (byte) 35);
    }
    // endregion
}
