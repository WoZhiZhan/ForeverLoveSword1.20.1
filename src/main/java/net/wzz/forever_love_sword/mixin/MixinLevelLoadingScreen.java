package net.wzz.forever_love_sword.mixin;

import net.minecraft.Util;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.server.level.progress.StoringChunkProgressListener;
import net.wzz.forever_love_sword.menu.VideoPlayer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.IOException;
import java.util.Objects;

@Mixin(LevelLoadingScreen.class)
public abstract class MixinLevelLoadingScreen {
    @Shadow
    public static void renderChunks(GuiGraphics p_283467_, StoringChunkProgressListener p_96151_, int p_96152_, int p_96153_, int p_96154_, int p_96155_) {
    }

    @Shadow private long lastNarration;
    @Shadow @Final private StoringChunkProgressListener progressListener;

    @Shadow protected abstract String getFormattedProgress();

    private final LevelLoadingScreen instance = (LevelLoadingScreen) (Object) this;
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void render(GuiGraphics p_283534_, int p_96146_, int p_96147_, float p_96148_, CallbackInfo ci) throws IOException {
        ci.cancel();
        if (VideoPlayer.instance != null) VideoPlayer.instance.play();
        long $$4 = Util.getMillis();
        if ($$4 - this.lastNarration > 2000L) {
            this.lastNarration = $$4;
            instance.triggerImmediateNarration(true);
        }
        int $$5 = instance.width / 2;
        int $$6 = instance.height / 2;
        renderChunks(p_283534_, this.progressListener, $$5, $$6 + 30, 2, 0);
        Font var10001 = instance.font;
        String var10002 = this.getFormattedProgress();
        Objects.requireNonNull(instance.font);
        p_283534_.drawCenteredString(var10001, var10002, $$5, $$6 - 9 / 2 - 30, 16777215);
    }
}
