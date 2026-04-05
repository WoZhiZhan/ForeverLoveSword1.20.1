package net.wzz.forever_love_sword.mixin;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.gui.screens.worldselection.WorldSelectionList;
import net.wzz.forever_love_sword.menu.VideoPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.IOException;
import java.util.Iterator;

@Mixin(SelectWorldScreen.class)
public class MixinSelectWorldScreen {
    private final SelectWorldScreen instance = (SelectWorldScreen) (Object) this;
    @Shadow private WorldSelectionList list;

    @Shadow protected EditBox searchBox;

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void render(GuiGraphics p_282382_, int p_281534_, int p_281859_, float p_283289_, CallbackInfo ci) throws IOException {
//        ci.cancel();
//        this.list.render(p_282382_, p_281534_, p_281859_, p_283289_);
//        VideoPlayer.instance.play();
//        this.searchBox.render(p_282382_, p_281534_, p_281859_, p_283289_);
//        p_282382_.drawCenteredString(instance.font, instance.title, instance.width / 2, 8, 16777215);
//        for (Renderable renderable : instance.renderables) {
//            renderable.render(p_282382_, p_281534_, p_281859_, p_281534_);
//        }
    }
}
