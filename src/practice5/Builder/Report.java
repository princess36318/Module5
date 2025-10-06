package practice5.Builder;

import java.util.*;

public class Report {
    private String header;
    private String content;
    private String footer;
    private Map<String, String> sections = new LinkedHashMap<>();
    private ReportStyle style;

    public void setHeader(String header) { this.header = header; }
    public void setContent(String content) { this.content = content; }
    public void setFooter(String footer) { this.footer = footer; }
    public void addSection(String name, String content) { sections.put(name, content); }
    public void setStyle(ReportStyle style) { this.style = style; }

    // Вывод отчёта в консоль
    public void display() {
        System.out.println("=== " + header + " ===");
        if (style != null)
            System.out.println("(Фон: " + style.getBackgroundColor() + ", Шрифт: " + style.getFontColor() + ", Размер: " + style.getFontSize() + ")");
        System.out.println(content);
        for (var entry : sections.entrySet()) {
            System.out.println("\n--- " + entry.getKey() + " ---");
            System.out.println(entry.getValue());
        }
        System.out.println("\n=== " + footer + " ===");
    }

    // Имитация экспорта (в реальном проекте тут создавался бы файл)
    public void export(String format) {
        System.out.println("\n[Экспорт отчёта в формат: " + format + "]");
    }
}
