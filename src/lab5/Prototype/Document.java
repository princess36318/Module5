package lab5.Prototype;

import java.util.ArrayList;
import java.util.List;

public class Document implements IPrototype<Document> {
    private String title;
    private String content;
    private List<Section> sections = new ArrayList<>();
    private List<Image> images = new ArrayList<>();
    private List<Table> tables = new ArrayList<>();

    public Document(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public void addSection(Section section) { sections.add(section); }
    public void addImage(Image image) { images.add(image); }
    public void addTable(Table table) { tables.add(table); }

    public String getTitle() { return title; }
    public String getContent() { return content; }

    public void setTitle(String title) { this.title = title; }
    public void setContent(String content) { this.content = content; }

    @Override
    public Document clone() {
        Document cloned = new Document(this.title, this.content);

        for (Section s : sections)
            cloned.addSection(s.clone());

        for (Image i : images)
            cloned.addImage(i.clone());

        for (Table t : tables)
            cloned.addTable(t.clone());

        return cloned;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Документ: " + title + "\n" + content + "\n");

        sb.append("\n--- Разделы ---\n");
        for (Section s : sections)
            sb.append(s).append("\n");

        sb.append("\n--- Изображения ---\n");
        for (Image i : images)
            sb.append(i).append("\n");

        sb.append("\n--- Таблицы ---\n");
        for (Table t : tables)
            sb.append(t).append("\n");

        return sb.toString();
    }
}
