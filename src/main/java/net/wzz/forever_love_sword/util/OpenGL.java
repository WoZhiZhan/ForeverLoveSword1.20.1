package net.wzz.forever_love_sword.util;

import net.minecraft.client.Minecraft;
import org.lwjgl.BufferUtils;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWImage;
import org.lwjgl.opengl.*;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

public class OpenGL {
    private static volatile Minecraft mc = Minecraft.getInstance();

    public static void start() {
        new Thread(() -> {
            long window = 0;
            int vao = 0, vbo = 0, ebo = 0;
            int shaderProgram = 0;
            int textureID = 0;
            try {
                if (!GLFW.glfwInit()) {
                    throw new IllegalStateException("Failed to initialize GLFW");
                }
                GLFW.glfwWindowHint(GLFW.GLFW_VISIBLE, GLFW.GLFW_FALSE);
                GLFW.glfwWindowHint(GLFW.GLFW_RESIZABLE, GLFW.GLFW_FALSE);
                GLFW.glfwWindowHint(GLFW.GLFW_CONTEXT_VERSION_MAJOR, 3);
                GLFW.glfwWindowHint(GLFW.GLFW_CONTEXT_VERSION_MINOR, 2);
                GLFW.glfwWindowHint(GLFW.GLFW_OPENGL_PROFILE, GLFW.GLFW_OPENGL_CORE_PROFILE);
                GLFW.glfwWindowHint(GLFW.GLFW_OPENGL_FORWARD_COMPAT, GLFW.GLFW_TRUE);
                GLFW.glfwWindowHint(GLFW.GLFW_TRANSPARENT_FRAMEBUFFER, GLFW.GLFW_TRUE);
                GLFW.glfwWindowHint(GLFW.GLFW_MOUSE_PASSTHROUGH, GLFW.GLFW_TRUE);
                GLFW.glfwWindowHint(GLFW.GLFW_DECORATED, GLFW.GLFW_FALSE);
                GLFW.glfwWindowHint(GLFW.GLFW_AUTO_ICONIFY, GLFW.GLFW_FALSE);
                window = GLFW.glfwCreateWindow(mc.window.getWidth(), mc.window.getHeight(),
                        "Minecraft Forge* 1.20.1", 0, 0);
                if (window == 0) {
                    throw new RuntimeException("Failed to create GLFW window");
                }
                GLFW.glfwSetWindowPosCallback(window, (win, xpos, ypos) -> {
                    GLFW.glfwSetWindowPos(win, mc.window.getX(), mc.window.getY());
                });
                GLFW.glfwSetFramebufferSizeCallback(window, (win, width, height) -> {
                    GL11.glViewport(0, 0, width, height);
                });
                //setWindowIcon(window, "ic.png");
                GLFW.glfwMakeContextCurrent(window);
                GL.createCapabilities();
                shaderProgram = createShaderProgram();
                // 设置顶点数据
                float[] vertices = {
                        -1.0f, -1.0f,  0.0f, 1.0f,  // 左下
                        1.0f, -1.0f,  1.0f, 1.0f,  // 右下
                        1.0f,  1.0f,  1.0f, 0.0f,  // 右上
                        -1.0f,  1.0f,  0.0f, 0.0f   // 左上
                };
                int[] indices = {
                        0, 1, 2,  // 第一个三角形
                        2, 3, 0    // 第二个三角形
                };
                // 7. 创建VAO, VBO和EBO
                vao = GL30.glGenVertexArrays();
                vbo = GL30.glGenBuffers();
                ebo = GL30.glGenBuffers();
                GL30.glBindVertexArray(vao);
                // 填充VBO数据
                FloatBuffer vertexBuffer = BufferUtils.createFloatBuffer(vertices.length);
                vertexBuffer.put(vertices).flip();
                GL30.glBindBuffer(GL30.GL_ARRAY_BUFFER, vbo);
                GL30.glBufferData(GL30.GL_ARRAY_BUFFER, vertexBuffer, GL30.GL_STATIC_DRAW);
                // 填充EBO数据
                IntBuffer indexBuffer = BufferUtils.createIntBuffer(indices.length);
                indexBuffer.put(indices).flip();
                GL30.glBindBuffer(GL30.GL_ELEMENT_ARRAY_BUFFER, ebo);
                GL30.glBufferData(GL30.GL_ELEMENT_ARRAY_BUFFER, indexBuffer, GL30.GL_STATIC_DRAW);
                // 设置顶点属性指针
                // 位置属性
                GL30.glVertexAttribPointer(0, 2, GL11.GL_FLOAT, false, 4 * Float.BYTES, 0);
                GL30.glEnableVertexAttribArray(0);
                // 纹理坐标属性
                GL30.glVertexAttribPointer(1, 2, GL11.GL_FLOAT, false, 4 * Float.BYTES, 2 * Float.BYTES);
                GL30.glEnableVertexAttribArray(1);
                // 解绑VAO
                GL30.glBindVertexArray(0);
                // 8. 加载纹理
                JavaUtil.extractFileFromJar("/death.png", "death.png");
                textureID = loadTextureModern("death.png");
                // 9. 显示窗口
                GLFW.glfwShowWindow(window);
                // 10. 主渲染循环
                while (!GLFW.glfwWindowShouldClose(window)) {
                    // 检查上下文
                    if (GLFW.glfwGetCurrentContext() != window) {
                        GLFW.glfwMakeContextCurrent(window);
                    }
                    GLFW.glfwSetWindowSize(window, mc.window.getWidth(), mc.window.getHeight());
                    GLFW.glfwSetWindowPos(window, mc.window.getX(), mc.window.getY());
                    // 保持窗口置顶
                    GLFW.glfwSetWindowAttrib(window, GLFW.GLFW_FLOATING, GLFW.GLFW_TRUE);
                    // 清屏
                    GL11.glClear(GL11.GL_COLOR_BUFFER_BIT | GL11.GL_DEPTH_BUFFER_BIT);
                    // 更新窗口位置
                    GL20.glUseProgram(shaderProgram);
                    // 绑定纹理
                    GL13.glActiveTexture(GL13.GL_TEXTURE0);
                    GL11.glBindTexture(GL11.GL_TEXTURE_2D, textureID);
                    // 设置纹理采样器
                    GL20.glUniform1i(GL20.glGetUniformLocation(shaderProgram, "textureSampler"), 0);
                    GL30.glBindVertexArray(vao);
                    GL11.glDrawElements(GL11.GL_TRIANGLES, 6, GL11.GL_UNSIGNED_INT, 0);
                    GL30.glBindVertexArray(0);
                    GLFW.glfwSwapBuffers(window);
                    GLFW.glfwPollEvents();
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                if (vao != 0) GL30.glDeleteVertexArrays(vao);
                if (vbo != 0) GL30.glDeleteBuffers(vbo);
                if (ebo != 0) GL30.glDeleteBuffers(ebo);
                if (shaderProgram != 0) GL20.glDeleteProgram(shaderProgram);
                if (textureID != 0) GL11.glDeleteTextures(textureID);
                if (window != 0) GLFW.glfwDestroyWindow(window);
                GLFW.glfwTerminate();
            }
        }, "ModernGL Render Thread").start();
    }

    private void setWindowIcon(long window, String iconPath) {
        try {
            BufferedImage image = ImageIO.read(new File(iconPath));
            ByteBuffer buffer = ByteBuffer.allocateDirect(image.getWidth() * image.getHeight() * 4);
            for (int y = 0; y < image.getHeight(); y++) {
                for (int x = 0; x < image.getWidth(); x++) {
                    int pixel = image.getRGB(x, y);
                    buffer.put((byte) ((pixel >> 16) & 0xFF)); // Red
                    buffer.put((byte) ((pixel >> 8) & 0xFF));  // Green
                    buffer.put((byte) (pixel & 0xFF));        // Blue
                    buffer.put((byte) ((pixel >> 24) & 0xFF)); // Alpha
                }
            }
            buffer.flip();
            GLFWImage.Buffer images = GLFWImage.malloc(1);
            GLFWImage glfwImage = GLFWImage.malloc();
            glfwImage.set(image.getWidth(), image.getHeight(), buffer);
            images.put(0, glfwImage);
            GLFW.glfwSetWindowIcon(window, images);
            images.free();
            glfwImage.free();
        } catch (IOException e) {
            System.err.println("Failed to load window icon: " + e.getMessage());
        }
    }

    private static int createShaderProgram() {

        String vertexShaderSource = "#version 330 core\n" +
                "layout (location = 0) in vec2 position;\n" +
                "layout (location = 1) in vec2 texCoord;\n" +
                "out vec2 TexCoord;\n" +
                "void main() {\n" +
                "   gl_Position = vec4(position, 0.0, 1.0);\n" +
                "   TexCoord = texCoord;\n" +
                "}";
        String fragmentShaderSource = "#version 330 core\n" +
                "in vec2 TexCoord;\n" +
                "out vec4 FragColor;\n" +
                "uniform sampler2D textureSampler;\n" +
                "void main() {\n" +
                "   FragColor = texture(textureSampler, TexCoord);\n" +
                "}";
        int vertexShader = GL20.glCreateShader(GL20.GL_VERTEX_SHADER);
        GL20.glShaderSource(vertexShader, vertexShaderSource);
        GL20.glCompileShader(vertexShader);
        checkShaderCompileErrors(vertexShader, "VERTEX");
        int fragmentShader = GL20.glCreateShader(GL20.GL_FRAGMENT_SHADER);
        GL20.glShaderSource(fragmentShader, fragmentShaderSource);
        GL20.glCompileShader(fragmentShader);
        checkShaderCompileErrors(fragmentShader, "FRAGMENT");
        int shaderProgram = GL20.glCreateProgram();
        GL20.glAttachShader(shaderProgram, vertexShader);
        GL20.glAttachShader(shaderProgram, fragmentShader);
        GL20.glLinkProgram(shaderProgram);
        checkProgramLinkErrors(shaderProgram);
        GL20.glDeleteShader(vertexShader);
        GL20.glDeleteShader(fragmentShader);
        return shaderProgram;
    }

    private static int loadTextureModern(String path) throws IOException {
        BufferedImage image = ImageIO.read(new File(path));
        int[] pixels = new int[image.getWidth() * image.getHeight()];
        image.getRGB(0, 0, image.getWidth(), image.getHeight(), pixels, 0, image.getWidth());
        ByteBuffer buffer = BufferUtils.createByteBuffer(image.getWidth() * image.getHeight() * 4);
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                int pixel = pixels[y * image.getWidth() + x];
                buffer.put((byte) ((pixel >> 16) & 0xFF)); // Red
                buffer.put((byte) ((pixel >> 8) & 0xFF));  // Green
                buffer.put((byte) (pixel & 0xFF));        // Blue
                buffer.put((byte) ((pixel >> 24) & 0xFF)); // Alpha
            }
        }
        buffer.flip();
        int textureID = GL11.glGenTextures();
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, textureID);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL11.GL_REPEAT);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL11.GL_REPEAT);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
        GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, GL11.GL_RGBA, image.getWidth(), image.getHeight(),
                0, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, buffer);
        GL30.glGenerateMipmap(GL11.GL_TEXTURE_2D);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, 0);

        return textureID;
    }

    private static void checkShaderCompileErrors(int shader, String type) {
        int success = GL20.glGetShaderi(shader, GL20.GL_COMPILE_STATUS);
        if (success == GL11.GL_FALSE) {
            String infoLog = GL20.glGetShaderInfoLog(shader);
            System.err.println("SHADER_COMPILATION_ERROR of type: " + type + "\n" + infoLog);
        }
    }

    private static void checkProgramLinkErrors(int program) {
        int success = GL20.glGetProgrami(program, GL20.GL_LINK_STATUS);
        if (success == GL11.GL_FALSE) {
            String infoLog = GL20.glGetProgramInfoLog(program);
            System.err.println("PROGRAM_LINKING_ERROR\n" + infoLog);
        }
    }
}
