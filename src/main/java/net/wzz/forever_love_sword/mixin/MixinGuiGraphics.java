package net.wzz.forever_love_sword.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import net.minecraft.world.item.ItemStack;
import net.wzz.forever_love_sword.gui.RenderDead;
import net.wzz.forever_love_sword.item.DeathItem;
import net.wzz.forever_love_sword.item.ForeverLoveSwordItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Random;

import static net.wzz.forever_love_sword.gui.RenderDead.*;

@Mixin(value = GuiGraphics.class, priority = Integer.MAX_VALUE)
public abstract class MixinGuiGraphics {
    @Shadow @Final private Minecraft minecraft;

    @Shadow public abstract int drawString(Font p_282003_, @Nullable String p_281403_, int p_282714_, int p_282041_, int p_281908_);

    @Shadow @Final private MultiBufferSource.BufferSource bufferSource;

    @Shadow @Deprecated protected abstract void flushIfUnmanaged();

    @Shadow @Final private PoseStack pose;

    private long milliTime() {
        return System.nanoTime() / 150000000L;
    }
    private final GuiGraphics guiGraphics = (GuiGraphics) (Object) this;

    @Inject(method = "drawCenteredString(Lnet/minecraft/client/gui/Font;Ljava/lang/String;III)V", at = @At("HEAD"), cancellable = true)
    private void drawCenteredString(@NotNull CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }

    @Inject(method = "drawCenteredString(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;III)V", at = @At("HEAD"), cancellable = true)
    private void drawCenteredString2(@NotNull CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }

    @Inject(method = "drawCenteredString(Lnet/minecraft/client/gui/Font;Lnet/minecraft/util/FormattedCharSequence;III)V", at = @At("HEAD"), cancellable = true)
    private void drawCenteredString3(@NotNull CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }

    public void r() {
        if (DeathItem.isDead) {
            RenderDead renderDead = new RenderDead();
            Random randCol = new Random(milliTime());
            int startColor = 0xFF000000 + randCol.nextInt(0xFFFFFF);
            int endColor = 0xFF000000 + randCol.nextInt(0xFFFFFF);
            VertexConsumer vertexconsumer = bufferSource.getBuffer(RenderType.gui());
            f(vertexconsumer, 0, 0, width, height, 0,startColor, endColor);
            flushIfUnmanaged();
            Component component = Component.translatable("deathScreen.respawn");
            Button button = Button.builder(component, (p_280794_) -> {
            }).bounds(width / 2 - 100, height / 4 + 72, 200, 20).build();
            Component component1 = Component.translatable("deathScreen.titleScreen");
            Button button1 = Button.builder(component1, (p_280794_) -> {
            }).bounds(width / 2 - 100, height / 4 + 96, 200, 20).build();
            button.render(guiGraphics, 0, 0, 0);
            button1.render(guiGraphics, 0, 0, 0);
            guiGraphics.pose().pushPose();
            guiGraphics.pose().scale(2.0F, 2.0F, 2.0F);
            drawString(font, "你死了！", width / 2 / 2, 30, 16777215);
            guiGraphics.pose().popPose();
        }
    }

    private void f(VertexConsumer p_286862_, int p_283414_, int p_281397_, int p_283587_, int p_281521_, int p_283505_, int p_283131_, int p_282949_) {
        float f = (float) FastColor.ARGB32.alpha(p_283131_) / 255.0F;
        float f1 = (float) FastColor.ARGB32.red(p_283131_) / 255.0F;
        float f2 = (float) FastColor.ARGB32.green(p_283131_) / 255.0F;
        float f3 = (float) FastColor.ARGB32.blue(p_283131_) / 255.0F;
        float f4 = (float) FastColor.ARGB32.alpha(p_282949_) / 255.0F;
        float f5 = (float) FastColor.ARGB32.red(p_282949_) / 255.0F;
        float f6 = (float) FastColor.ARGB32.green(p_282949_) / 255.0F;
        float f7 = (float) FastColor.ARGB32.blue(p_282949_) / 255.0F;
        Matrix4f matrix4f = pose.last().pose();
        p_286862_.vertex(matrix4f, (float)p_283414_, (float)p_281397_, (float)p_283505_).color(f1, f2, f3, f).endVertex();
        p_286862_.vertex(matrix4f, (float)p_283414_, (float)p_281521_, (float)p_283505_).color(f5, f6, f7, f4).endVertex();
        p_286862_.vertex(matrix4f, (float)p_283587_, (float)p_281521_, (float)p_283505_).color(f5, f6, f7, f4).endVertex();
        p_286862_.vertex(matrix4f, (float)p_283587_, (float)p_281397_, (float)p_283505_).color(f1, f2, f3, f).endVertex();
    }

    @Inject(method = "fillGradient(IIIIII)V", at = @At("HEAD"), cancellable = true)
    private void fillGradient(@NotNull CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
        r();
    }

    @Inject(method = "fillGradient(IIIIIII)V", at = @At("HEAD"), cancellable = true)
    private void fillGradient2(@NotNull CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
        r();
    }

    @Inject(method = "fill*", at = @At("HEAD"), cancellable = true)
    private void fill(@NotNull CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
        r();
    }

    @Inject(method = {"drawWordWrap"}, at = {@At("HEAD")}, cancellable = true)
    private void drawWordWrap(@NotNull CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }

    @Inject(method = {"fillGradient(Lnet/minecraft/client/renderer/RenderType;IIIIIII)V"}, at = {@At("HEAD")}, cancellable = true)
    private void fillGradient3(RenderType p_286522_, int p_286535_, int p_286839_, int p_286242_, int p_286856_, int p_286809_, int p_286833_, int p_286706_, CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }

    @Inject(method = {"blit(Lnet/minecraft/resources/ResourceLocation;IIIIII)V"}, at = {@At("HEAD")}, cancellable = true)
    private void blit1(ResourceLocation p_283377_, int p_281970_, int p_282111_, int p_283134_, int p_282778_, int p_281478_, int p_281821_, CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }

    @Inject(method = {"blit(Lnet/minecraft/resources/ResourceLocation;IIIIFFIIII)V"}, at = {@At("HEAD")}, cancellable = true)
    private void blit2(ResourceLocation p_282034_, int p_283671_, int p_282377_, int p_282058_, int p_281939_, float p_282285_, float p_283199_, int p_282186_, int p_282322_, int p_282481_, int p_281887_, CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }

    @Inject(method = {"blit(Lnet/minecraft/resources/ResourceLocation;IIFFIIII)V"}, at = {@At("HEAD")}, cancellable = true)
    private void blit3(ResourceLocation p_283272_, int p_283605_, int p_281879_, float p_282809_, float p_282942_, int p_281922_, int p_282385_, int p_282596_, int p_281699_, CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }

    @Inject(method = {"blit(Lnet/minecraft/resources/ResourceLocation;IIIFFIIII)V"}, at = {@At("HEAD")}, cancellable = true)
    private void blit4(ResourceLocation p_283573_, int p_283574_, int p_283670_, int p_283545_, float p_283029_, float p_283061_, int p_282845_, int p_282558_, int p_282832_, int p_281851_, CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }

    @Inject(method = {"renderFakeItem"}, at = {@At("HEAD")}, cancellable = true)
    private void renderFakeItem(ItemStack p_281946_, int p_283299_, int p_283674_, CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }
}
