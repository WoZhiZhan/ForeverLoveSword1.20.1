package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.renderer.texture.AbstractTexture;
import net.wzz.forever_love_sword.item.ForeverLoveSwordItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = AbstractTexture.class, priority = Integer.MAX_VALUE)
public abstract class MixinAbstractTexture {
    @Inject(method = {"bind"}, at = {@At("HEAD")}, cancellable = true)
    private void bind(CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }
}
