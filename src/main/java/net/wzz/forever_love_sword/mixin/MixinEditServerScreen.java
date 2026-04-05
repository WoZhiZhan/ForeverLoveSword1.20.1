package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.EditServerScreen;
import net.minecraft.network.chat.Component;
import net.wzz.forever_love_sword.menu.VideoPlayer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EditServerScreen.class)
public class MixinEditServerScreen {
    @Shadow @Final private static Component NAME_LABEL;
    @Shadow @Final private static Component IP_LABEL;
    @Shadow private EditBox nameEdit;
    @Shadow private EditBox ipEdit;
    private final EditServerScreen instance = (EditServerScreen) (Object) this;
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void render(GuiGraphics p_282351_, int p_96022_, int p_96023_, float p_96024_, CallbackInfo ci) {
        ci.cancel();
        if (VideoPlayer.instance != null) VideoPlayer.instance.play();
        p_282351_.drawCenteredString(instance.font, instance.title, instance.width / 2, 17, 16777215);
        p_282351_.drawString(instance.font, NAME_LABEL, instance.width / 2 - 100, 53, 10526880);
        p_282351_.drawString(instance.font, IP_LABEL, instance.width / 2 - 100, 94, 10526880);
        this.nameEdit.render(p_282351_, p_96022_, p_96023_, p_96024_);
        this.ipEdit.render(p_282351_, p_96022_, p_96023_, p_96024_);
        for (Renderable renderable : instance.renderables) {
            renderable.render(p_282351_, p_96022_, p_96023_, p_96024_);
        }
    }
}
