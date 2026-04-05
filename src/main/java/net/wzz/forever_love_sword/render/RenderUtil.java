package net.wzz.forever_love_sword.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.texture.OverlayTexture;

public class RenderUtil {
    public static void drawColorfulCircle(PoseStack poseStack, VertexConsumer vertexConsumer, float radius, int packedLight) {
        int segments = 64;
        float alpha = 0.6F;
        long currentTime = System.currentTimeMillis();
        for (int i = 0; i < segments; i++) {
            double angle1 = 2 * Math.PI * i / segments;
            double angle2 = 2 * Math.PI * (i + 1) / segments;
            double x1 = Math.cos(angle1) * radius;
            double z1 = Math.sin(angle1) * radius;
            double x2 = Math.cos(angle2) * radius;
            double z2 = Math.sin(angle2) * radius;
            float[] color1 = getDynamicColor((float) angle1, currentTime);
            float[] color2 = getDynamicColor((float) angle2, currentTime);
            drawStar(poseStack, vertexConsumer, radius, color1, packedLight);
            vertex(poseStack, vertexConsumer, (float) x1, 0.1f, (float) z1, color1[0], color1[1], color1[2], alpha, packedLight);
            vertex(poseStack, vertexConsumer, (float) x2, 0.1f, (float) z2, color2[0], color2[1], color2[2], alpha, packedLight);
            vertex(poseStack, vertexConsumer, (float) x1, 0.1f, (float) z1, color1[0], color1[1], color1[2], alpha, packedLight);
            vertex(poseStack, vertexConsumer, (float) x2, 0.1f, (float) z2, color2[0], color2[1], color2[2], alpha, packedLight);
        }
    }

    private static void drawStar(PoseStack poseStack, VertexConsumer vertexConsumer, float innerRadius, float[] color, int packedLight) {
        int points = 10;
        float alpha = 0.8F;
        float outerRadius = innerRadius * 1.5F;
        for (int i = 0; i < points; i++) {
            double outerAngle1 = 2 * Math.PI * i / points - Math.PI / 2;
            double outerX1 = Math.cos(outerAngle1) * outerRadius;
            double outerZ1 = Math.sin(outerAngle1) * outerRadius;
            double innerAngle = outerAngle1 + Math.PI / points;
            double innerX = Math.cos(innerAngle) * innerRadius;
            double innerZ = Math.sin(innerAngle) * innerRadius;
            double outerAngle2 = 2 * Math.PI * (i + 1) / points - Math.PI / 2;
            double outerX2 = Math.cos(outerAngle2) * outerRadius;
            double outerZ2 = Math.sin(outerAngle2) * outerRadius;
            vertex(poseStack, vertexConsumer, (float) outerX1, 0.1f, (float) outerZ1, color[0], color[1], color[2], alpha, packedLight);
            vertex(poseStack, vertexConsumer, (float) innerX, 0.1f, (float) innerZ, color[0], color[1], color[2], alpha, packedLight);
            vertex(poseStack, vertexConsumer, (float) outerX2, 0.1f, (float) outerZ2, color[0], color[1], color[2], alpha, packedLight);
        }
    }

    private static float[] getDynamicColor(float angle, long currentTime) {
        float timeFactor = (currentTime % 1000) / 1000.0F;
        float hue = (angle / (2 * (float) Math.PI)) + timeFactor;
        hue = hue % 1.0F;
        int rgb = java.awt.Color.HSBtoRGB(hue, 1.0F, 1.0F);
        float red = ((rgb >> 16) & 0xFF) / 255.0F;
        float green = ((rgb >> 8) & 0xFF) / 255.0F;
        float blue = (rgb & 0xFF) / 255.0F;
        return new float[]{red, green, blue};
    }

    private static void vertex(PoseStack poseStack, VertexConsumer vertexConsumer, float x, float y, float z, float r, float g, float b, float a, int packedLight) {
        vertexConsumer.vertex(poseStack.last().pose(), x, y, z)
                .color(r, g, b, a)
                .uv(0, 0)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(packedLight)
                .normal(poseStack.last().normal(), 0, 0, 0)
                .endVertex();
    }
}
