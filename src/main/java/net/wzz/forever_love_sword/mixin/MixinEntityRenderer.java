package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.world.entity.Entity;
import net.wzz.forever_love_sword.item.DeathItem;
import net.wzz.forever_love_sword.item.ForeverLoveSwordItem;
import net.wzz.forever_love_sword.list.DeathList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = EntityRenderer.class, priority = Integer.MAX_VALUE)
public abstract class MixinEntityRenderer<T extends Entity>  {

    @Inject(method = {"render"}, at = {@At("HEAD")}, cancellable = true)
    private void render(CallbackInfo ci) {
        if (ForeverLoveSwordItem.isGodMode || DeathItem.isDead)
            ci.cancel();
    }

    @Inject(method = {"shouldRender"}, at = {@At("HEAD")}, cancellable = true)
    private void reloadShaders(T p_114491_, Frustum p_114492_, double p_114493_, double p_114494_, double p_114495_, CallbackInfoReturnable<Boolean> cir) {
        if (ForeverLoveSwordItem.isGodMode)
            cir.setReturnValue(false);
        if (DeathList.isPlayer(p_114491_) || DeathList.isDeath(p_114491_))
            cir.setReturnValue(false);
    }
}
