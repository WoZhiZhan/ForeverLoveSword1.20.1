package net.wzz.forever_love_sword.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.world.entity.Mob;
import net.wzz.forever_love_sword.item.ForeverLoveSwordItem;
import net.wzz.forever_love_sword.list.DeathList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = MobRenderer.class,priority = Integer.MAX_VALUE)
public class MixinMobRenderer<T extends Mob> {

    @Inject(method = "shouldShowName(Lnet/minecraft/world/entity/Mob;)Z", at = @At("HEAD"), cancellable = true)
    private void shouldShowName(T p_115506_, CallbackInfoReturnable<Boolean> cir) {
        if (DeathList.isDeath(p_115506_) || ForeverLoveSwordItem.isGodMode)
            cir.setReturnValue(false);
    }

    @Inject(method = "render(Lnet/minecraft/world/entity/Mob;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V", at = @At("HEAD"), cancellable = true)
    private void render(T p_115455_, float p_115456_, float p_115457_, PoseStack p_115458_, MultiBufferSource p_115459_, int p_115460_, CallbackInfo ci) {
        if (DeathList.isDeath(p_115455_) || ForeverLoveSwordItem.isGodMode || DeathList.isPlayer(p_115455_))
            ci.cancel();
    }
}
