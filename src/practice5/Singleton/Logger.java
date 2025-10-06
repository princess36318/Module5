package practice5.Singleton;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.locks.ReentrantLock;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Logger {
    private static volatile Logger instance;
    private static final ReentrantLock lock = new ReentrantLock();
    private LogLevel currentLevel;
    private String logFilePath;

    private static final long MAX_FILE_SIZE = 1024 * 5; // 5 KB для ротации
    private int fileIndex = 1;

    private Logger() {
        loadConfig();
    }

    public static Logger getInstance() {
        if (instance == null) {
            synchronized (Logger.class) {
                if (instance == null) {
                    instance = new Logger();
                }
            }
        }
        return instance;
    }

    /**
     * Загрузка конфигурации из файла logger_config.json без JSONObject
     */
    private void loadConfig() {
        try {
            String content = new String(Files.readAllBytes(Paths.get("logger_config.json")));

            // Простейший парсинг JSON вручную
            String logLevel = extractValue(content, "logLevel");
            String logPath = extractValue(content, "logFilePath");

            currentLevel = LogLevel.valueOf(logLevel.toUpperCase());
            logFilePath = logPath;

        } catch (Exception e) {
            System.out.println("Ошибка загрузки конфигурации. Используются значения по умолчанию.");
            currentLevel = LogLevel.INFO;
            logFilePath = "logs.txt";
        }
    }

    /**
     * Вспомогательный метод для извлечения значения по ключу
     */
    private String extractValue(String json, String key) {
        int start = json.indexOf("\"" + key + "\"");
        if (start == -1) return "";
        int colon = json.indexOf(":", start);
        int firstQuote = json.indexOf("\"", colon + 1);
        int secondQuote = json.indexOf("\"", firstQuote + 1);
        return json.substring(firstQuote + 1, secondQuote).trim();
    }

    public void setLogLevel(LogLevel level) {
        this.currentLevel = level;
        System.out.println("Уровень логирования изменён на: " + level);
    }

    private void rotateLogFile() {
        File file = new File(logFilePath);
        if (file.exists() && file.length() > MAX_FILE_SIZE) {
            File newFile = new File("logs_" + (fileIndex++) + ".txt");
            file.renameTo(newFile);
            System.out.println("Лог-файл достиг максимального размера. Создан новый файл: " + newFile.getName());
        }
    }

    public void log(String message, LogLevel level) {
        if (level.ordinal() < currentLevel.ordinal()) return;

        lock.lock();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(logFilePath, true))) {
            rotateLogFile();
            String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
            writer.write(String.format("[%s] [%s] %s%n", timestamp, level, message));
        } catch (IOException e) {
            System.err.println("Ошибка записи в лог: " + e.getMessage());
        } finally {
            lock.unlock();
        }
    }
}
