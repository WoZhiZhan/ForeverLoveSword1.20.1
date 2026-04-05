package net.wzz.forever_love_sword.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.wzz.forever_love_sword.mc.ForeverFont;

import java.util.Random;

public class RenderDead {
    public static int width = 0;
    public static int height = 0;
    public static Font font = null;

    public RenderDead() {
        Minecraft mc = Minecraft.getInstance();
        font = mc.font;
        width = mc.getWindow().getGuiScaledWidth();
        height = mc.getWindow().getGuiScaledHeight();
    }

    public void startRender(Minecraft mc) {
        GuiGraphics guigraphics = new GuiGraphics(mc, mc.renderBuffers.bufferSource());
        drawDead(guigraphics);
    }

    public void startRender(GuiGraphics guiGraphics) {
        drawDead(guiGraphics);
    }


    public void drawDead(GuiGraphics guiGraphics) {
        Random randCol = new Random(milliTime());
        int startColor = 0xFF000000 + randCol.nextInt(0xFFFFFF);
        int endColor = 0xFF000000 + randCol.nextInt(0xFFFFFF);
        guiGraphics.fillGradient(0, 0, width, height, startColor, endColor);
        Component component = Component.translatable("deathScreen.respawn");
        Button button = Button.builder(component, (p_280794_) -> {
        }).bounds(width / 2 - 100, height / 4 + 72, 200, 20).build();
        Component component1 = Component.translatable("deathScreen.titleScreen");
        Button button1 = Button.builder(component1, (p_280794_) -> {
        }).bounds(width / 2 - 100, height / 4 + 96, 200, 20).build();
        button.render(guiGraphics,0,0,0);
        button1.render(guiGraphics,0,0,0);
        guiGraphics.pose().pushPose();
        guiGraphics.pose().scale(2.0F, 2.0F, 2.0F);
        guiGraphics.drawString(font, "你死了！", width / 2 / 2, 30, 16777215);
        guiGraphics.pose().popPose();
    }
    private long milliTime() {
        return System.nanoTime() / 150000000L;
    }
}
