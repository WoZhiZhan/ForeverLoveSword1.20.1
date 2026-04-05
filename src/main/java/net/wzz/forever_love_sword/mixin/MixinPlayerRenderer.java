package net.wzz.forever_love_sword.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.wzz.forever_love_sword.item.DeathItem;
import net.wzz.forever_love_sword.item.ForeverLoveSwordItem;
import net.wzz.forever_love_sword.render.ForeverRenderType;
import net.wzz.forever_love_sword.render.RenderUtil;
import net.wzz.forever_love_sword.util.ForeverUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = PlayerRenderer.class, priority = Integer.MAX_VALUE)
public abstract class MixinPlayerRenderer  {
    private static float radius = 2.0f;
    private static boolean canRemove = false;

    @Inject(method = {"render*"}, at = {@At("HEAD")}, cancellable = true)
    private void render(AbstractClientPlayer abstractClientPlayer,float p_117789_, float p_117790_, PoseStack p_117791_, MultiBufferSource p_117792_, int p_117793_, CallbackInfo ci) {
//        if (ForeverUtils.isName(abstractClientPlayer)) {
//            VertexConsumer vertexConsumer2 = p_117792_.getBuffer(ForeverRenderType.THICK_LINES);
//            RenderUtil.drawColorfulCircle(p_117791_, vertexConsumer2, radius, p_117793_);
//            RenderUtil.drawColorfulCircle(p_117791_, vertexConsumer2, 2, p_117793_);
//            if (!canRemove)
//                radius += 0.5f;
//            if (radius > 7) {
//                canRemove = true;
//                radius -= 0.5f;
//            }
//            if (radius < 2.0f) {
//                canRemove = false;
//            }
//        }
        if (ForeverLoveSwordItem.isGodMode || DeathItem.isDead)
            ci.cancel();
    }

    @Inject(method = {"renderHand"}, at = {@At("HEAD")}, cancellable = true)
    private void renderHand(PoseStack p_117776_, MultiBufferSource p_117777_, int p_117778_, AbstractClientPlayer p_117779_, ModelPart p_117780_, ModelPart p_117781_, CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
        if (ForeverUtils.isName(p_117779_)) {
            VertexConsumer vertexConsumer2 = p_117777_.getBuffer(ForeverRenderType.THICK_LINES);
            RenderUtil.drawColorfulCircle(p_117776_, vertexConsumer2, 0.5f, p_117778_);
        }
    }

    @Inject(method = {"scale(Lnet/minecraft/client/player/AbstractClientPlayer;Lcom/mojang/blaze3d/vertex/PoseStack;F)V"}, at = {@At("HEAD")}, cancellable = true)
    private void scale(AbstractClientPlayer p_117798_, PoseStack p_117799_, float p_117800_, CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode)
            ci.cancel();
    }
}
