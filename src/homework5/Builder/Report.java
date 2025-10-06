package homework5.Builder;

public class Report {
    private String header;
    private String content;
    private String footer;
    private ReportStyle style;

    public void setHeader(String header) { this.header = header; }
    public void setContent(String content) { this.content = content; }
    public void setFooter(String footer) { this.footer = footer; }
    public void setStyle(ReportStyle style) { this.style = style; }

    // Метод для динамического изменения содержимого (доп. задание)
    public void updateContent(String newContent) {
        this.content = newContent;
        System.out.println("✏️ Содержимое отчета обновлено.");
    }

    public void display() {
        System.out.println("========== ОТЧЁТ ==========");
        if (style != null) {
            System.out.println("(Стиль: фон " + style.getBackgroundColor() +
                    ", шрифт " + style.getFontColor() +
                    ", размер " + style.getFontSize() + ")");
        }
        System.out.println(header);
        System.out.println(content);
        System.out.println(footer);
        System.out.println("============================\n");
    }
}
