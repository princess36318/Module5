package practice5.Singleton;

public class Main {
    public static void main(String[] args) {
        Logger logger = Logger.getInstance();

        // Запуск нескольких потоков
        for (int i = 1; i <= 3; i++) {
            int threadId = i;
            new Thread(() -> {
                logger.log("Поток " + threadId + " начал работу", LogLevel.INFO);
                logger.log("Поток " + threadId + " предупреждает о возможной ошибке", LogLevel.WARNING);
                logger.log("Поток " + threadId + " обнаружил ошибку!", LogLevel.ERROR);
            }).start();
        }

        // Чтение логов
        try {
            Thread.sleep(2000);
        } catch (InterruptedException ignored) {}

        LogReader reader = new LogReader("logs.txt");
        reader.readLogs(LogLevel.ERROR); // читаем только ошибки
    }
}
