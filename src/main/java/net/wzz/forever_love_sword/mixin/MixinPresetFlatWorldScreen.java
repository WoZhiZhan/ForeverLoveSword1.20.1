package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.PresetFlatWorldScreen;
import net.minecraft.network.chat.Component;
import net.wzz.forever_love_sword.menu.VideoPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.IOException;

@Mixin(PresetFlatWorldScreen.class)
public class MixinPresetFlatWorldScreen {
    @Shadow private PresetFlatWorldScreen.PresetsList list;
    @Shadow private Component shareText;
    @Shadow private Component listText;
    @Shadow
    EditBox export;
    private final PresetFlatWorldScreen instance = (PresetFlatWorldScreen) (Object) this;
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void render(GuiGraphics p_282713_, int p_281914_, int p_283700_, float p_283598_, CallbackInfo ci) throws IOException {
        ci.cancel();
        if (VideoPlayer.instance != null) VideoPlayer.instance.play();
        this.list.render(p_282713_, p_281914_, p_283700_, p_283598_);
        p_282713_.pose().pushPose();
        p_282713_.pose().translate(0.0F, 0.0F, 400.0F);
        p_282713_.drawCenteredString(instance.font, instance.title, instance.width / 2, 8, 16777215);
        p_282713_.drawString(instance.font, this.shareText, 50, 30, 10526880);
        p_282713_.drawString(instance.font, this.listText, 50, 70, 10526880);
        p_282713_.pose().popPose();
        this.export.render(p_282713_, p_281914_, p_283700_, p_283598_);
        for (Renderable renderable : instance.renderables) {
            renderable.render(p_282713_, p_281914_, p_283700_, p_283598_);
        }
    }
}
