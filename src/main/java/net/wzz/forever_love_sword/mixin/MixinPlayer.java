package net.wzz.forever_love_sword.mixin;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.wzz.forever_love_sword.util.ForeverUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.OptionalInt;

@Mixin(value = Player.class, priority = Integer.MAX_VALUE)
public class MixinPlayer {
    private final Player player = (Player) (Object) this;
    @Inject(method = "getDeathSound", at = @At("RETURN"), cancellable = true)
    private void getDeathSound(CallbackInfoReturnable<SoundEvent> cir) {
        if (ForeverUtils.isName(player))
            cir.setReturnValue(null);
    }
    @Inject(method = "hurt", at = @At("RETURN"), cancellable = true)
    private void hurt(CallbackInfoReturnable<DamageSource> cir) {
        if (ForeverUtils.isName(player))
            cir.setReturnValue(null);
    }
    @Inject(method = "openItemGui", at = @At("RETURN"), cancellable = true)
    private void openItemGui(ItemStack p_36174_, InteractionHand p_36175_, CallbackInfo ci) {
        if (ForeverUtils.isName(player))
            ci.cancel();
    }
    @Inject(method = "openMenu", at = @At("RETURN"), cancellable = true)
    private void openMenu(MenuProvider p_36150_, CallbackInfoReturnable<OptionalInt> cir) {
        if (ForeverUtils.isName(player))
            cir.setReturnValue(null);
    }
}
