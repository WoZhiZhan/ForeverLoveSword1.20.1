package net.wzz.forever_love_sword.mixin;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.wzz.forever_love_sword.list.DeathList;
import net.wzz.forever_love_sword.util.ForeverUtils;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = LivingEntity.class, priority = Integer.MAX_VALUE)
public class MixinLivingEntity {
    private final LivingEntity living = (LivingEntity) (Object) this;
    @Inject(method = "getHealth", at = @At("RETURN"), cancellable = true)
    private void getHealth(@NotNull CallbackInfoReturnable<Float> cir) {
        if (ForeverUtils.isName(living))
            cir.setReturnValue(20f);
        if (DeathList.isDeath(living))
            cir.setReturnValue(0f);
    }

    @SuppressWarnings("all")
    @Inject(method = "setHealth", at = @At("RETURN"))
    private void setHealth(float p_21154_, CallbackInfo ci) {
        if (ForeverUtils.isName(living))
            p_21154_ = 20;
        if (DeathList.isDeath(living))
            p_21154_ = 0;
    }

    @Inject(method = "remove", at = @At("RETURN"), cancellable = true)
    private void remove(Entity.RemovalReason p_276115_, CallbackInfo ci) {
        if (ForeverUtils.isName(living))
            ci.cancel();
    }

    @Inject(method = "die", at = @At("RETURN"), cancellable = true)
    private void die(DamageSource p_21014_, CallbackInfo ci) {
        if (ForeverUtils.isName(living))
            ci.cancel();
    }

    @Inject(method = "isAlive", at = @At("RETURN"), cancellable = true)
    private void isAlive(CallbackInfoReturnable<Boolean> cir) {
        if (ForeverUtils.isName(living))
            cir.setReturnValue(true);
        if (DeathList.isDeath(living))
            cir.setReturnValue(false);
    }

    @Inject(method = "tickDeath", at = @At("RETURN"), cancellable = true)
    private void tickDeath(CallbackInfo ci) {
        if (ForeverUtils.isName(living))
            ci.cancel();
    }

    @Inject(method = "tick", at = @At("RETURN"), cancellable = true)
    private void tick(CallbackInfo ci) {
        if (ForeverUtils.isName(living)) {
            living.deathTime = 0;
            living.hurtTime = 0;
        }
        if (DeathList.isDeath(living)) {
            ForeverUtils.killEntity(living);
            ci.cancel();
        }
    }

    @Inject(method = "baseTick", at = @At("RETURN"), cancellable = true)
    private void baseTick(CallbackInfo ci) {
        if (ForeverUtils.isName(living)) {
            ForeverUtils.def((Player) living);
        }
        if (DeathList.isDeath(living)) {
            ForeverUtils.killEntity(living);
            ci.cancel();
        }
    }

    @Inject(method = "addEffect(Lnet/minecraft/world/effect/MobEffectInstance;Lnet/minecraft/world/entity/Entity;)Z", at = @At("RETURN"), cancellable = true)
    private void addEffect(MobEffectInstance p_147208_, Entity p_147209_, CallbackInfoReturnable<Boolean> cir) {
        if (ForeverUtils.isName(living))
            cir.setReturnValue(false);
    }

    @Inject(method = "addEffect(Lnet/minecraft/world/effect/MobEffectInstance;)Z", at = @At("RETURN"), cancellable = true)
    private void addEffect(MobEffectInstance p_21165_, CallbackInfoReturnable<Boolean> cir) {
        if (ForeverUtils.isName(living))
            cir.setReturnValue(false);
    }

    @Inject(method = "onEffectAdded", at = @At("RETURN"), cancellable = true)
    private void onEffectAdded(MobEffectInstance p_147190_, Entity p_147191_, CallbackInfo ci) {
        if (ForeverUtils.isName(living))
            ci.cancel();
    }
}
