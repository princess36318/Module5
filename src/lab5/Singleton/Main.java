package lab5.Singleton;

public class Main {
    public static void main(String[] args) {
        Logger logger = Logger.getInstance();

        logger.setLogFilePath("logs.txt");
        logger.setLogLevel(LogLevel.INFO);

        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                logger.log("Информационное сообщение " + i, LogLevel.INFO);
            }
        });

        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                logger.log("Предупреждение " + i, LogLevel.WARNING);
            }
        });

        Thread thread3 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                logger.log("Ошибка " + i, LogLevel.ERROR);
            }
        });

        thread1.start();
        thread2.start();
        thread3.start();

        try {
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        logger.readLogs();
    }
}

