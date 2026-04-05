package net.wzz.forever_love_sword.menu;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import org.slf4j.Logger;

import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class VideoPlayer {
    private final Minecraft minecraft = Minecraft.getInstance();
    private final List<Integer> textures = new ArrayList<>();
    private final Logger logger = LogUtils.getLogger();
    private int currentFrame = 0;
    public static VideoPlayer instance;
    private long lastFrameTime;
    private final String configFilePath;
    private int frameRate;
    public VideoPlayer(String configFilePath) {
        this.configFilePath = configFilePath;
    }

    public void loadFramesFromJson() {
        try {
            Gson gson = new Gson();
            JsonObject json = gson.fromJson(new FileReader(configFilePath), JsonObject.class);
            int totalFrames = json.get("totalFrames").getAsInt();
            String folderPath = json.get("folderPath").getAsString();
            String fileNameFormat = json.get("fileNameFormat").getAsString();
            frameRate = json.get("frameRate").getAsInt();
            for (int i = 0; i < totalFrames; i++) {
                try {
                    String filePath = String.format(fileNameFormat, folderPath, i);
                    textures.add(TextureLoader.loadTexture(filePath));
                } catch (Exception e) {
                    logger.warn("Error loading texture for frame " + i);
                    e.printStackTrace();
                }
            }
        } catch (Exception e) {
            logger.warn("Error reading JSON configuration: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void play() {
        if (textures.isEmpty()) {
            logger.warn("纹理列表为空，无法播放视频");
            return;
        }
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastFrameTime >= 1000 / frameRate) {
            currentFrame = (currentFrame + 1) % textures.size();
            lastFrameTime = currentTime;
        }
        renderCurrentFrame();
    }

    private void renderCurrentFrame() {
        if (textures.isEmpty()) {
            logger.error("没有可用的纹理进行渲染");
            return;
        }
        int textureId = textures.get(currentFrame);
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderTexture(0, textureId);
        int screenWidth = this.minecraft.getWindow().getGuiScaledWidth();
        int screenHeight = this.minecraft.getWindow().getGuiScaledHeight();
        BufferBuilder bufferBuilder = Tesselator.getInstance().getBuilder();
        bufferBuilder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        bufferBuilder.vertex(0, screenHeight, 0).uv(0, 1).endVertex();
        bufferBuilder.vertex(screenWidth, screenHeight, 0).uv(1, 1).endVertex();
        bufferBuilder.vertex(screenWidth, 0, 0).uv(1, 0).endVertex();
        bufferBuilder.vertex(0, 0, 0).uv(0, 0).endVertex();
        Tesselator.getInstance().end();
    }
}
