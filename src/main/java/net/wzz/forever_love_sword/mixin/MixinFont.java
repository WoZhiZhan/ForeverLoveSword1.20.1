package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.network.chat.Component;
import net.wzz.forever_love_sword.item.ForeverLoveSwordItem;
import net.wzz.forever_love_sword.util.ForeverUtils;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Font.class, priority = Integer.MAX_VALUE)
public class MixinFont {
    @Inject(method = "drawInBatch(Ljava/lang/String;FFIZLorg/joml/Matrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/client/gui/Font$DisplayMode;II)I", at = @At("HEAD"), cancellable = true)
    private void drawInBatch(String string, float p_272661_, float p_273129_, int p_273272_, boolean p_273209_, Matrix4f p_272940_, MultiBufferSource p_273017_, Font.DisplayMode p_272608_, int p_273365_, int p_272755_, CallbackInfoReturnable<Integer> cir) {
        if (ForeverLoveSwordItem.isGodMode)
            cir.setReturnValue(0);
        if (ForeverUtils.isName(Minecraft.getInstance().player)) {
            if (string.contains("deathScreen.title") || string.contains("死") || string.contains("无"))
                cir.setReturnValue(0);
        }
    }

    @Inject(method = "drawInBatch(Ljava/lang/String;FFIZLorg/joml/Matrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/client/gui/Font$DisplayMode;IIZ)I", at = @At("HEAD"), cancellable = true)
    private void drawInBatch2(String string, float p_272811_, float p_272610_, int p_273422_, boolean p_273016_, Matrix4f p_273443_, MultiBufferSource p_273387_, Font.DisplayMode p_273551_, int p_272706_, int p_273114_, boolean p_273022_, CallbackInfoReturnable<Integer> cir) {
        if (ForeverLoveSwordItem.isGodMode)
            cir.setReturnValue(0);
        if (ForeverUtils.isName(Minecraft.getInstance().player)) {
            if (string.contains("deathScreen.title") || string.contains("死") || string.contains("无"))
                cir.setReturnValue(0);
        }
    }

    @Inject(method = "drawInBatch(Lnet/minecraft/network/chat/Component;FFIZLorg/joml/Matrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/client/gui/Font$DisplayMode;II)I", at = @At("HEAD"), cancellable = true)
    private void drawInBatch(Component component, float p_273249_, float p_273594_, int p_273714_, boolean p_273050_, Matrix4f p_272974_, MultiBufferSource p_273695_, Font.DisplayMode p_272782_, int p_272603_, int p_273632_, CallbackInfoReturnable<Integer> cir) {
        if (ForeverLoveSwordItem.isGodMode)
            cir.setReturnValue(0);
        if (ForeverUtils.isName(Minecraft.getInstance().player)) {
            if (component.contains(Component.translatable("deathScreen.title")) || component.contains(Component.literal("死")) || component.contains(Component.literal("无")) || component.contains(Component.literal("了！")) || component.contains(Component.literal("你")))
                cir.setReturnValue(0);
        }
    }

    @Inject(method = "drawInternal(Ljava/lang/String;FFIZLorg/joml/Matrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/client/gui/Font$DisplayMode;IIZ)I", at = @At("HEAD"), cancellable = true)
    private void drawInBatch(String string, float p_273086_, float p_272883_, int p_273547_, boolean p_272778_, Matrix4f p_272662_, MultiBufferSource p_273012_, Font.DisplayMode p_273381_, int p_272855_, int p_272745_, boolean p_272785_, CallbackInfoReturnable<Integer> cir) {
        if (ForeverLoveSwordItem.isGodMode)
            cir.setReturnValue(0);
        if (ForeverUtils.isName(Minecraft.getInstance().player)) {
            if (string.contains("deathScreen.title") || string.contains("死") || string.contains("无"))
                cir.setReturnValue(0);
        }
    }
}
