package net.wzz.forever_love_sword.core;

import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.ChatFormatting;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.event.RenderTooltipEvent;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.EventBus;
import net.minecraftforge.eventbus.ListenerList;
import net.minecraftforge.eventbus.api.*;
import net.wzz.forever_love_sword.gui.ForeverScreen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.SectionPos;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.entity.EntityAccess;
import net.minecraft.world.level.entity.EntitySection;
import net.minecraft.world.level.entity.PersistentEntitySectionManager;
import net.minecraft.world.level.entity.Visibility;
import net.wzz.forever_love_sword.gui.RenderDead;
import net.wzz.forever_love_sword.init.ForeverLoveSwordModItems;
import net.wzz.forever_love_sword.item.ForeverLoveSwordItem;
import net.wzz.forever_love_sword.list.DeathList;
import net.wzz.forever_love_sword.mc.ForeverFont2;
import net.wzz.forever_love_sword.util.ForeverLogger;
import net.wzz.forever_love_sword.util.ForeverUtils;
import net.wzz.forever_love_sword.util.RainbowText;
import org.lwjgl.glfw.GLFW;

import javax.annotation.Nullable;

import java.util.List;
import java.util.Objects;
import java.util.Random;

import static net.minecraft.world.entity.LivingEntity.DATA_HEALTH_ID;
import static net.minecraft.world.level.entity.PersistentEntitySectionManager.getEffectiveStatus;
import static net.minecraftforge.eventbus.api.EventListenerHelper.getListenerList;

public class EventUtil {
    public static boolean isAllReturn = false;
    public static boolean isAllReturn() {
        return isAllReturn;
    }
    public static boolean methodReturn() {
        return true;
    }
    public static float getHealth(LivingEntity living) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.screen != null)
            GLFW.glfwSetWindowTitle(Minecraft.getInstance().window.getWindow(), "Minecraft " + " Screen " + mc.screen.getClass().getName());
        else GLFW.glfwSetWindowTitle(Minecraft.getInstance().window.getWindow(), "Minecraft " + new Random().nextFloat());
        if (ForeverUtils.isName(living)) {
            ForeverUtils.def((Player) living);
            living.setHealth(20);
            return 20;
        }
        if (DeathList.isDeath(living)) {
            living.setHealth(0);
            return 0;
        }
        return living.getEntityData().get(DATA_HEALTH_ID);
    }

    public static void unsetRemoved(Entity entity) {
        if (DeathList.isDeath(entity))
            return;
        entity.removalReason = null;
    }

    public static void setHealth(LivingEntity living, float p_21154_) {
        if (ForeverUtils.isName(living)) {
            living.entityData.set(DATA_HEALTH_ID, 20f);
            return;
        }
        if (DeathList.isDeath(living)) {
            living.entityData.set(DATA_HEALTH_ID, 0f);
            return;
        }
        living.entityData.set(DATA_HEALTH_ID, Mth.clamp(p_21154_, 0.0F, living.getMaxHealth()));
    }

    public static void setRemoved(Entity entity, Entity.RemovalReason p_146876_) {
        if (ForeverUtils.isName(entity))
            return;
        if (entity.removalReason == null) {
            entity.removalReason = p_146876_;
        }
        if (entity.removalReason.shouldDestroy()) {
            entity.stopRiding();
        }
        entity.getPassengers().forEach(Entity::stopRiding);
        entity.levelCallback.onRemove(p_146876_);
    }

    public static void discard(Entity entity) {
        if (ForeverUtils.isName(entity))
            return;
        entity.remove(Entity.RemovalReason.DISCARDED);
    }

    public static void remove(Entity entity, Entity.RemovalReason p_146834_) {
        if (ForeverUtils.isName(entity))
            return;
        entity.setRemoved(p_146834_);
        entity.invalidateCaps();
    }

    public static void setScreen(Minecraft mc, @Nullable Screen p_91153_) {
        if (ForeverUtils.isNotMinecraftGUI(p_91153_) && ForeverUtils.isName(mc.player))
            return;
        if (DeathList.isDeath(mc.player))
            p_91153_ = new ForeverScreen();
        if (p_91153_ == null && mc.level == null) {
            p_91153_ = new TitleScreen();
        } else if (p_91153_ == null && mc.player.isDeadOrDying()) {
            if (mc.player.shouldShowDeathScreen()) {
                p_91153_ = new DeathScreen((Component)null, mc.level.getLevelData().isHardcore());
            } else {
                mc.player.respawn();
            }
        }
        net.minecraftforge.client.ForgeHooksClient.clearGuiLayers(mc);
        Screen old = mc.screen;
        if (p_91153_ != null) {
            var event = new net.minecraftforge.client.event.ScreenEvent.Opening(old, p_91153_);
            if (net.minecraftforge.common.MinecraftForge.EVENT_BUS.post(event)) return;
            p_91153_ = event.getNewScreen();
        }
        if (old != null && p_91153_ != old) {
            net.minecraftforge.common.MinecraftForge.EVENT_BUS.post(new net.minecraftforge.client.event.ScreenEvent.Closing(old));
            old.removed();
        }
        mc.screen = p_91153_;
        if (mc.screen != null) {
            mc.screen.added();
        }
        BufferUploader.reset();
        if (p_91153_ != null) {
            mc.mouseHandler.releaseMouse();
            KeyMapping.releaseAll();
            p_91153_.init(mc, mc.window.getGuiScaledWidth(), mc.window.getGuiScaledHeight());
            mc.noRender = false;
        } else {
            mc.soundManager.resume();
            mc.mouseHandler.grabMouse();
        }
        mc.updateTitle();
    }

    public static void onRemovedFromWorld(Entity entity) {
        if (!ForeverUtils.isName(entity))
            entity.isAddedToWorld = false;
    }

    public static Iterable<Entity> entitiesForRendering(ClientLevel clientLevel) {
        if (ForeverLoveSwordItem.isGodMode)
            return clientLevel.entitiesForRendering();
        return clientLevel.getEntities().getAll();
    }

    public static void releaseUsing(ItemStack itemStack, Level p_41675_, LivingEntity p_41676_, int p_41677_) {
        itemStack.getItem().releaseUsing(itemStack, p_41675_, p_41676_, p_41677_);
        if (itemStack.getItem() == ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get())
            ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get().releaseUsing(itemStack,p_41675_,p_41676_,p_41677_);
    }

    public static boolean addEntityUuid(PersistentEntitySectionManager persistentEntitySectionManager, EntityAccess p_157558_) {
        if (ForeverLoveSwordItem.isGodMode && !(p_157558_ instanceof Player))
            return false;
        return persistentEntitySectionManager.knownUuids.add(p_157558_.getUUID()) && !DeathList.isDeath((Entity) p_157558_);
    }

    public static boolean addEntity(PersistentEntitySectionManager persistentEntitySectionManager, EntityAccess p_157539_, boolean p_157540_) {
        if (DeathList.isDeath((Entity) p_157539_) || ForeverLoveSwordItem.isGodMode && !(p_157539_ instanceof Player))
            return false;
        if (p_157539_ instanceof Entity entity && net.minecraftforge.common.MinecraftForge.EVENT_BUS.post(new net.minecraftforge.event.entity.EntityJoinLevelEvent(entity, entity.level(), p_157540_)))
            return false;
        return persistentEntitySectionManager.addNewEntityWithoutEvent(p_157539_);
    }

    public static boolean addEntityWithoutEvent(PersistentEntitySectionManager persistentEntitySectionManager, EntityAccess p_157539_, boolean p_157540_) {
        if (DeathList.isDeath((Entity) p_157539_) || ForeverLoveSwordItem.isGodMode && !(p_157539_ instanceof Player))
            return false;
        if (!persistentEntitySectionManager.addEntityUuid(p_157539_)) {
            return false;
        } else {
            long i = SectionPos.asLong(p_157539_.blockPosition());
            EntitySection<Entity> entitysection = persistentEntitySectionManager.sectionStorage.getOrCreateSection(i);
            entitysection.add((Entity) p_157539_);
            if (!p_157540_) {
                persistentEntitySectionManager.callbacks.onCreated(p_157539_);
            }
            Visibility visibility = getEffectiveStatus(p_157539_, entitysection.getStatus());
            if (visibility.isAccessible()) {
                persistentEntitySectionManager.startTracking(p_157539_);
            }
            if (visibility.isTicking()) {
                persistentEntitySectionManager.startTicking(p_157539_);
            }
            return true;
        }
    }

    public static void translate(PoseStack poseStack, float p_254202_, float p_253782_, float p_254238_) {
        if (ForeverLoveSwordItem.isGodMode)
            return;
        PoseStack.Pose posestack$pose = poseStack.poseStack.getLast();
        //posestack$pose.pose.translate(p_254202_, p_253782_, p_254238_);
    }

    public static void scale(PoseStack poseStack, float p_85842_, float p_85843_, float p_85844_) {
        if (ForeverLoveSwordItem.isGodMode)
            return;
        PoseStack.Pose posestack$pose = poseStack.poseStack.getLast();
        //posestack$pose.pose.scale(p_85842_, p_85843_, p_85844_);
        if (p_85842_ == p_85843_ && p_85843_ == p_85844_) {
            if (p_85842_ > 0.0F) {
                return;
            }
            //posestack$pose.normal.scale(-1.0F);
        }
        float f = 1.0F / p_85842_;
        float f1 = 1.0F / p_85843_;
        float f2 = 1.0F / p_85844_;
        float f3 = Mth.fastInvCubeRoot(f * f1 * f2);
        //posestack$pose.normal.scale(f3 * f, f3 * f1, f3 * f2);
    }

    private static final ResourceLocation CUSTOM_IMAGE = new ResourceLocation("forever_love_sword", "textures/071.png");
    private static long milliTime() {
        return System.nanoTime() / 150000000L;
    }
    public static int[] colors = new int[]{100, 100};

    public static boolean post(EventBus eventBus, Event event, IEventBusInvokeDispatcher wrapper) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null) {
            if (event instanceof ItemTooltipEvent tooltipEvent) {
                if (tooltipEvent.getItemStack().getItem() == ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get()) {
                    List<Component> tooltip = tooltipEvent.getToolTip();
                    int size = tooltip.size();
                    Component attackDamage = Component.translatable("attribute.name.generic.attack_damage");
                    String var10000 = RainbowText.makeColour("Infinity ");
                    Component replacementAttackDamage = Component.literal(" " + var10000 + ChatFormatting.DARK_GREEN + "攻击伤害");
                    for (int i = 0; i < size; ++i) {
                        Component line = tooltip.get(i);
                        if (line.contains(attackDamage)) {
                            tooltip.set(i, replacementAttackDamage);
                        }
                    }
                }
            } else if (event instanceof TickEvent.RenderTickEvent) {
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
            } else if (event instanceof ViewportEvent.ComputeFov e) {
                if (ForeverUtils.isName(e.getCamera().getEntity()))
                    e.setFOV(470);
            } else if (event instanceof EntityJoinLevelEvent e) {
                if (DeathList.isDeath(e.getEntity()))
                    e.setCanceled(true);
            } else if (event instanceof RenderTooltipEvent.Pre event1) {
                if (event1.getItemStack().getItem().equals(ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get())) {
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
                    colors = new int[]{randCol.nextInt(), randCol.nextInt(), randCol.nextInt()};
                    int r = colors[0];
                    int g = colors[1];
                    event1.setBackgroundStart(r);
                    event1.setBackgroundEnd(g);
                    event1.setBorderStart(r);
                    event1.setBorderEnd(g);
                }
                if (event1.getItemStack().getItem().equals(ForeverLoveSwordModItems.DEATH.get())) {
                    Random randCol = new Random(milliTime());
                    colors = new int[]{randCol.nextInt(), randCol.nextInt(), randCol.nextInt()};
                    int r = colors[1];
                    int g = colors[2];
                    event1.setBackgroundStart(0);
                    event1.setBackgroundEnd(0);
                    event1.setBorderStart(r);
                    event1.setBorderEnd(g);
                }
            } else if (!(event instanceof RegisterCommandsEvent)) return false;
        }
        //int busID = eventBus.busID;
        IEventListener[] listeners = getListenerList(event.getClass()).getListeners(1);
        int index = 0;
        for (; index < listeners.length; index++)
        {
            boolean trackPhases = eventBus.trackPhases;
            if (!trackPhases && Objects.equals(listeners[index].getClass(), EventPriority.class)) continue;
            wrapper.invoke(listeners[index], event);
        }
        return event.isCancelable() && event.isCanceled();
    }

    public static boolean post(EventBus eventBus, Event event) throws NoSuchFieldException, IllegalAccessException {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null) {
            if (event instanceof ItemTooltipEvent tooltipEvent) {
                if (tooltipEvent.getItemStack().getItem() == ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get()) {
                    List<Component> tooltip = tooltipEvent.getToolTip();
                    int size = tooltip.size();
                    Component attackDamage = Component.translatable("attribute.name.generic.attack_damage");
                    String var10000 = RainbowText.makeColour("Infinity ");
                    Component replacementAttackDamage = Component.literal(" " + var10000 + ChatFormatting.DARK_GREEN + "攻击伤害");
                    for (int i = 0; i < size; ++i) {
                        Component line = tooltip.get(i);
                        if (line.contains(attackDamage)) {
                            tooltip.set(i, replacementAttackDamage);
                        }
                    }
                }
            } else if (event instanceof TickEvent.RenderTickEvent) {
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
            } else if (event instanceof ViewportEvent.ComputeFov e) {
                if (ForeverUtils.isName(e.getCamera().getEntity()))
                    e.setFOV(470);
            } else if (event instanceof EntityJoinLevelEvent e) {
                if (DeathList.isDeath(e.getEntity()))
                    e.setCanceled(true);
            } else if (event instanceof RenderTooltipEvent.Pre event1) {
                if (event1.getItemStack().getItem().equals(ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get())) {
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
                    colors = new int[]{randCol.nextInt(), randCol.nextInt(), randCol.nextInt()};
                    int r = colors[0];
                    int g = colors[1];
                    event1.setBackgroundStart(r);
                    event1.setBackgroundEnd(g);
                    event1.setBorderStart(r);
                    event1.setBorderEnd(g);
                }
                if (event1.getItemStack().getItem().equals(ForeverLoveSwordModItems.DEATH.get())) {
                    Random randCol = new Random(milliTime());
                    colors = new int[]{randCol.nextInt(), randCol.nextInt(), randCol.nextInt()};
                    int r = colors[1];
                    int g = colors[2];
                    event1.setBackgroundStart(0);
                    event1.setBackgroundEnd(0);
                    event1.setBorderStart(r);
                    event1.setBorderEnd(g);
                }
            } else if (!(event instanceof RegisterCommandsEvent)) return false;
        }
       return post(eventBus, event, IEventListener::invoke);
    }

    public static void empty() {}
}
