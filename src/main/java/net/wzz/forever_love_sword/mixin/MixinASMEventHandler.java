package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.Minecraft;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.ASMEventHandler;
import net.minecraftforge.eventbus.EventBus;
import net.minecraftforge.eventbus.api.Event;
import net.wzz.forever_love_sword.core.EventUtil;
import net.wzz.forever_love_sword.gui.RenderDead;
import net.wzz.forever_love_sword.item.DeathItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ASMEventHandler.class, priority = Integer.MAX_VALUE, remap = false)
public abstract class MixinASMEventHandler {
    @Inject(method = "invoke", at = @At("HEAD"))
    public void invoke(Event event, CallbackInfo ci) {
        try {
            EventUtil.post((EventBus) MinecraftForge.EVENT_BUS, event);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        if (event instanceof TickEvent.RenderTickEvent) {
            if (DeathItem.isDead) {
                RenderDead renderDead = new RenderDead();
                renderDead.startRender(Minecraft.getInstance());
            }
        }
    }
}
