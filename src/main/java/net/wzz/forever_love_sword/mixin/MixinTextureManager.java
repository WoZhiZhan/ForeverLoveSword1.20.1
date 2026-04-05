package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.ResourceLocation;
import net.wzz.forever_love_sword.item.ForeverLoveSwordItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = TextureManager.class, priority = Integer.MAX_VALUE)
public class MixinTextureManager {

    @Inject(method = {"bindForSetup"}, at = {@At("HEAD")}, cancellable = true)
    private void bindForSetup(ResourceLocation p_174785_, CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }

    @Inject(method = {"_bind"}, at = {@At("HEAD")}, cancellable = true)
    private void _bind(ResourceLocation p_174785_, CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }
}
