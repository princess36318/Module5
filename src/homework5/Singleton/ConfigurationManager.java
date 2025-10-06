package homework5.Singleton;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class ConfigurationManager {
    private static volatile ConfigurationManager instance;
    private Map<String, String> settings = new HashMap<>();
    private static final String CONFIG_FILE = "config.txt";

    // Приватный конструктор (запрещает создание вне класса)
    private ConfigurationManager() {
        System.out.println("🔧 Конфигурация загружена...");
        loadFromFile(); // Загружаем настройки при создании
    }

    // Потокобезопасный доступ (ленивая инициализация с двойной проверкой)
    public static ConfigurationManager getInstance() {
        if (instance == null) {
            synchronized (ConfigurationManager.class) {
                if (instance == null) {
                    instance = new ConfigurationManager();
                }
            }
        }
        return instance;
    }

    // Загрузка конфигурации из файла
    public void loadFromFile() {
        File file = new File(CONFIG_FILE);
        if (!file.exists()) {
            System.out.println("⚠️ Файл конфигурации не найден, создаём новый...");
            saveToFile();
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            settings.clear();
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("=", 2);
                if (parts.length == 2) {
                    settings.put(parts[0].trim(), parts[1].trim());
                }
            }
            System.out.println("✅ Конфигурация успешно загружена из файла.");
        } catch (IOException e) {
            System.err.println("❌ Ошибка при загрузке конфигурации: " + e.getMessage());
        }
    }

    // Сохранение конфигурации в файл
    public void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(CONFIG_FILE))) {
            for (Map.Entry<String, String> entry : settings.entrySet()) {
                writer.write(entry.getKey() + "=" + entry.getValue());
                writer.newLine();
            }
            System.out.println("💾 Конфигурация сохранена в файл.");
        } catch (IOException e) {
            System.err.println("❌ Ошибка при сохранении конфигурации: " + e.getMessage());
        }
    }

    // Добавление или изменение настройки
    public void setSetting(String key, String value) {
        settings.put(key, value);
    }

    // Получение настройки с обработкой ошибок
    public String getSetting(String key) {
        if (!settings.containsKey(key)) {
            System.err.println("⚠️ Настройка '" + key + "' не найдена!");
            return null;
        }
        return settings.get(key);
    }

    // Загрузка настроек из "внешнего источника" (например, базы данных)
    public void loadFromDatabase() {
        System.out.println("📡 Загрузка конфигурации из базы данных (эмуляция)...");
        settings.put("db_host", "localhost");
        settings.put("db_user", "admin");
        settings.put("db_password", "12345");
        settings.put("db_port", "3306");
        System.out.println("✅ Настройки из базы данных успешно загружены.");
    }

    // Показать все настройки
    public void showAllSettings() {
        System.out.println("\n=== ТЕКУЩИЕ НАСТРОЙКИ ===");
        settings.forEach((key, value) -> System.out.println(key + " = " + value));
    }
}
