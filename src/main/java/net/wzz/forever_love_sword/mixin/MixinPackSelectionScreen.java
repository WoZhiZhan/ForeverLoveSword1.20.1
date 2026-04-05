package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.packs.PackSelectionScreen;
import net.minecraft.client.gui.screens.packs.TransferableSelectionList;
import net.minecraft.network.chat.Component;
import net.wzz.forever_love_sword.menu.VideoPlayer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.IOException;

@Mixin(PackSelectionScreen.class)
public class MixinPackSelectionScreen {
    @Shadow private TransferableSelectionList availablePackList;
    @Shadow private TransferableSelectionList selectedPackList;
    @Shadow @Final private static Component DRAG_AND_DROP;
    private final PackSelectionScreen instance = (PackSelectionScreen) (Object) this;
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void render(GuiGraphics p_281318_, int p_99996_, int p_99997_, float p_99998_, CallbackInfo ci) throws IOException {
        ci.cancel();
        if (VideoPlayer.instance != null) VideoPlayer.instance.play();
        this.availablePackList.render(p_281318_, p_99996_, p_99997_, p_99998_);
        this.selectedPackList.render(p_281318_, p_99996_, p_99997_, p_99998_);
        p_281318_.drawCenteredString(instance.font, instance.title, instance.width / 2, 8, 16777215);
        p_281318_.drawCenteredString(instance.font, DRAG_AND_DROP, instance.width / 2, 20, 16777215);
        for (Renderable renderable : instance.renderables) {
            renderable.render(p_281318_, p_99996_, p_99997_, p_99998_);
        }
    }
}
