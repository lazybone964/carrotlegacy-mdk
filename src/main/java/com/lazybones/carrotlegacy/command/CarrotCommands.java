package com.lazybones.carrotlegacy.command;

import com.lazybones.carrotlegacy.CarrotLegacy;
import com.lazybones.carrotlegacy.util.CarrotAttributeHelper;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Collection;
import java.util.List;

/**
 * 特殊减速胡萝卜的"后悔手段"：
 * <pre>
 * /carrotlegacy slow move clear [&lt;目标&gt;]   清除移动速度减速层数
 * /carrotlegacy slow swim clear [&lt;目标&gt;]   清除游泳速度减速层数
 * /carrotlegacy slow move query [&lt;目标&gt;]   查看当前移动减速层数
 * /carrotlegacy slow swim query [&lt;目标&gt;]   查看当前游泳减速层数
 * /carrotlegacy reload                      重新读取属性数值配置文件（需 OP 权限）
 * </pre>
 * 不带目标时只作用于自己（无需权限）；指定目标需要 OP 权限（等级2）。
 */
@Mod.EventBusSubscriber(modid = CarrotLegacy.MOD_ID)
public final class CarrotCommands {

    private CarrotCommands() {
    }

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(
                Commands.literal("carrotlegacy")
                        .then(Commands.literal("slow")
                                .then(slowBranch("move", false))
                                .then(slowBranch("swim", true)))
                        .then(Commands.literal("reload")
                                .requires(source -> source.hasPermission(2))
                                .executes(ctx -> reload(ctx.getSource()))));
    }

    private static LiteralArgumentBuilder<CommandSourceStack> slowBranch(String literal, boolean swim) {
        return Commands.literal(literal)
                .then(Commands.literal("clear")
                        // 只清除自己，无需权限
                        .executes(ctx -> clearSlow(ctx.getSource(), swim,
                                List.of(ctx.getSource().getPlayerOrException())))
                        // 指定目标（可多人），需要 OP
                        .then(Commands.argument("targets", EntityArgument.players())
                                .requires(source -> source.hasPermission(2))
                                .executes(ctx -> clearSlow(ctx.getSource(), swim,
                                        EntityArgument.getPlayers(ctx, "targets")))))
                .then(Commands.literal("query")
                        .executes(ctx -> querySlow(ctx.getSource(), swim,
                                ctx.getSource().getPlayerOrException()))
                        .then(Commands.argument("target", EntityArgument.player())
                                .requires(source -> source.hasPermission(2))
                                .executes(ctx -> querySlow(ctx.getSource(), swim,
                                        EntityArgument.getPlayer(ctx, "target")))));
    }

    private static int clearSlow(CommandSourceStack source, boolean swim, Collection<ServerPlayer> targets) {
        for (ServerPlayer target : targets) {
            CarrotAttributeHelper.clearSlowStacks(target, swim);
            source.sendSuccess(() -> Component.translatable(
                    swim ? "commands.carrotlegacy.clearslow.swim" : "commands.carrotlegacy.clearslow.move",
                    target.getDisplayName()), true);
        }
        return targets.size();
    }

    private static int querySlow(CommandSourceStack source, boolean swim, ServerPlayer target) {
        int stacks = CarrotAttributeHelper.getSlowStacks(target, swim);
        source.sendSuccess(() -> Component.translatable(
                swim ? "commands.carrotlegacy.query.swim" : "commands.carrotlegacy.query.move",
                target.getDisplayName(), stacks), false);
        return stacks;
    }

    /** 重新读取 config/carrotlegacy-bonuses.toml，并把新数值重新应用到所有在线玩家 */
    private static int reload(CommandSourceStack source) {
        CarrotAttributeHelper.reloadFromConfig();
        var players = source.getServer().getPlayerList().getPlayers();
        for (ServerPlayer player : players) {
            CarrotAttributeHelper.reloadAllCarrotBonuses(player);
        }
        source.sendSuccess(() -> Component.translatable("commands.carrotlegacy.reload", players.size()), true);
        return players.size();
    }
}
