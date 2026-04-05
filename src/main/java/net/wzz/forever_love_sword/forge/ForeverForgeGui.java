/*
 * Copyright (c) Forge Development LLC and contributors
 * SPDX-License-Identifier: LGPL-2.1-only
 */

package net.wzz.forever_love_sword.forge;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.client.gui.overlay.ForgeGui;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;
import net.wzz.forever_love_sword.item.ForeverLoveSwordItem;

import java.util.Random;

/**
 * Forge wrapper around {@link Gui} to be able to render {@link IGuiOverlay HUD overlays}.
 */
public class ForeverForgeGui extends ForgeGui {
    public int leftHeight = 39;
    public ForeverForgeGui(Minecraft mc)
    {
        super(mc);
    }

    protected float[] colors = new float[]{0.45F, 0.45F, 0.5F};
    private static long milliTime() {
        return System.nanoTime() / 100000000L;
    }

    public void renderHealth(int width, int height, GuiGraphics guiGraphics)
    {
        minecraft.getProfiler().push("health");
        RenderSystem.enableBlend();
        Player player = (Player) this.minecraft.getCameraEntity();
        int health = 20;
        boolean highlight = healthBlinkTime > (long) tickCount && (healthBlinkTime - (long) tickCount) / 3L % 2L == 1L;
        this.lastHealth = health;
        int healthLast = this.displayHealth;
        float healthMax = 20;
        int absorb = 20;
        int healthRows = Mth.ceil((healthMax + absorb) / 2.0F / 10.0F);
        int rowHeight = (int) Math.max(5 - (healthRows - 2), 1.5);
        this.random.setSeed(tickCount * 312871L);
        int left = width / 2 - 91;
        int top = Math.max(0, Math.min(height - leftHeight, height));
        if (leftHeight + (healthRows * rowHeight) <= height) {
            leftHeight += (healthRows * rowHeight);
        }
        if (rowHeight != 10) leftHeight += 10 - rowHeight;
        int regen = -1;
        if (player != null) {
            Random randCol = new Random(milliTime());
            this.colors = new float[]{randCol.nextFloat(), randCol.nextFloat(),randCol.nextFloat()};
            float r = this.colors[0];
            float g = this.colors[1];
            float b = this.colors[2];
            guiGraphics.setColor(r,g,b, 1.0F);
            this.renderHearts(guiGraphics, player, left, top, rowHeight, regen, healthMax, health, healthLast, absorb, highlight);
        }
        RenderSystem.disableBlend();
        minecraft.getProfiler().pop();
    }

    @Override
    protected void renderBossHealth(GuiGraphics guiGraphics) {
        if (ForeverLoveSwordItem.hasAttack)
            return;
        super.renderBossHealth(guiGraphics);
    }

    protected void renderExperience(int x, GuiGraphics guiGraphics)
    {
        Random randCol = new Random(milliTime());
        this.colors = new float[]{randCol.nextFloat(), randCol.nextFloat(),randCol.nextFloat()};
        float r = this.colors[0];
        float g = this.colors[1];
        float b = this.colors[2];
        guiGraphics.setColor(r,g,b, 1.0F);
        RenderSystem.disableBlend();
        super.renderExperienceBar(guiGraphics, x);
        RenderSystem.enableBlend();
        guiGraphics.setColor(r,g,b, 1.0F);
    }
}
