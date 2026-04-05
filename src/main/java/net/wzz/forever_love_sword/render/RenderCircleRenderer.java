package net.wzz.forever_love_sword.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.wzz.forever_love_sword.entity.RenderCircleEntity;
import org.jetbrains.annotations.NotNull;

public class RenderCircleRenderer extends EntityRenderer<RenderCircleEntity> {
    private float radius = 2.0f;
    private boolean canRemove = false;

    public RenderCircleRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(@NotNull RenderCircleEntity entity, float entityYaw, float partialTicks, PoseStack matrixStack, @NotNull MultiBufferSource buffer, int light) {
        matrixStack.pushPose();
        VertexConsumer vertexConsumer2 = buffer.getBuffer(ForeverRenderType.THICK_LINES);
        RenderUtil.drawColorfulCircle(matrixStack, vertexConsumer2, 2, light);
        RenderUtil.drawColorfulCircle(matrixStack, vertexConsumer2, radius, light);
        if (!canRemove)
            radius += 0.5f;
        if (radius > 7) {
            canRemove = true;
            radius -= 0.5f;
        }
        if (radius < 2.0f) {
            canRemove = false;
        }
        super.render(entity, entityYaw, partialTicks, matrixStack, buffer, light);
        matrixStack.popPose();
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(RenderCircleEntity renderCircleEntity) {
        return new ResourceLocation("");
    }

}
