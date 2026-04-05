package net.wzz.forever_love_sword.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.realmsclient.gui.screens.RealmsNotificationsScreen;
import net.minecraft.Util;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.*;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.*;
import net.minecraft.client.renderer.PanoramaRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraftforge.client.gui.ModListScreen;
import net.minecraftforge.client.gui.TitleScreenModUpdateIndicator;
import net.minecraftforge.internal.BrandingControl;
import net.wzz.forever_love_sword.gui.ForeverGuiButton;
import net.wzz.forever_love_sword.menu.VideoPlayer;
import net.wzz.forever_love_sword.util.JavaUtil;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import javax.annotation.Nullable;
import java.io.IOException;
import java.util.Objects;

import static net.minecraft.client.gui.screens.TitleScreen.COPYRIGHT_TEXT;

@Mixin(TitleScreen.class)
public abstract class MixinTitleScreens {
//    @Unique
//    private final TitleScreen wzz_of_toy$titleScreen = (TitleScreen) (Object) this;
//    @Shadow @Final private LogoRenderer logoRenderer;
//    @Shadow @Final private boolean fading;
//    @Shadow private long fadeInStart;
//    @Shadow @Final private PanoramaRenderer panorama;
//    @Shadow @Final private static ResourceLocation PANORAMA_OVERLAY;
//
//    @Shadow protected abstract boolean realmsNotificationsEnabled();
//
//    @Shadow @Nullable private RealmsNotificationsScreen realmsNotificationsScreen;
//    @Shadow @Nullable private SplashRenderer splash;
//    @Shadow @Nullable private TitleScreen.WarningLabel warningLabel;
//
//    @Shadow protected abstract void createDemoMenuOptions(int p_96773_, int p_96774_);
//
//    @Shadow protected abstract void createNormalMenuOptions(int p_96764_, int p_96765_);
//
//    @Inject(method = "init", at = @At("HEAD"), cancellable = true)
//    private void init(CallbackInfo ci) {
//        ci.cancel();
//        if (this.splash == null) {
//            this.splash = wzz_of_toy$titleScreen.minecraft.getSplashManager().getSplash();
//        }
//        int i = wzz_of_toy$titleScreen.font.width(COPYRIGHT_TEXT);
//        int j = wzz_of_toy$titleScreen.width - i - 2;
//        int l = wzz_of_toy$titleScreen.height / 4 + 48;
//        Button modButton = null;
//        if (wzz_of_toy$titleScreen.minecraft.isDemo()) {
//            this.createDemoMenuOptions(l, 24);
//        } else {
//            this.createNormalMenuOptions(l, 24);
//            modButton = (Button)wzz_of_toy$titleScreen.addRenderableWidget(ForeverGuiButton.builder(Component.translatable("fml.menu.mods"), (p_280830_) -> {
//                wzz_of_toy$titleScreen.minecraft.setScreen(new ModListScreen(wzz_of_toy$titleScreen));
//            }).pos(wzz_of_toy$titleScreen.width / 2 - 100, l + 48).size(98, 20).build());
//        }
//
//        wzz_of_toy$titleScreen.modUpdateNotification = TitleScreenModUpdateIndicator.init(wzz_of_toy$titleScreen, modButton);
//        wzz_of_toy$titleScreen.addRenderableWidget(new ImageButton(wzz_of_toy$titleScreen.width / 2 - 124, l + 72 + 12, 20, 20, 0, 106, 20, Button.WIDGETS_LOCATION, 256, 256, (p_280838_) -> {
//            wzz_of_toy$titleScreen.minecraft.setScreen(new LanguageSelectScreen(wzz_of_toy$titleScreen, wzz_of_toy$titleScreen.minecraft.options, wzz_of_toy$titleScreen.minecraft.getLanguageManager()));
//        }, Component.translatable("narrator.button.language")));
//        wzz_of_toy$titleScreen.addRenderableWidget(ForeverGuiButton.builder(Component.translatable("menu.options"), (p_280831_) -> {
//            wzz_of_toy$titleScreen.minecraft.setScreen(new OptionsScreen(wzz_of_toy$titleScreen, wzz_of_toy$titleScreen.minecraft.options));
//        }).bounds(wzz_of_toy$titleScreen.width / 2 - 100, l + 72 + 12, 98, 20).build());
//        wzz_of_toy$titleScreen.addRenderableWidget(ForeverGuiButton.builder(Component.translatable("menu.quit"), (p_280835_) -> {
//            wzz_of_toy$titleScreen.minecraft.stop();
//        }).bounds(wzz_of_toy$titleScreen.width / 2 + 2, l + 72 + 12, 98, 20).build());
//        wzz_of_toy$titleScreen.addRenderableWidget(new ImageButton(wzz_of_toy$titleScreen.width / 2 + 104, l + 72 + 12, 20, 20, 0, 0, 20, Button.ACCESSIBILITY_TEXTURE, 32, 64, (p_280834_) -> {
//            wzz_of_toy$titleScreen.minecraft.setScreen(new AccessibilityOptionsScreen(wzz_of_toy$titleScreen, wzz_of_toy$titleScreen.minecraft.options));
//        }, Component.translatable("narrator.button.accessibility")));
//        wzz_of_toy$titleScreen.addRenderableWidget(new PlainTextButton(j, wzz_of_toy$titleScreen.height - 10, i, 10, COPYRIGHT_TEXT, (p_280834_) -> {
//            wzz_of_toy$titleScreen.minecraft.setScreen(new CreditsAndAttributionScreen(wzz_of_toy$titleScreen));
//        }, wzz_of_toy$titleScreen.font));
//        wzz_of_toy$titleScreen.minecraft.setConnectedToRealms(false);
//        if (this.realmsNotificationsScreen == null) {
//            this.realmsNotificationsScreen = new RealmsNotificationsScreen();
//        }
//        if (this.realmsNotificationsEnabled()) {
//            this.realmsNotificationsScreen.init(wzz_of_toy$titleScreen.minecraft, wzz_of_toy$titleScreen.width, wzz_of_toy$titleScreen.height);
//        }
//        if (!wzz_of_toy$titleScreen.minecraft.is64Bit()) {
//            this.warningLabel = new TitleScreen.WarningLabel(wzz_of_toy$titleScreen.font, MultiLineLabel.create(wzz_of_toy$titleScreen.font, Component.translatable("title.32bit.deprecation"), 350, 2), wzz_of_toy$titleScreen.width / 2, l - 24);
//        }
//    }
//
//    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
//    private void render(GuiGraphics p_282860_, int p_281753_, int p_283539_, float p_282628_, CallbackInfo ci) throws IOException {
//        ci.cancel();
//        float f = this.fading ? (float)(Util.getMillis() - this.fadeInStart) / 1000.0F : 1.0F;
//        this.panorama.render(p_282628_, Mth.clamp(f, 0.0F, 1.0F));
//        RenderSystem.enableBlend();
//        p_282860_.setColor(1.0F, 1.0F, 1.0F, this.fading ? (float)Mth.ceil(Mth.clamp(f, 0.0F, 1.0F)) : 1.0F);
//        p_282860_.blit(PANORAMA_OVERLAY, 0, 0, wzz_of_toy$titleScreen.width, wzz_of_toy$titleScreen.height, 0.0F, 0.0F, 16, 128, 16, 128);
//        p_282860_.setColor(1.0F, 1.0F, 1.0F, 1.0F);
//        float f1 = this.fading ? Mth.clamp(f - 1.0F, 0.0F, 1.0F) : 1.0F;
//        if (VideoPlayer.instance == null) {
//            VideoPlayer instance;
//            instance = new VideoPlayer("forever_video.json");
//            VideoPlayer.instance = instance;
//            VideoPlayer.instance.loadFramesFromJson();
//        }
//        for (Renderable renderable : wzz_of_toy$titleScreen.renderables) {
//            renderable.render(p_282860_, p_281753_, p_283539_, p_282628_);
//        }
//        VideoPlayer.instance.play();
//        this.logoRenderer.renderLogo(p_282860_, wzz_of_toy$titleScreen.width, f1);
//        if (!JavaUtil.playSound) {
//            JavaUtil.playSound = true;
//            JavaUtil.extractFileFromJar("/music.wav","music.wav");
//            JavaUtil.playSound("music.wav");
//        }
//        int i = Mth.ceil(f1 * 255.0F) << 24;
//        if ((i & -67108864) != 0) {
//            if (this.warningLabel != null) {
//                this.warningLabel.render(p_282860_, i);
//            }
//            //ForgeHooksClient.renderMainMenu(wzz_of_toy$titleScreen, p_282860_, warningLabel.font, wzz_of_toy$titleScreen.width, wzz_of_toy$titleScreen.height, i);
//            if (this.splash != null) {
//                this.splash.render(p_282860_, wzz_of_toy$titleScreen.width, wzz_of_toy$titleScreen.font, i);
//            }
////            BrandingControl.forEachLine(true, true, (brdline, brd) -> {
////                Font var10001 = wzz_of_toy$titleScreen.font;
////                int var10004 = wzz_of_toy$titleScreen.height;
////                int var10006 = brdline;
////                Objects.requireNonNull(wzz_of_toy$titleScreen.font);
////                p_282860_.drawString(var10001, brd, 2, var10004 - (10 + var10006 * (9 + 1)), 16777215 | i);
////            });
////            BrandingControl.forEachAboveCopyrightLine((brdline, brd) -> {
////                Font var10001 = wzz_of_toy$titleScreen.font;
////                int var10003 = wzz_of_toy$titleScreen.width - wzz_of_toy$titleScreen.font.width(brd);
////                int var10004 = wzz_of_toy$titleScreen.height;
////                int var10006 = brdline + 1;
////                Objects.requireNonNull(wzz_of_toy$titleScreen.font);
////                p_282860_.drawString(var10001, brd, var10003, var10004 - (10 + var10006 * (9 + 1)), 16777215 | i);
////            });
//            for (GuiEventListener guieventlistener : wzz_of_toy$titleScreen.children()) {
//                if (guieventlistener instanceof AbstractWidget) {
//                    ((AbstractWidget) guieventlistener).setAlpha(f1);
//                }
//            }
//            if (this.realmsNotificationsEnabled() && f1 >= 1.0F) {
//                RenderSystem.enableDepthTest();
//                if (this.realmsNotificationsScreen != null) {
//                    this.realmsNotificationsScreen.render(p_282860_, p_281753_, p_283539_, p_282628_);
//                }
//            }
//            if (f1 >= 1.0F) {
//                wzz_of_toy$titleScreen.modUpdateNotification.render(p_282860_, p_281753_, p_283539_, p_282628_);
//            }
//        }
//    }
}


