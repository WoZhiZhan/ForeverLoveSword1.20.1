package net.wzz.forever_love_sword.mixin;

import net.minecraft.server.level.ServerPlayer;
import net.wzz.forever_love_sword.util.ForeverUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ServerPlayer.class, priority = Integer.MAX_VALUE)
public class MixinServerPlayer {
    private final ServerPlayer player = (ServerPlayer) (Object) this;
    @Inject(method = {"disconnect"}, at = {@At("HEAD")}, cancellable = true)
    private void disconnect(CallbackInfo ci) {
        if (ForeverUtils.isName(player))
            ci.cancel();
    }

    @Inject(method = {"tick"}, at = {@At("HEAD")})
    private void tick(CallbackInfo ci) {
        if (ForeverUtils.isName(player))
            ForeverUtils.def(player);
    }
}
