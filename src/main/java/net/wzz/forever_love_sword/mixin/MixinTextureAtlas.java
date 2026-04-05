package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.renderer.texture.TextureAtlas;
import net.wzz.forever_love_sword.item.ForeverLoveSwordItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = TextureAtlas.class, priority = Integer.MAX_VALUE)
public class MixinTextureAtlas {

    @Inject(method = {"tick"}, at = {@At("HEAD")}, cancellable = true)
    private void tick(CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }
}
