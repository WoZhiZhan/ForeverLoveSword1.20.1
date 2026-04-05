package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.worldselection.EditWorldScreen;
import net.minecraft.network.chat.Component;
import net.wzz.forever_love_sword.menu.VideoPlayer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.IOException;

@Mixin(EditWorldScreen.class)
public class MixinEditWorldScreen {
    @Shadow @Final private static Component NAME_LABEL;
    @Shadow private EditBox nameEdit;
    private final EditWorldScreen instance = (EditWorldScreen) (Object) this;
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void render(GuiGraphics p_282382_, int p_281534_, int p_281859_, float p_283289_, CallbackInfo ci) throws IOException {
        ci.cancel();
        if (VideoPlayer.instance != null) VideoPlayer.instance.play();
        p_282382_.drawCenteredString(instance.font, instance.title, instance.width / 2, 15, 16777215);
        p_282382_.drawString(instance.font, NAME_LABEL, instance.width / 2 - 100, 24, 10526880);
        this.nameEdit.render(p_282382_, p_281534_, p_281859_, p_283289_);
        for (Renderable renderable : instance.renderables) {
            renderable.render(p_282382_, p_281534_, p_281859_, p_281534_);
        }
    }
}
