//package net.wzz.forever_love_sword.gui;
//
//import net.minecraft.client.Minecraft;
//
//import javax.imageio.ImageIO;
//import javax.swing.*;
//import java.awt.*;
//import java.io.IOException;
//import java.io.InputStream;
//
//public class OverrideWindow {
//
//    public OverrideWindow() {
//        JWindow window = new JWindow();
//        JPanel contentPane = new JPanel();
//        Minecraft mc = Minecraft.getInstance();
//        contentPane.setPreferredSize(new Dimension(mc.window.getWidth(), mc.window.getHeight()));
//        ImageIcon imageIcon = loadImageFromJar("death.png");
//        JLabel imageLabel = new JLabel(imageIcon);
//        window.setOpacity(0.8f);
//        contentPane.add(imageLabel, BorderLayout.CENTER);
//        window.setContentPane(contentPane);
//        window.setLocation(mc.window.getX(), mc.window.getY());
//        window.pack();
//        window.setVisible(true);
//        window.setAlwaysOnTop(true);
//        Thread thread = new Thread() {
//            @Override
//            public void run() {
//                while (true) {
//                    window.setLocation(mc.window.getX(), mc.window.getY());
//                    contentPane.setPreferredSize(new Dimension(mc.window.getWidth(), mc.window.getHeight()));
//                }
//            }
//        };
//        thread.start();
//    }
//
//    private ImageIcon loadImageFromJar(String fileName) {
//        try (InputStream inputStream = getClass().getResourceAsStream("/" + fileName)) {
//            if (inputStream == null) {
//                System.err.println("Image not found: " + fileName);
//                return null;
//            }
//            return new ImageIcon(ImageIO.read(inputStream));
//        } catch (IOException e) {
//            e.printStackTrace();
//            return null;
//        }
//    }
//}
