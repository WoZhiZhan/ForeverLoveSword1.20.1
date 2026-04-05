package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.MultiLineLabel;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.ConfirmScreen;
import net.wzz.forever_love_sword.menu.VideoPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.IOException;

@Mixin(ConfirmScreen.class)
public abstract class MixinConfirmScreen {
    @Shadow private MultiLineLabel multilineMessage;

    @Shadow protected abstract int titleTop();

    @Shadow protected abstract int messageTop();

    private final ConfirmScreen instance = (ConfirmScreen) (Object) this;
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void render(GuiGraphics p_282382_, int p_281534_, int p_281859_, float p_283289_, CallbackInfo ci) throws IOException {
        ci.cancel();
        if (VideoPlayer.instance != null) VideoPlayer.instance.play();
        p_282382_.drawCenteredString(instance.font, instance.title, instance.width / 2, this.titleTop(), 16777215);
        this.multilineMessage.renderCentered(p_282382_, instance.width / 2, this.messageTop());
        for (Renderable renderable : instance.renderables) {
            renderable.render(p_282382_, p_281534_, p_281859_, p_281534_);
        }
    }
}
