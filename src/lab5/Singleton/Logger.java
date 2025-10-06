package lab5.Singleton;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Logger {
    private static volatile Logger instance;
    private static final Object lock = new Object();

    private LogLevel currentLevel = LogLevel.INFO;
    private String logFilePath = "app.log";
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    private Logger() { }

    public static Logger getInstance() {
        if (instance == null) {
            synchronized (lock) {
                if (instance == null) {
                    instance = new Logger();
                }
            }
        }
        return instance;
    }

    public void setLogLevel(LogLevel level) {
        this.currentLevel = level;
    }

    public void setLogFilePath(String path) {
        this.logFilePath = path;
    }

    public void log(String message, LogLevel level) {
        if (level.ordinal() < currentLevel.ordinal()) return;

        synchronized (lock) {
            try (FileWriter writer = new FileWriter(logFilePath, true)) {
                String time = dateFormat.format(new Date());
                writer.write("[" + time + "] [" + level + "] " + message + "\n");
            } catch (IOException e) {
                System.err.println("Ошибка при записи в лог: " + e.getMessage());
            }
        }
    }

    public void readLogs() {
        System.out.println("\n===== СОДЕРЖИМОЕ ЛОГ-ФАЙЛА =====");
        try (BufferedReader reader = new BufferedReader(new FileReader(logFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println("Ошибка при чтении логов: " + e.getMessage());
        }
    }
}

