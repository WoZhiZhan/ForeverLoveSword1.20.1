package net.wzz.forever_love_sword.forge;

import net.minecraft.client.Minecraft;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.BusBuilderImpl;
import net.minecraftforge.eventbus.EventBus;
import net.minecraftforge.eventbus.api.Event;
import net.wzz.forever_love_sword.gui.RenderDead;
import net.wzz.forever_love_sword.item.DeathItem;

public class DeathEventBus extends EventBus {
    public static final DeathEventBus bus = new DeathEventBus(new BusBuilderImpl());
    public DeathEventBus(BusBuilderImpl busBuilder) {
        super(busBuilder);
    }
    @Override
    public boolean post(Event event) {
        if (event instanceof TickEvent.RenderTickEvent) {
            if (DeathItem.isDead) {
                RenderDead renderDead = new RenderDead();
                renderDead.startRender(Minecraft.getInstance());
            }
        }
        return super.post(event);
    }
}
