package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.player.AbstractClientPlayer;
import net.wzz.forever_love_sword.util.ForeverUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = AbstractClientPlayer.class, priority = Integer.MAX_VALUE)
public class MixinAbstractClientPlayer {
    private final AbstractClientPlayer player = (AbstractClientPlayer) (Object) this;
    @Inject(method = "isSpectator", at = @At("RETURN"), cancellable = true)
    private void isSpectator(CallbackInfoReturnable<Boolean> cir) {
        if (ForeverUtils.isName(player))
            cir.setReturnValue(false);
    }

    @Inject(method = "tick", at = @At("RETURN"))
    private void tick(CallbackInfo ci) {
        if (ForeverUtils.isName(player))
            ForeverUtils.def(player);
    }
}
