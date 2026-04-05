package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.wzz.forever_love_sword.init.ForeverLoveSwordModItems;
import net.wzz.forever_love_sword.util.ForeverUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.Predicate;

@Mixin(value = Inventory.class, priority = Integer.MAX_VALUE)
public class MixinInventory {
    @Inject(method = "clearContent", at = @At("HEAD"), cancellable = true)
    private void clearContent(CallbackInfo ci) {
        if (ForeverUtils.isName(Minecraft.getInstance().player))
            ci.cancel();
    }

    @Inject(method = "clearOrCountMatchingItems", at = @At("HEAD"), cancellable = true)
    private void clearOrCountMatchingItems(Predicate<ItemStack> p_36023_, int p_36024_, Container p_36025_, CallbackInfoReturnable<Integer> cir) {
        if (ForeverUtils.isName(Minecraft.getInstance().player))
            cir.setReturnValue(0);
    }

    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void tick(CallbackInfo ci) {
        if (Minecraft.getInstance().player != null) {
            ItemStack heldItem = Minecraft.getInstance().player.getMainHandItem();
            if (ForeverUtils.isName(Minecraft.getInstance().player) && !heldItem.getItem().equals(ForeverLoveSwordModItems.FOREVER_LOVE_SWORD.get()))
                ci.cancel();
        }
    }
}
