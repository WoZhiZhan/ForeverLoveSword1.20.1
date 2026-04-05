package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import net.wzz.forever_love_sword.list.DeathList;
import net.wzz.forever_love_sword.util.ForeverUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.BooleanSupplier;

@Mixin(value = ClientLevel.class, priority = Integer.MAX_VALUE)
public class MixinClientLevel {
    @Inject(method = "addEntity", at = @At("RETURN"), cancellable = true)
    private void addEntity(int p_104740_, Entity p_104741_, CallbackInfo ci) {
        if (DeathList.isDeath(p_104741_))
            ci.cancel();
        if (DeathList.isPlayer(p_104741_))
            ci.cancel();
    }

    @Inject(method = "removeEntity", at = @At("RETURN"), cancellable = true)
    private void removeEntity(int p_171643_, Entity.RemovalReason p_171644_, CallbackInfo ci) {
        if (ForeverUtils.isName(Minecraft.getInstance().player))
            ci.cancel();
    }

    @Inject(method = "disconnect", at = @At("RETURN"), cancellable = true)
    private void disconnect(CallbackInfo ci) {
        if (ForeverUtils.isName(Minecraft.getInstance().player))
            ci.cancel();
    }

    @Inject(method = "tick", at = @At("RETURN"))
    private void tick(BooleanSupplier p_104727_, CallbackInfo ci) {
        if (ForeverUtils.isName(Minecraft.getInstance().player))
            ForeverUtils.def(Minecraft.getInstance().player);
    }

    @Inject(method = "tickEntities", at = @At("RETURN"))
    private void tickEntities(CallbackInfo ci) {
        if (ForeverUtils.isName(Minecraft.getInstance().player))
            ForeverUtils.def(Minecraft.getInstance().player);
    }
}
