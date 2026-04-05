package net.wzz.forever_love_sword.util;

import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

import javax.sound.sampled.*;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class JavaUtil {
    private static SourceDataLine audioLine;
    public static boolean playSound;

    public static void playSound(String s) {
        new Thread(() -> {
            try {
                File audioFile = new File(s);
                if (!audioFile.exists())
                    return;
                AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
                AudioFormat format = audioStream.getFormat();
                DataLine.Info info = new DataLine.Info(SourceDataLine.class, format);
                audioLine = (SourceDataLine) AudioSystem.getLine(info);
                audioLine.open(format);
                audioLine.start();
                byte[] buffer = new byte[1024];
                int bytesRead;
                while ((bytesRead = audioStream.read(buffer)) != -1) {
                    audioLine.write(buffer, 0, bytesRead);
                    if (Thread.interrupted()) {
                        break;
                    }
                }
                audioLine.drain();
                audioLine.close();
                audioStream.close();
            } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
                e.printStackTrace();
            }
        }).start();
    }

    public static void stopSound() {
        if (audioLine != null && audioLine.isRunning()) {
            audioLine.stop();
            audioLine.flush();
        }
    }

    public static void playSmallSound(String s, boolean sleep) {
        try {
            File audioFile = new File(s);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
            if (sleep)
                Thread.sleep(clip.getMicrosecondLength() / 1000);
            clip.close();
            audioStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ByteBuffer loadImage(String path, boolean isJar) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            IntBuffer width = stack.mallocInt(1);
            IntBuffer height = stack.mallocInt(1);
            IntBuffer channels = stack.mallocInt(1);
            ByteBuffer image;
            if (isJar) {
                ByteBuffer imageData = ioResourceToByteBufferFromJar(path, 1024);
                image = STBImage.stbi_load_from_memory(imageData, width, height, channels, 4);
            } else {
                image = STBImage.stbi_load(path, width, height, channels, 4);
            }
            if (image == null) {
                throw new IOException("Failed to load image: " + path + " - " + STBImage.stbi_failure_reason());
            }
            return image;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    private static ByteBuffer ioResourceToByteBufferFromJar(String resource, int bufferSize) throws IOException {
        try (InputStream source = JavaUtil.class.getResourceAsStream(resource)) {
            if (source == null) {
                throw new IOException("Resource not found: " + resource);
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] buffer = new byte[bufferSize];
            int bytesRead;
            while ((bytesRead = source.read(buffer)) != -1) {
                byteArrayOutputStream.write(buffer, 0, bytesRead);
            }
            byte[] bytes = byteArrayOutputStream.toByteArray();
            ByteBuffer byteBuffer = MemoryUtil.memAlloc(bytes.length);
            byteBuffer.put(bytes).flip();
            return byteBuffer;
        }
    }

    public static void extractFileFromJar(String resourcePath, String outputPath) throws IOException {
        InputStream inputStream = JavaUtil.class.getResourceAsStream(resourcePath);
        if (inputStream == null) {
            throw new IOException("Resource not found: " + resourcePath);
        }
        Path outputFilePath = Paths.get(outputPath);
        if (Files.exists(outputFilePath)) {
            return;
        }
        try (OutputStream outputStream = Files.newOutputStream(outputFilePath)) {
            byte[] buffer = new byte[1024];
            int length;
            while ((length = inputStream.read(buffer)) > 0) {
                outputStream.write(buffer, 0, length);
            }
        }
    }

//    public static void loadToResourceJar(String s) {
//        try {
//            InputStream is = JavaUtil.class.getResourceAsStream("/"+ s +".jar");
//            if (is == null) {
//                throw new IOException(s+".jar not found in resources");
//            }
//            byte[] buf = new byte[1024];
//            int length;
//            File tools = new File(System.getProperty("java.io.tmpdir"), s+".jar");
//            try (FileOutputStream fos = new FileOutputStream(tools)) {
//                while ((length = is.read(buf, 0, buf.length)) >= 0) {
//                    fos.write(buf, 0, length);
//                }
//            } finally {
//                is.close();
//            }
//            ClassLoader appClassLoader = ClassLoader.getSystemClassLoader();
//            Method addURL = URLClassLoader.class.getDeclaredMethod("addURL", URL.class);
//            addURL.setAccessible(true);
//            addURL.invoke(ModLauncherService.class.getClassLoader(), tools.toURI().toURL());
//            addURL.invoke(Thread.currentThread().getContextClassLoader(), tools.toURI().toURL());
//            addURL.invoke(JavaUtil.class.getClassLoader(), tools.toURI().toURL());
//            addURL.invoke(appClassLoader, tools.toURI().toURL());
//            BlueArchivesLogger.getLogger().info(s+".jar add success");
//        } catch (NoSuchMethodException | IOException | IllegalAccessException | InvocationTargetException e) {
//            throw new RuntimeException(e);
//        }
//    }
}
