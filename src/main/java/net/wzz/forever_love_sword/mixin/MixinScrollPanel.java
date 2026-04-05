package net.wzz.forever_love_sword.mixin;

import com.mojang.blaze3d.vertex.Tesselator;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraftforge.client.gui.widget.ScrollPanel;
import net.wzz.forever_love_sword.menu.VideoPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ScrollPanel.class, remap = false)
public abstract class MixinScrollPanel {
    @Inject(method = "drawBackground", at = @At("HEAD"), cancellable = true)
    private void drawBackground(GuiGraphics guiGraphics, Tesselator tess, float partialTick, CallbackInfo ci) {
        ci.cancel();
        if (VideoPlayer.instance != null) VideoPlayer.instance.play();
    }
}
