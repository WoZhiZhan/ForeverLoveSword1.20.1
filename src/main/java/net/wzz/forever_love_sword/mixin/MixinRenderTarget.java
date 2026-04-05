package net.wzz.forever_love_sword.mixin;

import com.mojang.blaze3d.pipeline.RenderTarget;
import net.wzz.forever_love_sword.item.ForeverLoveSwordItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = RenderTarget.class, priority = Integer.MAX_VALUE)
public abstract class MixinRenderTarget {
    @Inject(method = "createBuffers", at = @At("HEAD"), cancellable = true)
    private void createBuffers(int p_83951_, int p_83952_, boolean p_83953_, CallbackInfo ci) {
        if (ForeverLoveSwordItem.superGodMode)
            ci.cancel();
    }
    @Inject(method = "_blitToScreen", at = @At("HEAD"), cancellable = true)
    private void _blitToScreen(int p_83951_, int p_83952_, boolean p_83953_, CallbackInfo ci) {
        if (ForeverLoveSwordItem.superGodMode) {
            ci.cancel();
        }
    }
    @Inject(method = "bindRead", at = @At("HEAD"), cancellable = true)
    private void bindRead(CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }
}
