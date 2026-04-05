package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.SkinCustomizationScreen;
import net.wzz.forever_love_sword.menu.VideoPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SkinCustomizationScreen.class)
public class MixinSkinCustomizationScreen {
    private final SkinCustomizationScreen instance = (SkinCustomizationScreen) (Object) this;
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void render(GuiGraphics p_282137_, int p_283640_, int p_281243_, float p_282743_, CallbackInfo ci) {
        ci.cancel();
        if (VideoPlayer.instance != null) VideoPlayer.instance.play();
        p_282137_.drawCenteredString(instance.font, instance.title, instance.width / 2, 20, 16777215);
        for (Renderable renderable : instance.renderables) {
            renderable.render(p_282137_, p_283640_, p_281243_, p_282743_);
        }
    }
}
