package net.wzz.forever_love_sword.util;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class SimpleLogger {
    // 日志级别
    public enum Level {
        DEBUG, INFO, WARN, ERROR
    }

    // 配置项
    private static final String LOG_DIR = "forever_logs";
    private static final String LOG_PREFIX = "forever_log";
    private static final String LOG_SUFFIX = ".log";
    private static final String ZIP_SUFFIX = ".zip";
    private static final int MAX_FILE_SIZE_KB = 9182; // 9MB
    private static final Level MIN_LOG_LEVEL = Level.DEBUG;

    // 状态控制
    private static final AtomicBoolean initialized = new AtomicBoolean(false);
    private static final AtomicBoolean running = new AtomicBoolean(true);
    private static final ConcurrentLinkedQueue<String> logQueue = new ConcurrentLinkedQueue<>();
    private static volatile PrintWriter currentWriter;
    private static volatile long currentFileSize;
    private static volatile String currentLogFile;

    static {
        initialize();
    }

    private static synchronized void initialize() {
        if (initialized.compareAndSet(false, true)) {
            // 确保日志目录存在
            new File(LOG_DIR).mkdirs();

            // 检查是否是第二次启动，如果是则压缩旧日志
            compressOldLogsOnSecondStart();

            // 启动日志写入线程
            Thread writerThread = new Thread(SimpleLogger::writeLogs);
            writerThread.setName("BlueLogger-Writer");
            writerThread.setDaemon(true);
            writerThread.start();

            // 添加关闭钩子
            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                running.set(false);
                try {
                    writerThread.join(1000);
                } catch (InterruptedException ignored) {}
                closeWriter();
            }));
        }
    }

    // 检查是否是第二次启动并压缩旧日志
    private static void compressOldLogsOnSecondStart() {
        File logDir = new File(LOG_DIR);
        File[] logFiles = logDir.listFiles((dir, name) ->
                name.startsWith(LOG_PREFIX) && name.endsWith(LOG_SUFFIX));

        if (logFiles != null && logFiles.length > 0) {
            // 创建ZIP文件名（使用当前时间戳）
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss");
            String zipFileName = LOG_DIR + File.separator + "archive_" + dateFormat.format(new Date()) + ZIP_SUFFIX;

            try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zipFileName))) {
                for (File logFile : logFiles) {
                    // 添加日志文件到ZIP
                    ZipEntry zipEntry = new ZipEntry(logFile.getName());
                    zos.putNextEntry(zipEntry);

                    Files.copy(logFile.toPath(), zos);
                    zos.closeEntry();

                    // 删除原日志文件
                    logFile.delete();
                }
            } catch (IOException e) {
                System.err.println("Failed to compress old logs: " + e.getMessage());
            }
        }
    }

    // 获取当前日志文件名
    private static String getCurrentLogFileName() {
        return LOG_DIR + File.separator + LOG_PREFIX + LOG_SUFFIX;
    }

    // 初始化写入器
    private static synchronized void initWriter() throws IOException {
        if (currentWriter == null) {
            currentLogFile = getCurrentLogFileName();
            currentWriter = new PrintWriter(new BufferedWriter(new FileWriter(currentLogFile, true)), true);
            currentFileSize = new File(currentLogFile).length();
        }
    }

    // 关闭当前写入器
    private static synchronized void closeWriter() {
        if (currentWriter != null) {
            try {
                currentWriter.close();
            } catch (Exception e) {
                System.err.println("Failed to close log writer: " + e.getMessage());
            }
            currentWriter = null;
        }
    }

    // 检查并滚动日志文件
    private static synchronized void checkAndRotate() throws IOException {
        if (currentFileSize >= MAX_FILE_SIZE_KB * 1024) {
            closeWriter();

            // 重命名当前日志文件（添加时间戳）
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss");
            String newName = currentLogFile.substring(0, currentLogFile.length() - 4) +
                    "_" + dateFormat.format(new Date()) + LOG_SUFFIX;
            Files.move(Paths.get(currentLogFile), Paths.get(newName), StandardCopyOption.REPLACE_EXISTING);

            // 创建新日志文件
            initWriter();
        }
    }

    // 日志写入线程
    private static void writeLogs() {
        while (running.get() || !logQueue.isEmpty()) {
            try {
                String logEntry = logQueue.poll();
                if (logEntry != null) {
                    initWriter();
                    checkAndRotate();

                    currentWriter.println(logEntry);
                    currentFileSize += logEntry.length() + System.lineSeparator().length();

                    // 也输出到控制台
                    System.out.println(logEntry);
                } else {
                    Thread.sleep(100);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            } catch (Exception e) {
                System.err.println("Logging error: " + e.getMessage());
            }
        }
    }

    // 格式化日志条目
    private static String formatLog(Level level, String message) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        String timestamp = dateFormat.format(new Date());
        String threadName = Thread.currentThread().getName();
        return String.format("[%s] [%s] [%s] %s", timestamp, level, threadName, message);
    }

    // 记录日志
    private static void log(Level level, String message) {
        if (level.ordinal() >= MIN_LOG_LEVEL.ordinal()) {
            logQueue.offer(formatLog(level, message));
        }
    }

    // 公共日志方法
    public static void debug(String message) { log(Level.DEBUG, message); }
    public static void info(String message) { log(Level.INFO, message); }
    public static void warn(String message) { log(Level.WARN, message); }
    public static void error(String message) { log(Level.ERROR, message); }
    public static void error(String message, Throwable throwable) {
        StringWriter sw = new StringWriter();
        throwable.printStackTrace(new PrintWriter(sw));
        log(Level.ERROR, message + "\n" + sw.toString());
    }
}