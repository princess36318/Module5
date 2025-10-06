package homework5.Singleton;

public class Main {
    public static void main(String[] args) {
        // Создаём несколько потоков, чтобы проверить потокобезопасность
        Runnable task = () -> {
            ConfigurationManager config = ConfigurationManager.getInstance();
            config.setSetting("thread", Thread.currentThread().getName());
            System.out.println("🔹 Поток " + Thread.currentThread().getName() + " использует экземпляр: " + config.hashCode());
        };

        Thread t1 = new Thread(task, "Поток-1");
        Thread t2 = new Thread(task, "Поток-2");
        Thread t3 = new Thread(task, "Поток-3");

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Основной поток
        ConfigurationManager config = ConfigurationManager.getInstance();

        // Добавляем и сохраняем настройки
        config.setSetting("app_name", "MyGame");
        config.setSetting("version", "1.0.0");
        config.setSetting("language", "ru");
        config.saveToFile();

        // Загрузка из базы данных (эмуляция)
        config.loadFromDatabase();

        // Показ всех настроек
        config.showAllSettings();

        // Проверка корректной работы getSetting()
        System.out.println("\n🔍 Версия приложения: " + config.getSetting("version"));
        System.out.println("🔍 Несуществующий параметр: " + config.getSetting("unknown_key"));
    }
}
