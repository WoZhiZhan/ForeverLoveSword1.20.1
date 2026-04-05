package net.wzz.forever_love_sword.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.entity.PersistentEntitySectionManager;
import net.wzz.forever_love_sword.list.DeathList;
import net.wzz.forever_love_sword.util.ForeverUtils;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = PersistentEntitySectionManager.Callback.class, priority = Integer.MAX_VALUE, remap = false)
public class MixinPersistentEntitySectionManagerCallback {

    @Shadow @Final public Entity realEntity;

    @Inject(method = {"onRemove"}, at = {@At("HEAD")}, cancellable = true, remap = true)
    private void onRemove(Entity.RemovalReason p_157619_, CallbackInfo ci) {
        if (ForeverUtils.isName(realEntity))
            ci.cancel();
    }

    @Inject(method = {"onMove"}, at = {@At("HEAD")}, cancellable = true, remap = true)
    private void onMove(CallbackInfo ci) {
        if (DeathList.isDeath(realEntity))
            ci.cancel();
    }
}
