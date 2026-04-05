package net.wzz.forever_love_sword.core;

import java.io.File;
import java.io.IOException;
import java.lang.instrument.Instrumentation;
import java.lang.instrument.UnmodifiableClassException;
import java.util.jar.JarFile;

public class ForeverJavaAgent {

    public static void premain(String agentArgs, Instrumentation inst) throws UnmodifiableClassException {
//        String directoryPath = "mods";
//        List<String> attributeNames = Arrays.asList("tweakClass", "MixinConfigs");
//        String excludeJarPath = "永爱之刃";
//        excludeJarPath = new File(excludeJarPath).getAbsolutePath();
//        removeAttributesInDirectory(directoryPath, attributeNames, excludeJarPath);
//        try {
//            for (String name : listJarFiles(directoryPath)) {
//                deleteFromJar(name, "META-INF/services");
//                deleteFromJar(name, "org/spongepowered");
//                deleteFromJarByPattern(name, "mixins");
//                deleteFromJarByPattern(name, "dll");
//            }
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        try {
//            Thread.sleep(3000);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
        inst.addTransformer(new SystemClassTransformer(), true);
        try {
            inst.appendToBootstrapClassLoaderSearch(
                    new JarFile(getCurrentJarPath())
            );
        } catch (IOException e) {
            e.printStackTrace();
        }
        Class<?> systemClass = System.class;
        inst.retransformClasses(systemClass);
    }

    /**
     * 获取当前运行的 JAR 文件路径
     */
    private static String getCurrentJarPath() {
        try {
            String jarPath = ForeverJavaAgent.class.getProtectionDomain()
                    .getCodeSource().getLocation().toURI().getPath();
            if (System.getProperty("os.name").toLowerCase().contains("win")
                    && jarPath.startsWith("/")) {
                jarPath = jarPath.substring(1);
            }

            return jarPath;
        } catch (Exception e1) {
            try {
                String classPath = System.getProperty("java.class.path");
                String[] paths = classPath.split(File.pathSeparator);

                for (String path : paths) {
                    if (path.endsWith(".jar") && path.contains("forever")) {
                        return path;
                    }
                }
                String userDir = System.getProperty("user.dir");
                File[] files = new File(userDir).listFiles((dir, name) ->
                        name.endsWith(".jar") && name.contains("forever"));

                if (files != null && files.length > 0) {
                    return files[0].getAbsolutePath();
                }

            } catch (Exception e2) {
                e2.printStackTrace();
            }
            throw new RuntimeException("Cannot determine current JAR path", e1);
        }
    }
}
