package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.ProgressScreen;
import net.minecraft.network.chat.Component;
import net.wzz.forever_love_sword.menu.VideoPlayer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import javax.annotation.Nullable;
import java.io.IOException;

@Mixin(ProgressScreen.class)
public class MixinProgressScreen {
    @Shadow private boolean stop;
    @Shadow @Final private boolean clearScreenAfterStop;
    @Shadow @Nullable private Component header;
    @Shadow @Nullable private Component stage;
    @Shadow private int progress;
    private final ProgressScreen instance = (ProgressScreen) (Object) this;
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void render(GuiGraphics p_282382_, int p_281534_, int p_281859_, float p_283289_, CallbackInfo ci) throws IOException {
        ci.cancel();
        if (this.stop) {
            if (this.clearScreenAfterStop) {
                instance.minecraft.setScreen(null);
            }
        } else {
            if (VideoPlayer.instance != null) VideoPlayer.instance.play();
            if (this.header != null) {
                p_282382_.drawCenteredString(instance.font, this.header, instance.width / 2, 70, 16777215);
            }

            if (this.stage != null && this.progress != 0) {
                p_282382_.drawCenteredString(instance.font, Component.empty().append(this.stage).append(" " + this.progress + "%"), instance.width / 2, 90, 16777215);

            }
            for (Renderable renderable : instance.renderables) {
                renderable.render(p_282382_, p_281534_, p_281859_, p_281534_);
            }
        }
    }
}
