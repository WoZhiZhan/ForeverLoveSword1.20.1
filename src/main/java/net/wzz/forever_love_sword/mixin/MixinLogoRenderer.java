package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.LogoRenderer;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LogoRenderer.class)
public class MixinLogoRenderer {
    @Unique
    private static final ResourceLocation wzz_of_toy$MINECRAFT = new ResourceLocation("forever_love_sword:textures/minecraft.png");
    @Unique
    private static final ResourceLocation wzz_of_toy$EDITION = new ResourceLocation("forever_love_sword:textures/edition.png");
    @Shadow @Final private boolean keepLogoThroughFade;

    @Inject(method = "renderLogo(Lnet/minecraft/client/gui/GuiGraphics;IFI)V", at = @At("HEAD"), cancellable = true)
    private void renderLogo(GuiGraphics p_281856_, int p_281512_, float p_281290_, int p_282296_, CallbackInfo ci) {
        ci.cancel();
        p_281856_.setColor(1.0F, 1.0F, 1.0F, this.keepLogoThroughFade ? 1.0F : p_281290_);
        int $$4 = p_281512_ / 2 - 128;
        p_281856_.blit(wzz_of_toy$MINECRAFT, $$4, p_282296_, 0.0F, 0.0F, 256, 44, 256, 64);
        int $$5 = p_281512_ / 2 - 64;
        int $$6 = p_282296_ + 44 - 7;
        p_281856_.blit(wzz_of_toy$EDITION, $$5, $$6, 0.0F, 0.0F, 128, 14, 128, 16);
        p_281856_.setColor(1.0F, 1.0F, 1.0F, 1.0F);
    }
}
