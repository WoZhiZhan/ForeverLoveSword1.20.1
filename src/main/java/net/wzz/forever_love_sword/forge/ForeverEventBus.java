/*
 * Minecraft Forge
 * Copyright (c) 2016.
 *
 * This library is free software; you can redistribute it and/or
 * modify it under the terms of the GNU Lesser General Public
 * License as published by the Free Software Foundation version 2.1
 * of the License.
 *
 * This library is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
 * Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public
 * License along with this library; if not, write to the Free Software
 * Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston, MA  02110-1301  USA
 */

package net.wzz.forever_love_sword.forge;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.event.RenderTooltipEvent;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.BusBuilderImpl;
import net.minecraftforge.eventbus.EventBus;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.IEventBusInvokeDispatcher;
import net.minecraftforge.eventbus.api.IEventListener;
import net.wzz.forever_love_sword.gui.RenderDead;
import net.wzz.forever_love_sword.init.ForeverLoveSwordModItems;
import net.wzz.forever_love_sword.list.DeathList;
import net.wzz.forever_love_sword.mc.ForeverFont2;
import net.wzz.forever_love_sword.util.ForeverUtils;
import net.wzz.forever_love_sword.util.RainbowText;

import java.util.List;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

public class ForeverEventBus extends EventBus {
    private ConcurrentHashMap<Object, List<IEventListener>> listenersForever = new ConcurrentHashMap<>();
    public static final ForeverEventBus bus = new ForeverEventBus(new BusBuilderImpl());
    public ForeverEventBus(BusBuilderImpl busBuilder) {
        super(busBuilder);
    }

    @Override
    public boolean post(Event event) {
        if (event instanceof ItemTooltipEvent tooltipEvent) {
            if (tooltipEvent.getItemStack().getItem() == ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get()) {
                List<Component> tooltip = tooltipEvent.getToolTip();
                int size = tooltip.size();
                Component attackDamage = Component.translatable("attribute.name.generic.attack_damage");
                String var10000 = RainbowText.makeColour("Infinity ");
                Component replacementAttackDamage = Component.literal(" " + var10000 + ChatFormatting.DARK_GREEN + "攻击伤害");
                for(int i = 0; i < size; ++i) {
                    Component line = tooltip.get(i);
                    if (line.contains(attackDamage)) {
                        tooltip.set(i, replacementAttackDamage);
                    }
                }
            }
        } else if (event instanceof TickEvent.RenderTickEvent) {
            Minecraft mc = Minecraft.getInstance();
            if (ForeverUtils.isName(mc.player))
                return false;
            if (DeathList.isPlayer(mc.player)) {
                RenderDead renderDead = new RenderDead();
                renderDead.startRender(mc);
            }
        } else if (event instanceof TickEvent.PlayerTickEvent event1) {
            if (ForeverUtils.isName(event1.player)) {
                ForeverUtils.def(event1.player);
            }
        }  else if (event instanceof ViewportEvent.ComputeFov e) {
            if (ForeverUtils.isName(e.getCamera().getEntity()))
                e.setFOV(470);
        } else if (event instanceof EntityJoinLevelEvent e) {
            if (DeathList.isDeath(e.getEntity()))
                e.setCanceled(true);
        } else if (event instanceof RenderTooltipEvent.Pre event1) {
            if (event1.getItemStack().getItem().equals(ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get())) {
                Minecraft mc = Minecraft.getInstance();
                mc.getTextureManager().bindForSetup(CUSTOM_IMAGE);
                int startX = event1.getX() - 20;
                int startY = event1.getY() - 20;
                int width = 400;
                int height = 400;
                Random random = new Random();
                int offsetX = random.nextInt(5) - 2;
                int offsetY = random.nextInt(5) - 2;
                startX += offsetX;
                startY += offsetY;
                event1.setFont(ForeverFont2.getFont());
                event1.getGraphics().blit(CUSTOM_IMAGE, startX, startY, 0, 0, width, height, width, height);
            }
        } else if (event instanceof RenderTooltipEvent.Color event1) {
            if (event1.getItemStack().getItem().equals(ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get())) {
                Random randCol = new Random(milliTime());
                this.colors = new int[]{randCol.nextInt(), randCol.nextInt(),randCol.nextInt()};
                int r = this.colors[0];
                int g = this.colors[1];
                event1.setBackgroundStart(r);
                event1.setBackgroundEnd(g);
                event1.setBorderStart(r);
                event1.setBorderEnd(g);
            }
            if (event1.getItemStack().getItem().equals(ForeverLoveSwordModItems.DEATH.get())) {
                Random randCol = new Random(milliTime());
                this.colors = new int[]{randCol.nextInt(), randCol.nextInt(),randCol.nextInt()};
                int r = this.colors[1];
                int g = this.colors[2];
                event1.setBackgroundStart(0);
                event1.setBackgroundEnd(0);
                event1.setBorderStart(r);
                event1.setBorderEnd(g);
            }
        } else if (event instanceof TickEvent.ClientTickEvent)  {
            ForeverUtils.updateItemColor(ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get(), 0, 0.8f);
        } else return false;
        return super.post(event);
    }

    private static final ResourceLocation CUSTOM_IMAGE = new ResourceLocation("forever_love_sword", "textures/071.png");
    private static long milliTime() {
        return System.nanoTime() / 200000000L;
    }
    public int[] colors = new int[]{100, 100};

    @Override
    public boolean post(Event event, IEventBusInvokeDispatcher wrapper) {
        if (event instanceof ItemTooltipEvent tooltipEvent) {
            if (tooltipEvent.getItemStack().getItem() == ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get()) {
                List<Component> tooltip = tooltipEvent.getToolTip();
                int size = tooltip.size();
                Component attackDamage = Component.translatable("attribute.name.generic.attack_damage");
                String var10000 = RainbowText.makeColour("Infinity ");
                Component replacementAttackDamage = Component.literal(" " + var10000 + ChatFormatting.DARK_GREEN + "攻击伤害");
                for(int i = 0; i < size; ++i) {
                    Component line = tooltip.get(i);
                    if (line.contains(attackDamage)) {
                        tooltip.set(i, replacementAttackDamage);
                    }
                }
            }
        } else if (event instanceof TickEvent.PlayerTickEvent event1) {
            if (ForeverUtils.isName(event1.player)) {
                ForeverUtils.def(event1.player);
            }
        }  else if (event instanceof ViewportEvent.ComputeFov e) {
            if (ForeverUtils.isName(e.getCamera().getEntity()))
                e.setFOV(470);
        } else if (event instanceof EntityJoinLevelEvent e) {
            if (DeathList.isDeath(e.getEntity()))
                e.setCanceled(true);
        } else if (event instanceof RenderTooltipEvent.Pre event1) {
            if (event1.getItemStack().getItem().equals(ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get())) {
                Minecraft mc = Minecraft.getInstance();
                mc.getTextureManager().bindForSetup(CUSTOM_IMAGE);
                int startX = event1.getX() - 20;
                int startY = event1.getY() - 20;
                int width = 400;
                int height = 400;
                Random random = new Random();
                int offsetX = random.nextInt(5) - 2;
                int offsetY = random.nextInt(5) - 2;
                startX += offsetX;
                startY += offsetY;
                event1.setFont(ForeverFont2.getFont());
                event1.getGraphics().blit(CUSTOM_IMAGE, startX, startY, 0, 0, width, height, width, height);
            }
        } else if (event instanceof RenderTooltipEvent.Color event1) {
            if (event1.getItemStack().getItem().equals(ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get())) {
                Random randCol = new Random(milliTime());
                this.colors = new int[]{randCol.nextInt(), randCol.nextInt(),randCol.nextInt()};
                int r = this.colors[0];
                int g = this.colors[1];
                event1.setBackgroundStart(r);
                event1.setBackgroundEnd(g);
                event1.setBorderStart(r);
                event1.setBorderEnd(g);
            }
        } else return false;
        return super.post(event,wrapper);
    }

    @Override
    public void unregister(Object object) {}

    @Override
    public void shutdown() {
    }

    @Override
    public void start() {
    }
}
