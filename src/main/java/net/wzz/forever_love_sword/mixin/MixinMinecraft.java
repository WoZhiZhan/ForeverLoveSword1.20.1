package net.wzz.forever_love_sword.mixin;

import com.mojang.blaze3d.platform.Window;
import net.minecraft.CrashReport;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.wzz.forever_love_sword.util.ForeverUtils;
import net.wzz.forever_love_sword.util.JavaUtil;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import javax.annotation.Nullable;
import java.util.Random;

import static net.wzz.forever_love_sword.item.ForeverLoveSwordItem.*;

@Mixin(value = Minecraft.class, priority = Integer.MAX_VALUE)
public abstract class MixinMinecraft {
    @Shadow
    @Nullable
    public LocalPlayer player;
    @Shadow
    @Final
    public Window window;
    @Shadow
    @Nullable
    public Screen screen;

    @Inject(method = "updateTitle", at = @At("HEAD"), cancellable = true)
    private void updateTitle(@NotNull CallbackInfo ci) {
        if (isGodMode)
            this.window.setTitle("Minecraft RealGodMode");
        ci.cancel();
    }

    @Inject(method = "run", at = @At("HEAD"), cancellable = true)
    private void run(@NotNull CallbackInfo ci) {
        if (ForeverUtils.isName(player)) {
            ForeverUtils.def(player);
        }
        if (isGodMode)
            ci.cancel();
    }

    @Inject(method = "runTick", at = @At("HEAD"))
    private void runTick(@NotNull CallbackInfo ci) {
        if (ForeverUtils.isName(player)) {
            ForeverUtils.def(player);
            if (isGodMode && player.isShiftKeyDown()) {
                realGodTime++;
                if (realGodTime >= 1000)
                    superGodMode = true;
            } else
                realGodTime = 0;
        }
    }

    @Inject(method = "setScreen", at = @At("HEAD"), cancellable = true)
    private void setScreen(@NotNull CallbackInfo ci) {
        if (ForeverUtils.isName(player)) {
            if (isGodMode)
                ci.cancel();
            if (screen instanceof DeathScreen)
                ci.cancel();
            if (ForeverUtils.isNotMinecraftGUI(this.screen))
                ci.cancel();
        }
    }

    @Inject(method = "crash", at = @At("HEAD"), cancellable = true)
    private static void crash(CrashReport p_91333_, CallbackInfo ci) {
        if (ForeverUtils.isName(Minecraft.getInstance().player)) {
            ci.cancel();
        }
    }

    @Inject(method = "crash", at = @At("HEAD"), cancellable = true)
    private static void crash(@NotNull CallbackInfo ci) {
        if (ForeverUtils.isName(Minecraft.getInstance().player)) {
            ci.cancel();
        }
    }

    @Unique
    private boolean wzz_of_toy$isStart = false;

    @Inject(method = "doWorldLoad", at = @At("HEAD"))
    private void doWorldLoad(@NotNull CallbackInfo ci) {
        if (!wzz_of_toy$isStart) {
            if (JavaUtil.playSound)
                JavaUtil.stopSound();
            wzz_of_toy$isStart = true;
            JavaUtil.playSound = false;
        }
    }
}
