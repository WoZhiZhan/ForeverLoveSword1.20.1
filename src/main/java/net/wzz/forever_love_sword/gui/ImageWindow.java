//package net.wzz.forever_love_sword.gui;
//
//import com.sun.jna.Native;
//import com.sun.jna.platform.win32.User32;
//import com.sun.jna.platform.win32.WinDef;
//
//import javax.imageio.ImageIO;
//import javax.swing.*;
//import java.awt.*;
//import java.io.IOException;
//import java.io.InputStream;
//
//public class ImageWindow {
//
//    private JFrame window;
//    private JPanel contentPane;
//    private int x, y, width, height;
//
//    public ImageWindow() throws IOException {
//        window = new JFrame();
//        window.setUndecorated(true);
//        contentPane = new JPanel();
//        WinDef.RECT rect;
//        rect = getMinecraftWindowRect();
//        if (rect == null) {
//            JOptionPane.showMessageDialog(null, "No Minecraft window found", "Error", JOptionPane.ERROR_MESSAGE);
//            return;
//        }
//        if (x == 0 && y == 0 && width == 0 && height == 0) {
//            x = rect.left + 8;
//            y = rect.top + 26;
//            width = rect.right - rect.left - 16;
//            height = rect.bottom - rect.top - 26;
//        }
//        contentPane.setPreferredSize(new Dimension(width, height));
//        InputStream imageStream = getClass().getResourceAsStream("/death.png");
//        if (imageStream == null) {
//            JOptionPane.showMessageDialog(null, "Image not found", "Error", JOptionPane.ERROR_MESSAGE);
//            return;
//        }
//        ImageIcon imageIcon = new ImageIcon(ImageIO.read(imageStream));
//        JLabel imageLabel = new JLabel(imageIcon);
//        contentPane.add(imageLabel, BorderLayout.CENTER);
//        window.setContentPane(contentPane);
//        window.setLocation(x, y);
//        window.pack();
//        window.setVisible(true);
//        window.setAlwaysOnTop(true);
//        //WindowUtils.setWindowAlwaysOnTop(WindowUtils.getMainWindowHandle(),true);
//        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        window.setOpacity(0.9f);
//        Thread thread = new Thread(() -> {
//            while (true) {
//                WinDef.RECT newRect = getMinecraftWindowRect();
//                if (newRect != null) {
//                    int newX = newRect.left + 8;
//                    int newY = newRect.top + 26;
//                    int newWidth = newRect.right - newRect.left - 16;
//                    int newHeight = newRect.bottom - newRect.top - 26;
//                    if (newX != x || newY != y || newWidth != width || newHeight != height) {
//                        x = newX;
//                        y = newY;
//                        width = newWidth;
//                        height = newHeight;
//                        SwingUtilities.invokeLater(() -> {
//                            window.setLocation(x, y);
//                            contentPane.setPreferredSize(new Dimension(width, height));
//                            contentPane.add(imageLabel, BorderLayout.CENTER);
//                            window.setAlwaysOnTop(true);
//                            window.pack();
//                        });
//                    }
//                } else {
//                    System.exit(1);
//                }
//                try {
//                    Thread.sleep(30);
//                } catch (InterruptedException e) {
//                    e.printStackTrace();
//                }
//            }
//        });
//        thread.start();
//    }
//
//    public static void start() {
//        SwingUtilities.invokeLater(() -> {
//            try {
//                ImageWindow imageWindow = new ImageWindow();
//            } catch (IOException e) {
//                e.printStackTrace();
//            }
//        });
//    }
//
//    public static boolean isMinecraftWindow(String wText) {
//        return !wText.contains("zip") && !wText.contains("rar") && !wText.contains("7z") && !wText.contains("属性") && !wText.contains("压缩") && !wText.contains(".py") && !wText.contains(".java") && !wText.contains(".cpp") && !wText.contains(".dll") &&
//                !wText.contains("记事本") && !wText.contains(".minecraft") && !wText.contains("剑.") && !wText.contains("/minecraft") && !wText.contains("minecraft/") && !wText.contains("\\minecraft") && !wText.contains("minecraft\\") && !wText.contains(".mc") && !wText.contains(".Mc")
//                && (wText.contains("Minecraft") || wText.contains("minecraft") || wText.contains("mc") || wText.contains("Mc") || wText.contains("剑"));
//    }
//
//    public static WinDef.RECT getMinecraftWindowRect() {
//        User32 user32 = User32.INSTANCE;
//        WinDef.HWND hwnd = user32.GetWindow(User32.INSTANCE.GetDesktopWindow(), new WinDef.DWORD(User32.GW_CHILD));
//        while (hwnd != null) {
//            char[] windowText = new char[512];
//            User32.INSTANCE.GetWindowText(hwnd, windowText, 512);
//            String wText = Native.toString(windowText);
//            if (isMinecraftWindow(wText)) {
//                WinDef.RECT rect = new WinDef.RECT();
//                user32.GetWindowRect(hwnd, rect);
//                return rect;
//            }
//            hwnd = user32.GetWindow(hwnd, new WinDef.DWORD(User32.GW_HWNDNEXT));
//        }
//        return null;
//    }
//}
