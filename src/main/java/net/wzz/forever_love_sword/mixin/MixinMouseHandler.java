package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.wzz.forever_love_sword.gui.ForeverScreen;
import net.wzz.forever_love_sword.item.ForeverLoveSwordItem;
import net.wzz.forever_love_sword.util.ForeverUtils;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = MouseHandler.class, priority = Integer.MAX_VALUE)
public class MixinMouseHandler {
    @Inject(method = "grabMouse", at = @At("HEAD"), cancellable = true)
    private void grabMouse(@NotNull CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.screen instanceof ForeverScreen)
            ci.cancel();
    }

    @Inject(method = "releaseMouse", at = @At("HEAD"), cancellable = true)
    private void releaseMouse(@NotNull CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
        if (ForeverUtils.isName(mc.player))
            if (ForeverUtils.isNotMinecraftGUI(mc.screen))
                ci.cancel();
    }
}
