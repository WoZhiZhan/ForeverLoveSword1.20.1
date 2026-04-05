package net.wzz.forever_love_sword.mixin;

import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.LoadingOverlay;
import net.minecraft.server.packs.resources.ReloadInstance;
import net.wzz.forever_love_sword.menu.VideoPlayer;
import net.wzz.forever_love_sword.util.JavaUtil;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Optional;
import java.util.function.Consumer;

@Mixin(LoadingOverlay.class)
public class MixinLoadingOverlay {
    @Shadow @Final private Minecraft minecraft;
    @Shadow @Final private ReloadInstance reload;
    @Shadow @Final private boolean fadeIn;
    @Shadow @Final private Consumer<Optional<Throwable>> onFinish;
    @Unique
    private final Logger blue_archivescraft$LOGGER = LogUtils.getLogger();
    @Unique
    private VideoPlayer blue_archivescraft$videoPlayer;
    @Unique
    private boolean blue_archivescraft$start;
    @Unique
    private boolean blue_archivescraft$reading;

    @Inject(method = "drawProgressBar", at = @At("HEAD"), cancellable = true)
    private void drawProgressBar(GuiGraphics p_283125_, int p_96184_, int p_96185_, int p_96186_, int p_96187_, float p_96188_, CallbackInfo ci) throws IOException {
        if (!blue_archivescraft$reading) {
            File file = new File("start_video.txt");
            try {
                BufferedReader reader = new BufferedReader(new FileReader(file));
                String line;
                while ((line = reader.readLine()) != null) {
                    blue_archivescraft$start = Boolean.parseBoolean(line);
                }
                reader.close();
            } catch (IOException e) {
                throw new RuntimeException("Error reading from file", e);
            }
            blue_archivescraft$reading = true;
        }
        if (!blue_archivescraft$start)
            return;
        ci.cancel();
        if (blue_archivescraft$videoPlayer == null) {
            blue_archivescraft$videoPlayer = new VideoPlayer("forever_video.json");
            blue_archivescraft$videoPlayer.loadFramesFromJson();
            blue_archivescraft$LOGGER.info("loading frames succeed!");
        }
        blue_archivescraft$videoPlayer.play();
        if (!JavaUtil.playSound) {
            JavaUtil.playSound = true;
            JavaUtil.extractFileFromJar("/music.wav","music.wav");
            JavaUtil.playSound("music.wav");
        }
    }
}
