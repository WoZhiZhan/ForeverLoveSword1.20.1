package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.DirectJoinServerScreen;
import net.minecraft.network.chat.Component;
import net.wzz.forever_love_sword.menu.VideoPlayer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DirectJoinServerScreen.class)
public class MixinDirectJoinServerScreen {
    @Shadow @Final private static Component ENTER_IP_LABEL;
    @Shadow private EditBox ipEdit;
    private final DirectJoinServerScreen instance = (DirectJoinServerScreen) (Object) this;
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void render(GuiGraphics p_282464_, int p_95969_, int p_95970_, float p_95971_, CallbackInfo ci) {
        ci.cancel();
        if (VideoPlayer.instance != null) VideoPlayer.instance.play();
        p_282464_.drawCenteredString(instance.font, instance.title, instance.width / 2, 20, 16777215);
        p_282464_.drawString(instance.font, ENTER_IP_LABEL, instance.width / 2 - 100, 100, 10526880);
        this.ipEdit.render(p_282464_, p_95969_, p_95970_, p_95971_);
        for (Renderable renderable : instance.renderables) {
            renderable.render(p_282464_, p_95969_, p_95970_, p_95971_);
        }
    }
}
