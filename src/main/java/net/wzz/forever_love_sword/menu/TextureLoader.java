package net.wzz.forever_love_sword.menu;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Map;

public class TextureLoader {
    private static final Map<String, Integer> textureCache = new HashMap<>();
    private static final IntBuffer widthBuffer = MemoryStack.stackMallocInt(1);
    private static final IntBuffer heightBuffer = MemoryStack.stackMallocInt(1);
    private static final IntBuffer channelsBuffer = MemoryStack.stackMallocInt(1);

    public static int loadTexture(String filePath) {
        if (textureCache.containsKey(filePath)) {
            return textureCache.get(filePath);
        }
        try (MemoryStack ignored = MemoryStack.stackPush()) {
            ByteBuffer image = STBImage.stbi_load(filePath, widthBuffer, heightBuffer, channelsBuffer, 4);
            if (image == null) {
                throw new RuntimeException("Failed to load image: " + STBImage.stbi_failure_reason());
            }
            int textureId = GL11.glGenTextures();
            GL11.glBindTexture(GL11.GL_TEXTURE_2D, textureId);
            GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, GL11.GL_RGBA, widthBuffer.get(0), heightBuffer.get(0), 0, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, image);
            GL30.glGenerateMipmap(GL11.GL_TEXTURE_2D);
            STBImage.stbi_image_free(image);
            textureCache.put(filePath, textureId);
            return textureId;
        }
    }
}
