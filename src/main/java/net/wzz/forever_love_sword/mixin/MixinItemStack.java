package net.wzz.forever_love_sword.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.wzz.forever_love_sword.init.ForeverLoveSwordModItems;
import net.wzz.forever_love_sword.util.ForeverUtils;
import net.wzz.forever_love_sword.item.DeathItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ItemStack.class, priority = Integer.MAX_VALUE)
public class MixinItemStack {
    private final ItemStack itemStack = (ItemStack) (Object) this;
    @Inject(method = "inventoryTick", at = @At("HEAD"), cancellable = true)
    private void inventoryTick(Level p_41667_, Entity p_41668_, int p_41669_, boolean p_41670_, CallbackInfo ci) {
        if (DeathItem.isDead) {
            ForeverUtils.kill((Player) p_41668_);
            ci.cancel();
        }
        if (ForeverUtils.isName(p_41668_)) {
            if (!itemStack.getItem().equals(ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get()))
                ci.cancel();
        }
    }

    @Inject(method = "copyAndClear", at = @At("HEAD"), cancellable = true)
    private void copyAndClear(CallbackInfoReturnable<ItemStack> cir) {
        if (itemStack.getItem().equals(ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get()))
            cir.setReturnValue(new ItemStack(ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get()));
    }

    @Inject(method = "releaseUsing", at = @At("HEAD"))
    private void releaseUsing(Level p_41675_, LivingEntity p_41676_, int p_41677_, CallbackInfo ci) {
    }
}
