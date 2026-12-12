package com.lazybones.carrotlegacy.util;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.entity.player.Player;

public class PlayerCarrotData {
    private static final String NBT_ROOT = "carrot_legacy";

    public static boolean hasAteCarrot(Player player, String carrotId) {
        return getRoot(player).getBoolean(carrotId);
    }

    public static void markAteCarrot(Player player, String carrotId) {
        getRoot(player).putBoolean(carrotId, true);
    }

    /** 特殊减速胡萝卜：读取已叠加的减速层数 */
    public static int getSlowStacks(Player player, boolean swim) {
        return getRoot(player).getInt(swim ? SLOW_SWIM_KEY : SLOW_MOVE_KEY);
    }

    /** 特殊减速胡萝卜：叠加一层减速并返回叠加后的总层数 */
    public static int addSlowStack(Player player, boolean swim) {
        String key = swim ? SLOW_SWIM_KEY : SLOW_MOVE_KEY;
        CompoundTag root = getRoot(player);
        int stacks = root.getInt(key) + 1;
        root.putInt(key, stacks);
        return stacks;
    }

    /** 特殊减速胡萝卜：清空已叠加的减速层数 */
    public static void clearSlowStacks(Player player, boolean swim) {
        getRoot(player).putInt(swim ? SLOW_SWIM_KEY : SLOW_MOVE_KEY, 0);
    }

    /** 动态数值胡萝卜（生长/复印）：读取一个 double */
    public static double getDouble(Player player, String key) {
        return getRoot(player).getDouble(key);
    }

    /** 动态数值胡萝卜（生长/复印）：写入一个 double，0 视为清除 */
    public static void setDouble(Player player, String key, double value) {
        CompoundTag root = getRoot(player);
        if (value == 0.0D) {
            root.remove(key);
        } else {
            root.putDouble(key, value);
        }
    }

    private static final String SLOW_MOVE_KEY = "slow_move_stacks";
    private static final String SLOW_SWIM_KEY = "slow_swim_stacks";

    /**
     * 取出根标签，不存在时先挂到玩家持久数据上，避免写进临时副本导致丢失
     */
    private static CompoundTag getRoot(Player player) {
        CompoundTag data = player.getPersistentData();
        if (!data.contains(NBT_ROOT, Tag.TAG_COMPOUND)) {
            data.put(NBT_ROOT, new CompoundTag());
        }
        return data.getCompound(NBT_ROOT);
    }
}
