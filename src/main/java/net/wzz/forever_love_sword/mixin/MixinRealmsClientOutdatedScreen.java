package net.wzz.forever_love_sword.mixin;

import com.mojang.realmsclient.gui.screens.RealmsClientOutdatedScreen;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.network.chat.Component;
import net.wzz.forever_love_sword.menu.VideoPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static net.minecraft.realms.RealmsScreen.row;

@Mixin(RealmsClientOutdatedScreen.class)
public abstract class MixinRealmsClientOutdatedScreen {
    @Shadow protected abstract net.minecraft.network.chat.Component[] getMessages();

    private final RealmsClientOutdatedScreen instance = (RealmsClientOutdatedScreen) (Object) this;
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void render(GuiGraphics p_282137_, int p_283640_, int p_281243_, float p_282743_, CallbackInfo ci) {
        ci.cancel();
        if (VideoPlayer.instance != null) VideoPlayer.instance.play();
        p_282137_.drawCenteredString(instance.font, instance.title, instance.width / 2, row(3), 16711680);
        Component[] $$4 = this.getMessages();
        for(int $$5 = 0; $$5 < $$4.length; ++$$5) {
            p_282137_.drawCenteredString(instance.font, $$4[$$5], instance.width / 2, row(5) + $$5 * 12, 16777215);
        }
        for (Renderable renderable : instance.renderables) {
            renderable.render(p_282137_, p_283640_, p_281243_, p_282743_);
        }
    }
}
