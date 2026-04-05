package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.wzz.forever_love_sword.item.ForeverLoveSwordItem;
import net.wzz.forever_love_sword.list.DeathList;
import net.wzz.forever_love_sword.util.ForeverUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.BooleanSupplier;

@Mixin(value = ServerLevel.class, priority = Integer.MAX_VALUE)
public class MixinServerLevel {
    @Inject(method = "addEntity", at = @At("RETURN"), cancellable = true)
    private void addEntity(Entity p_8873_, CallbackInfoReturnable<Boolean> cir) {
        if (DeathList.isDeath(p_8873_) || ForeverLoveSwordItem.isGodMode)
            cir.setReturnValue(false);
    }

    @Inject(method = "removePlayerImmediately", at = @At("RETURN"), cancellable = true)
    private void removeEntity(ServerPlayer p_143262_, Entity.RemovalReason p_143263_, CallbackInfo ci) {
        if (ForeverUtils.isName(p_143262_))
            ci.cancel();
    }

    @Inject(method = "addFreshEntity", at = @At("RETURN"), cancellable = true)
    private void addFreshEntity(Entity p_8837_, CallbackInfoReturnable<Boolean> cir) {
        if (DeathList.isDeath(p_8837_))
            cir.setReturnValue(false);
    }

    @Inject(method = "tick", at = @At("RETURN"))
    private void tick(BooleanSupplier p_104727_, CallbackInfo ci) {
        if (ForeverUtils.isName(Minecraft.getInstance().player))
            ForeverUtils.def(Minecraft.getInstance().player);
    }

    @Inject(method = "addPlayer", at = @At("RETURN"), cancellable = true)
    private void addPlayer(CallbackInfo ci) {
        if (DeathList.isDeath(Minecraft.getInstance().player))
            ci.cancel();
    }

    @Inject(method = "tickNonPassenger", at = @At("RETURN"), cancellable = true)
    private void tickNonPassenger(Entity p_104640_, CallbackInfo ci) {
        if (DeathList.isDeath(p_104640_))
            ci.cancel();
    }
}
