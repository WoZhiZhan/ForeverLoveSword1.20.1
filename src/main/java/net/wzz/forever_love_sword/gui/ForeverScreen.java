package net.wzz.forever_love_sword.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.wzz.forever_love_sword.mc.ForeverFont;

import java.util.Random;

@OnlyIn(Dist.CLIENT)
public class ForeverScreen extends Screen {
   private final Font font;
   private final Minecraft mc = Minecraft.getInstance();
   private final int width;
   private final int height;
   public ForeverScreen() {
      super(Component.literal("你死了！"));
      minecraft = mc;
      font = ForeverFont.getFont();
      width = mc.getWindow().getGuiScaledWidth();
      height = mc.getWindow().getGuiScaledHeight();
   }

   public boolean shouldCloseOnEsc() {
      return false;
   }

   private static long milliTime() {
      return System.nanoTime() / 150000000L;
   }
   public int[] colors = new int[]{100, 100};

   public void render(GuiGraphics p_283488_, int p_283551_, int p_283002_, float p_281981_) {
      Random randCol = new Random(milliTime());
      int startColor = 0xFF000000 + randCol.nextInt(0xFFFFFF);
      int endColor = 0xFF000000 + randCol.nextInt(0xFFFFFF);
      p_283488_.fillGradient(0, 0, this.width, this.height, startColor, endColor);
      Component component = Component.translatable("deathScreen.respawn");
      this.addRenderableWidget(Button.builder(component, (p_280794_) -> {
      }).bounds(this.width / 2 - 100, this.height / 4 + 72, 200, 20).build());
      Component component1 = Component.translatable("deathScreen.titleScreen");
      this.addRenderableWidget(Button.builder(component1, (p_280794_) -> {
      }).bounds(this.width / 2 - 100, this.height / 4 + 96, 200, 20).build());
      for (Renderable renderable : this.renderables) {
         renderable.render(p_283488_,p_283551_,p_283002_,p_281981_);
      }
      p_283488_.pose().pushPose();
      p_283488_.pose().scale(2.0F, 2.0F, 2.0F);
      p_283488_.drawCenteredString(this.font, this.title, this.width / 2 / 2, 30, 16777215);
      p_283488_.pose().popPose();
   }

   public boolean isPauseScreen() {
      return super.isPauseScreen();
   }

   public void tick() {
      if (!(mc.screen instanceof ForeverScreen))
         mc.screen = this;
   }
}