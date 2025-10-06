package homework5.Builder;

public class Main {
    public static void main(String[] args) {
        ReportDirector director = new ReportDirector();

        // Создание разных стилей
        ReportStyle classic = new ReportStyle("Белый", "Чёрный", 12);
        ReportStyle dark = new ReportStyle("Чёрный", "Белый", 14);

        // Текстовый отчет
        IReportBuilder textBuilder = new TextReportBuilder();
        Report textReport = director.constructReport(
                textBuilder, classic,
                "Отчет по продажам",
                "Продажи за октябрь увеличились на 25%.",
                "Финансовый отдел"
        );
        textReport.display();

        // HTML-отчет
        IReportBuilder htmlBuilder = new HtmlReportBuilder();
        Report htmlReport = director.constructReport(
                htmlBuilder, dark,
                "Статистика пользователей",
                "За месяц добавлено 1200 новых пользователей.",
                "Отдел аналитики"
        );
        htmlReport.display();

        // PDF-отчет (эмуляция)
        IReportBuilder pdfBuilder = new PdfReportBuilder();
        Report pdfReport = director.constructReport(
                pdfBuilder, classic,
                "Отчет о производительности",
                "Производительность сервера стабильна.",
                "Технический отдел"
        );
        pdfReport.display();

        // Динамическое изменение содержимого
        pdfReport.updateContent("Обновленные данные: производительность выросла на 10%!");
        pdfReport.display();
    }
}
