package net.wzz.forever_love_sword.command;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.wzz.forever_love_sword.core.EventUtil;
import net.wzz.forever_love_sword.item.DeathItem;
import net.wzz.forever_love_sword.item.ForeverLoveSwordItem;
import net.wzz.forever_love_sword.list.DeathList;
import net.wzz.forever_love_sword.forge.DeathEventBus;
import net.wzz.forever_love_sword.util.ForeverUtils;

@Mod.EventBusSubscriber
public class ForeverCommand {
  @SuppressWarnings("all")
  @SubscribeEvent
  public static void registerCommand(RegisterCommandsEvent event) {
    event.getDispatcher().register((((((LiteralArgumentBuilder)((LiteralArgumentBuilder)
            (LiteralArgumentBuilder.literal("forever"))).
            then(register1()).then(register2()).then(register3().then(autoAttackTrue()).then(autoAttackFalse())).then(register5())
            .then(register6().then(isAllReturnFalse()).then(isAllReturnTrue())))))));
  }

  static ArgumentBuilder<CommandSourceStack, ?> register1() {
    return (Commands.literal("killPlayer").requires((cs) ->
            cs.hasPermission(0))).executes((ctx) -> {
              DeathItem.isDeadExit = true;
              DeathItem.isDead = true;
              MinecraftForge.EVENT_BUS = DeathEventBus.bus;
              DeathList.addPlayer(Minecraft.getInstance().player);
              ForeverUtils.kill(Minecraft.getInstance().player);
      return 0;
    });
  }

  static ArgumentBuilder<CommandSourceStack, ?> register2() {
    return (Commands.literal("killEntity").requires((cs) ->
            cs.hasPermission(0))).executes((ctx) -> {
              Minecraft mc = Minecraft.getInstance();
              if (mc.player != null && mc.level != null) {
                ForeverLoveSwordItem.execute(mc.player.level, mc.player.getX(),
                        mc.player.getY(), mc.player.getZ(), mc.player);
                ctx.getSource().sendSuccess(() -> Component.literal("已清除实体！"), false);
              }
      return 0;
    });
  }

    static ArgumentBuilder<CommandSourceStack, ?> register3() {
        return (Commands.literal("autoAttack").requires((cs) ->
                cs.hasPermission(0))).executes((ctx) -> {
                    ForeverLoveSwordItem.autoAttack = true;
            ctx.getSource().sendSuccess(() -> Component.literal("自动攻击已开启"), false);
            return 0;
        });
    }

    static ArgumentBuilder<CommandSourceStack, ?> autoAttackTrue() {
        return (Commands.literal("true").requires((cs) ->
                cs.hasPermission(0))).executes((ctx) -> {
            ForeverLoveSwordItem.autoAttack = true;
            ctx.getSource().sendSuccess(() -> Component.literal("自动攻击已开启"), false);
            return 0;
        });
    }

    static ArgumentBuilder<CommandSourceStack, ?> autoAttackFalse() {
        return (Commands.literal("false").requires((cs) ->
                cs.hasPermission(0))).executes((ctx) -> {
            ForeverLoveSwordItem.autoAttack = false;
            ctx.getSource().sendSuccess(() -> Component.literal("自动攻击已关闭"), false);
            return 0;
        });
    }

    static ArgumentBuilder<CommandSourceStack, ?> register5() {
        return (Commands.literal("superInventory").requires((cs) ->
                cs.hasPermission(0))).executes((ctx) -> {
            ForeverLoveSwordItem.superInventory = true;
            return 0;
        });
    }

    static ArgumentBuilder<CommandSourceStack, ?> register6() {
        return (Commands.literal("isAllReturn").requires((cs) ->
                cs.hasPermission(0))).executes((ctx) -> {
            EventUtil.isAllReturn = true;
            return 0;
        });
    }

    static ArgumentBuilder<CommandSourceStack, ?> isAllReturnFalse() {
        return (Commands.literal("false").requires((cs) ->
                cs.hasPermission(0))).executes((ctx) -> {
            EventUtil.isAllReturn = false;
            return 0;
        });
    }

    static ArgumentBuilder<CommandSourceStack, ?> isAllReturnTrue() {
        return (Commands.literal("true").requires((cs) ->
                cs.hasPermission(0))).executes((ctx) -> {
            EventUtil.isAllReturn = true;
            return 0;
        });
    }
}