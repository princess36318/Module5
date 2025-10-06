package practice5.Singleton;

import java.io.*;

public class LogReader {

    private final String logFilePath;

    public LogReader(String logFilePath) {
        this.logFilePath = logFilePath;
    }

    public void readLogs(LogLevel filterLevel) {
        System.out.println("\n===== СОДЕРЖИМОЕ ЛОГ-ФАЙЛА =====");
        try (BufferedReader reader = new BufferedReader(new FileReader(logFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (filterLevel == null || line.contains(filterLevel.toString())) {
                    System.out.println(line);
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка при чтении логов: " + e.getMessage());
        }
    }
}
