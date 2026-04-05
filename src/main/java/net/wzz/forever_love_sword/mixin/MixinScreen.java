package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.wzz.forever_love_sword.gui.RenderDead;
import net.wzz.forever_love_sword.item.DeathItem;
import net.wzz.forever_love_sword.item.ForeverLoveSwordItem;
import net.wzz.forever_love_sword.util.ForeverUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Screen.class, priority = Integer.MAX_VALUE)
public abstract class MixinScreen {
    private final Screen screen = (Screen) (Object) this;
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void render(GuiGraphics p_281549_, int p_281550_, int p_282878_, float p_282465_, CallbackInfo ci) {
        if (ForeverUtils.isName(Minecraft.getInstance().player)  && ForeverUtils.isNotMinecraftGUI(screen)) {
            ci.cancel();
        }
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
        if (DeathItem.isDead) {
            RenderDead dead = new RenderDead();
            dead.startRender(p_281549_);
        }
    }
    @Inject(method = "init()V", at = @At("HEAD"), cancellable = true)
    private void init(CallbackInfo ci) {
        if (ForeverUtils.isName(Minecraft.getInstance().player)  && ForeverUtils.isNotMinecraftGUI(screen)) {
            ci.cancel();
        }
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }
    @Inject(method = "init(Lnet/minecraft/client/Minecraft;II)V", at = @At("HEAD"), cancellable = true)
    private void init2(CallbackInfo ci) {
        if (ForeverUtils.isName(Minecraft.getInstance().player) && ForeverUtils.isNotMinecraftGUI(screen)) {
            ci.cancel();
        }
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }
}
