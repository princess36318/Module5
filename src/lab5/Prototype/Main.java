package lab5.Prototype;

public class Main {
    public static void main(String[] args) {
        // Создаём оригинальный документ
        Document doc1 = new Document("Отчёт по продажам", "Основное содержание отчёта за 2025 год.");
        doc1.addSection(new Section("Введение", "Описание целей отчёта."));
        doc1.addSection(new Section("Результаты", "Данные продаж по регионам."));
        doc1.addImage(new Image("https://img1.akspic.ru/previews/1/6/0/6/7/176061/176061-yablochnyj_pejzazh-yabloko-illustracia-prirodnyj_landshaft-purpur-x750.jpg"));
        doc1.addTable(new Table("Продажи по регионам", 5, 3));

        System.out.println("=== Оригинальный документ ===");
        System.out.println(doc1);

        // Клонирование
        DocumentManager manager = new DocumentManager();
        Document doc2 = manager.createDocument(doc1);

        // Изменяем копию
        doc2.setTitle("Отчёт по продажам (копия)");
        doc2.addSection(new Section("Выводы", "Общий анализ и рекомендации."));
        doc2.addTable(new Table("Продажи за Q1 2025", 4, 2));

        System.out.println("\n=== Клонированный документ ===");
        System.out.println(doc2);

        // Сохранение и загрузка
        String path = "document.txt";
        manager.saveToFile(doc2, path);
        manager.loadFromFile(path);
    }
}
