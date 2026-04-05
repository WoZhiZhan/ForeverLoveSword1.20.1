package net.wzz.forever_love_sword.mixin;

import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import net.wzz.forever_love_sword.item.ForeverLoveSwordItem;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Random;

@Mixin(value = Window.class, priority = Integer.MAX_VALUE)
public abstract class MixinWindow {
    @Shadow @Final private long window;

    @Inject(method = "setTitle", at = @At("HEAD"))
    private void setTitle(String s, CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level != null && mc.player != null) {
            GLFW.glfwSetWindowTitle(window, "Minecraft " + " 当前生命值：" + mc.player.getHealth());
        } else if (!ForeverLoveSwordItem.superGodMode){
            GLFW.glfwSetWindowTitle(window,"Minecraft " + new Random().nextInt());
        }
    }
}
