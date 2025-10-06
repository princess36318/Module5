package lab5.Prototype;

import java.io.*;

public class DocumentManager {
    public Document createDocument(IPrototype<Document> prototype) {
        return prototype.clone();
    }
    // Сохранение документа в файл
    public void saveToFile(Document doc, String path) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(path))) {
            out.writeObject(doc.toString());
            System.out.println("Документ сохранён в файл: " + path);
        } catch (IOException e) {
            System.err.println("Ошибка при сохранении: " + e.getMessage());
        }
    }

    // Загрузка документа из файла
    public void loadFromFile(String path) {
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            System.out.println("\n===== Содержимое файла =====");
            String line;
            while ((line = reader.readLine()) != null)
                System.out.println(line);
        } catch (IOException e) {
            System.err.println("Ошибка при загрузке: " + e.getMessage());
        }
    }
}
