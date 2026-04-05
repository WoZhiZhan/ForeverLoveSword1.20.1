package net.wzz.forever_love_sword.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractSelectionList;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.AbstractContainerEventHandler;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.util.Mth;
import net.wzz.forever_love_sword.menu.VideoPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import javax.annotation.Nullable;
import java.io.IOException;

@Mixin(AbstractSelectionList.class)
public abstract class MixinAbstractSelectionList<E extends net.minecraft.client.gui.components.AbstractSelectionList.Entry<E>> extends AbstractContainerEventHandler implements Renderable, NarratableEntry {
    @Shadow @Nullable private E hovered;

    @Shadow public abstract boolean isMouseOver(double p_93479_, double p_93480_);

    @Shadow protected abstract int getScrollbarPosition();

    @Shadow public abstract int getRowLeft();

    @Shadow protected int y0;

    @Shadow public abstract double getScrollAmount();

    @Shadow protected abstract void enableScissor(GuiGraphics p_282811_);

    @Shadow private boolean renderHeader;

    @Shadow protected abstract void renderHeader(GuiGraphics p_282337_, int p_93444_, int p_93445_);

    @Shadow protected abstract void renderList(GuiGraphics p_282079_, int p_239229_, int p_239230_, float p_239231_);

    @Shadow private boolean renderTopAndBottom;
    @Shadow protected int x0;
    @Shadow protected int y1;
    @Shadow protected int x1;

    @Shadow public abstract int getMaxScroll();

    @Shadow protected abstract void renderDecorations(GuiGraphics p_281477_, int p_93459_, int p_93460_);

    @Shadow protected abstract int getMaxPosition();

    @Shadow protected int width;
    @Shadow protected int height;

    @Shadow @Nullable protected abstract E getEntryAtPosition(double p_93413_, double p_93414_);

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void render(GuiGraphics p_282708_, int p_283242_, int p_282891_, float p_283683_, CallbackInfo ci) throws IOException {
        ci.cancel();
        int i = this.getScrollbarPosition();
        int j = i + 6;
        this.hovered = this.isMouseOver(p_283242_, p_282891_) ? this.getEntryAtPosition((double)p_283242_, (double)p_282891_) : null;
        if (VideoPlayer.instance != null) VideoPlayer.instance.play();
        int l1 = this.getRowLeft();
        int l = this.y0 + 4 - (int)this.getScrollAmount();
        this.enableScissor(p_282708_);
        if (this.renderHeader) {
            this.renderHeader(p_282708_, l1, l);
        }
        this.renderList(p_282708_, p_283242_, p_282891_, p_283683_);
        p_282708_.disableScissor();
//        if (this.renderTopAndBottom) {
//            p_282708_.setColor(0.25F, 0.25F, 0.25F, 1.0F);
//            p_282708_.blit(Screen.BACKGROUND_LOCATION, this.x0, 0, 0.0F, 0.0F, this.width, this.y0, 32, 32);
//            p_282708_.blit(Screen.BACKGROUND_LOCATION, this.x0, this.y1, 0.0F, (float)this.y1, this.width, this.height - this.y1, 32, 32);
//            p_282708_.setColor(1.0F, 1.0F, 1.0F, 1.0F);
//            p_282708_.fillGradient(RenderType.guiOverlay(), this.x0, this.y0, this.x1, this.y0 + 4, -16777216, 0, 0);
//            p_282708_.fillGradient(RenderType.guiOverlay(), this.x0, this.y1 - 4, this.x1, this.y1, 0, -16777216, 0);
//        }
        int i2 = this.getMaxScroll();
        if (i2 > 0) {
            int j2 = (int)((float)((this.y1 - this.y0) * (this.y1 - this.y0)) / (float)this.getMaxPosition());
            j2 = Mth.clamp(j2, 32, this.y1 - this.y0 - 8);
            int k1 = (int)this.getScrollAmount() * (this.y1 - this.y0 - j2) / i2 + this.y0;
            if (k1 < this.y0) {
                k1 = this.y0;
            }
            p_282708_.fill(i, this.y0, j, this.y1, -16777216);
            p_282708_.fill(i, k1, j, k1 + j2, -8355712);
            p_282708_.fill(i, k1, j - 1, k1 + j2 - 1, -4144960);
        }
        this.renderDecorations(p_282708_, p_283242_, p_282891_);
        RenderSystem.disableBlend();
    }
}
