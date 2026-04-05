package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.wzz.forever_love_sword.gui.RenderDead;
import net.wzz.forever_love_sword.item.DeathItem;
import net.wzz.forever_love_sword.item.ForeverLoveSwordItem;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Gui.class, priority = Integer.MAX_VALUE)
public class MixinGui {
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void render(GuiGraphics p_282884_, float p_282611_, @NotNull CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
        if (DeathItem.isDead) {
            RenderDead dead = new RenderDead();
            dead.drawDead(p_282884_);
        }
    }

    @Inject(method = "drawBackdrop", at = @At("HEAD"), cancellable = true)
    private void drawBackdrop(GuiGraphics p_282548_, Font p_93041_, int p_93042_, int p_93043_, int p_93044_, CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
        if (DeathItem.isDead) {
            RenderDead dead = new RenderDead();
            dead.drawDead(p_282548_);
        }
    }

    @Inject(method = "renderCrosshair", at = @At("HEAD"), cancellable = true)
    private void renderCrosshair(GuiGraphics p_282828_, CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
        if (DeathItem.isDead) {
            RenderDead dead = new RenderDead();
            dead.drawDead(p_282828_);
        }
    }

    @Inject(method = "renderEffects", at = @At("HEAD"), cancellable = true)
    private void renderEffects(GuiGraphics p_282812_, CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
        if (DeathItem.isDead) {
            RenderDead dead = new RenderDead();
            dead.drawDead(p_282812_);
        }
    }

    @Inject(method = "renderPlayerHealth", at = @At("HEAD"), cancellable = true)
    private void renderPlayerHealth(GuiGraphics p_283143_, CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
        if (DeathItem.isDead) {
            RenderDead dead = new RenderDead();
            dead.drawDead(p_283143_);
        }
    }
}
