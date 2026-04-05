package net.wzz.forever_love_sword.init;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.wzz.forever_love_sword.render.RainbowLightingRenderer;
import net.wzz.forever_love_sword.render.RainbowLightingRenderer2;
import net.wzz.forever_love_sword.render.RenderCircleRenderer;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ForeverEntityRenderers {
    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(EntityRegister.RAINBOW_LIGHTING.get(), RainbowLightingRenderer::new);
        event.registerEntityRenderer(EntityRegister.RAINBOW_LIGHTING2.get(), RainbowLightingRenderer2::new);
        event.registerEntityRenderer(EntityRegister.RenderCircle.get(), RenderCircleRenderer::new);
    }
}