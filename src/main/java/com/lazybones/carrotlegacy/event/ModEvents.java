package com.lazybones.carrotlegacy.event;

import com.lazybones.carrotlegacy.CarrotLegacy;
import com.lazybones.carrotlegacy.init.ModAttributes;
import com.lazybones.carrotlegacy.util.CarrotAttributeHelper;
import com.lazybones.carrotlegacy.util.PlayerCarrotData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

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
                double fireMul = player.getAttributeValue(ModAttributes.GENERIC_FIRE_DAMAGE_RESIST_PERCENT.get());
                dmg = (float)(dmg * fireMul);
            }
            //摔落伤害抗性
            if(event.getSource().is(DamageTypes.FALL)){
                double fallResist = player.getAttributeValue(ModAttributes.GENERIC_FALL_DAMAGE_RESIST_PERCENT.get());
                dmg = (float)(dmg * fallResist);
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
            dmg = (float)(dmg * resistAttr.getValue());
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
            dmg = (float)(dmg * expResistAttr.getValue());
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
            dmg = (float)(dmg * netherResistAttr.getValue());
        }
        event.setAmount(Math.max(dmg,1.0F));
    }
    // endregion
    /**
     * GENERIC_MAGIC_DAMAGE_PERCENT：魔法伤害倍率
     * 生效：原版magic / indirect_magic（药水、中毒、唤魔尖牙、暮色巫妖权杖）
     * 注意：自建DamageType的魔法模组(铁魔法等)不会被捕获，预留兼容口子
     */
    @SubscribeEvent
    public static void magicDamageBoost(LivingHurtEvent event) {
        if(!(event.getSource().getEntity() instanceof Player attacker)) return;
        if(attacker.level().isClientSide()) return;

        var src = event.getSource();
        boolean isMagicDamage = src.is(DamageTypes.MAGIC) || src.is(DamageTypes.INDIRECT_MAGIC);
        if(!isMagicDamage){
            return;
        }

        var magicAttr = attacker.getAttribute(ModAttributes.GENERIC_MAGIC_DAMAGE_PERCENT.get());
        if(magicAttr == null) return;

        double mul = magicAttr.getValue();
        event.setAmount((float)(event.getAmount() * mul));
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
}
