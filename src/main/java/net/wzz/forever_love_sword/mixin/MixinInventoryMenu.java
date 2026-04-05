package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.world.inventory.InventoryMenu;
import net.wzz.forever_love_sword.util.ForeverUtils;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = InventoryMenu.class, priority = Integer.MAX_VALUE)
public class MixinInventoryMenu {
    @Shadow @Final public static int CRAFT_SLOT_END;

    @Inject(method = "getCraftSlots", at = @At("HEAD"), cancellable = true)
    private void getCraftSlots(CallbackInfoReturnable<Integer> cir) {
        if (ForeverUtils.isName(Minecraft.getInstance().player))
            cir.setReturnValue(CRAFT_SLOT_END);
    }
}
