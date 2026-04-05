package net.wzz.forever_love_sword.mc;

import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.font.FontSet;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;

import java.awt.*;
import java.util.function.Function;

public class ForeverFont2 extends Font {
    public ForeverFont2(Function<ResourceLocation, FontSet> p_243253_, boolean p_243245_) {
        super(p_243253_, p_243245_);
    }

    public static ForeverFont2 getFont() {
//        FontManager fontManager = Minecraft.getInstance().fontManager;
//        Map<ResourceLocation, FontSet> fontSets = fontManager.fontSets;
//        Map<ResourceLocation, ResourceLocation> renames = fontManager.renames;
//        Function<ResourceLocation, FontSet> sets = location -> fontSets.getOrDefault(renames.getOrDefault(location, location), fontManager.missingFontSet);
        return new ForeverFont2(Minecraft.getInstance().font.fonts, false);
    }

    public int drawInBatch(@NotNull FormattedCharSequence formattedCharSequence, float x, float y, int rgb, boolean b1, @NotNull Matrix4f matrix4f, @NotNull MultiBufferSource multiBufferSource, @NotNull DisplayMode mode, int i, int i1) {
        StringBuilder stringBuilder = new StringBuilder();
        formattedCharSequence.accept((index, style, codePoint) -> {
            stringBuilder.appendCodePoint(codePoint);
            return true;
        });
        float hueLength = 0.6f;
        String text = ChatFormatting.stripFormatting(stringBuilder.toString());
        if (text != null) {
            float hueOffset = (float) net.minecraft.Util.getMillis() / 1000.0F;
            int textLength = text.length();
            float hueIncrement = hueLength / textLength;
            for (int index = 0; index < textLength; index++) {
                String s = String.valueOf(text.charAt(index));
                float hue = (hueOffset + hueIncrement * index) % 1.0F;
                float saturation = 1.0F;
                float value = 1.0F;
                int c = Mth.hsvToRgb(hue, saturation, value);
                int newRgb = rgb & 0xFF000000 | c;
                super.drawInBatch(s, x, (float) (y + Math.sin((float) Util.getMillis() / 500.0F + index / 5.0F) * 3.0F), newRgb, b1, matrix4f, multiBufferSource, mode, i, i1);
                super.drawInBatch(s, x, (float) (y + Math.sin((float) Util.getMillis() / 499.0F + index / 5.0F) * 3.0F), newRgb + c, b1, matrix4f, multiBufferSource, mode, i, i1);
                super.drawInBatch(s, x, (float) (y + Math.sin((float) Util.getMillis() / 501.0F + index / 5.0F) * 3.0F), -newRgb, b1, matrix4f, multiBufferSource, mode, i, i1);
                x += this.width(s);
            }
        }
        return (int) x;
    }


    public int drawInBatch(@NotNull String string, float x, float y, int rgb, boolean b, @NotNull Matrix4f matrix4f, @NotNull MultiBufferSource source, @NotNull DisplayMode mode, int i, int i1) {
        return this.drawInBatch(Component.literal(string).getVisualOrderText(), x, y, rgb, b, matrix4f, source, mode, i, i1);
    }

    public int drawInBatch(@NotNull Component component, float x, float y, int rgb, boolean b, @NotNull Matrix4f matrix4f, @NotNull MultiBufferSource source, @NotNull DisplayMode mode, int i, int i1) {
        return this.drawInBatch(component.getVisualOrderText(), x, y, rgb, b, matrix4f, source, mode, i, i1);
    }
    public static long milliTime() {
        return System.nanoTime() / 1000000L;
    }
    public static int getColor(float index) {
        return (Color.HSBtoRGB((float) milliTime() / 700.0F % 1.0F, 0.8f, 0.8f));
    }
}