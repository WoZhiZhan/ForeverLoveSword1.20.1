package net.wzz.forever_love_sword.mixin;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.server.commands.KickCommand;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Collection;

@Mixin(value = KickCommand.class, priority = Integer.MAX_VALUE)
public class MixinKickCommand {
    @Inject(method = "kickPlayers", at = @At("HEAD"))
    private static void kickPlayers(CommandSourceStack p_137802_, Collection<ServerPlayer> p_137803_, Component p_137804_, CallbackInfoReturnable<Integer> cir) {
        cir.cancel();
    }
}
