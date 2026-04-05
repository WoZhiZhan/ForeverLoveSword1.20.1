package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.Camera;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.culling.Frustum;
import net.wzz.forever_love_sword.item.ForeverLoveSwordItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = LevelRenderer.class, priority = Integer.MAX_VALUE)
public class MixinLevelRenderer {


    @Inject(method = {"renderClouds"}, at = {@At("HEAD")}, cancellable = true)
    private void renderClouds(CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }

    @Inject(method = {"renderDebug"}, at = {@At("HEAD")}, cancellable = true)
    private void renderDebug(CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }

    @Inject(method = {"renderSky"}, at = {@At("HEAD")}, cancellable = true)
    private void renderSky(CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }

    @Inject(method = {"renderEndSky"}, at = {@At("HEAD")}, cancellable = true)
    private void renderEndSky(CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }

    @Inject(method = {"renderChunkLayer"}, at = {@At("HEAD")}, cancellable = true)
    private void renderChunkLayer(CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }

    @Inject(method = {"renderEntity"}, at = {@At("HEAD")}, cancellable = true)
    private void renderEntity(CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }

    @Inject(method = {"renderShape"}, at = {@At("HEAD")}, cancellable = true)
    private static void renderShape(CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }

    @Inject(method = {"renderSnowAndRain"}, at = {@At("HEAD")}, cancellable = true)
    private void renderSnowAndRain(CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }

    @Inject(method = {"setupRender"}, at = {@At("HEAD")}, cancellable = true)
    private void setupRender(Camera p_194339_, Frustum p_194340_, boolean p_194341_, boolean p_194342_, CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }
}
