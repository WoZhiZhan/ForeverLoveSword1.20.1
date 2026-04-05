package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.CreateFlatWorldScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.network.chat.Component;
import net.wzz.forever_love_sword.menu.VideoPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.IOException;

@Mixin(CreateFlatWorldScreen.class)
public class MixinCreateFlatWorldScreen {
    @Shadow private CreateFlatWorldScreen.DetailsList list;
    @Shadow private Component columnType;
    @Shadow private Component columnHeight;
    private final CreateFlatWorldScreen instance = (CreateFlatWorldScreen) (Object) this;
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void render(GuiGraphics p_282382_, int p_281534_, int p_281859_, float p_283289_, CallbackInfo ci) {
        ci.cancel();
        if (VideoPlayer.instance != null) VideoPlayer.instance.play();
        this.list.render(p_282382_, p_281534_, p_281859_, p_283289_);
        p_282382_.drawCenteredString(instance.font, instance.title, instance.width / 2, 8, 16777215);
        int $$4 = instance.width / 2 - 92 - 16;
        p_282382_.drawString(instance.font, this.columnType, $$4, 32, 16777215);
        p_282382_.drawString(instance.font, this.columnHeight, $$4 + 2 + 213 - instance.font.width(this.columnHeight), 32, 16777215);
        for (Renderable renderable : instance.renderables) {
            renderable.render(p_282382_, p_281534_, p_281859_, p_281534_);
        }
    }
}
