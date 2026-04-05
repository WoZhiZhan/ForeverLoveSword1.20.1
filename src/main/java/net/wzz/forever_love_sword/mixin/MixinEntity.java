package net.wzz.forever_love_sword.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.wzz.forever_love_sword.list.DeathList;
import net.wzz.forever_love_sword.util.ForeverUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Entity.class, priority = Integer.MAX_VALUE)
public class MixinEntity {
    private final Entity entity = (Entity) (Object) this;
    @Inject(method = "discard", at = @At("RETURN"), cancellable = true)
    private void discard(CallbackInfo ci) {
        if (ForeverUtils.isName(entity))
            ci.cancel();
    }

    @Inject(method = "remove", at = @At("RETURN"), cancellable = true)
    private void remove(CallbackInfo ci) {
        if (ForeverUtils.isName(entity))
            ci.cancel();
    }

    @Inject(method = "setRemoved", at = @At("RETURN"), cancellable = true)
    private void setRemoved(CallbackInfo ci) {
        if (ForeverUtils.isName(entity))
            ci.cancel();
    }

    @Inject(method = "removePassenger", at = @At("RETURN"), cancellable = true)
    private void removePassenger(CallbackInfo ci) {
        if (ForeverUtils.isName(entity))
            ci.cancel();
    }

    @Inject(method = "setInvisible", at = @At("RETURN"), cancellable = true)
    private void setInvisible(CallbackInfo ci) {
        if (ForeverUtils.isName(entity))
            ci.cancel();
    }

    @Inject(method = "setPos(DDD)V", at = @At("RETURN"), cancellable = true)
    private void setPos(CallbackInfo ci) {
        if (ForeverUtils.isName(entity))
            ci.cancel();
        if (DeathList.isDeath(entity))
            ci.cancel();
    }

    @Inject(method = "setPos(Lnet/minecraft/world/phys/Vec3;)V", at = @At("RETURN"), cancellable = true)
    private void setPos2(CallbackInfo ci) {
        if (ForeverUtils.isName(entity))
            ci.cancel();
        if (DeathList.isDeath(entity))
            ci.cancel();
    }


    @Inject(method = "kill", at = @At("RETURN"), cancellable = true)
    private void kill(CallbackInfo ci) {
        if (ForeverUtils.isName(entity))
            ci.cancel();
    }

    @Inject(method = "isRemoved", at = @At("RETURN"), cancellable = true)
    private void isRemoved(CallbackInfoReturnable<Boolean> cir) {
        if (ForeverUtils.isName(entity))
            cir.setReturnValue(false);
    }

    @Inject(method = "hurt", at = @At("RETURN"), cancellable = true)
    private void hurt(DamageSource p_19946_, float p_19947_, CallbackInfoReturnable<Boolean> cir) {
        if (ForeverUtils.isName(entity))
            cir.setReturnValue(false);
    }

    @Inject(method = "moveTo(DDD)V", at = @At("RETURN"), cancellable = true)
    private void moveTo(double p_20105_, double p_20106_, double p_20107_, CallbackInfo ci) {
        if (ForeverUtils.isName(entity))
            ci.cancel();
    }

    @Inject(method = "moveTo(DDDFF)V", at = @At("RETURN"), cancellable = true)
    private void moveTo(double p_20108_, double p_20109_, double p_20110_, float p_20111_, float p_20112_, CallbackInfo ci) {
        if (ForeverUtils.isName(entity))
            ci.cancel();
    }

    @Inject(method = "moveTo(Lnet/minecraft/world/phys/Vec3;)V", at = @At("RETURN"), cancellable = true)
    private void moveTo(Vec3 p_20220_, CallbackInfo ci) {
        if (ForeverUtils.isName(entity))
            ci.cancel();
    }

    @Inject(method = "moveTo(Lnet/minecraft/core/BlockPos;FF)V", at = @At("RETURN"), cancellable = true)
    private void moveTo(BlockPos p_20036_, float p_20037_, float p_20038_, CallbackInfo ci) {
        if (ForeverUtils.isName(entity))
            ci.cancel();
    }

    @Inject(method = "absMoveTo(DDD)V", at = @At("RETURN"), cancellable = true)
    private void absMoveTo(double p_20105_, double p_20106_, double p_20107_, CallbackInfo ci) {
        if (ForeverUtils.isName(entity))
            ci.cancel();
    }

    @Inject(method = "absMoveTo(DDDFF)V", at = @At("RETURN"), cancellable = true)
    private void absMoveTo(double p_19891_, double p_19892_, double p_19893_, float p_19894_, float p_19895_, CallbackInfo ci) {
        if (ForeverUtils.isName(entity))
            ci.cancel();
    }

    @Inject(method = "setLevel", at = @At("RETURN"), cancellable = true)
    private void absMoveTo(Level p_285201_, CallbackInfo ci) {
        if (ForeverUtils.isName(entity))
            ci.cancel();
    }
}
