package practice5.Builder;

public class Main {
    public static void main(String[] args) {
        ReportDirector director = new ReportDirector();

        // 1. Текстовый отчёт
        IReportBuilder textBuilder = new TextReportBuilder();
        ReportStyle style1 = new ReportStyle("Белый", "Чёрный", 12);
        director.constructReport(textBuilder, style1);
        Report textReport = textBuilder.getReport();
        textReport.display();

        // 2. HTML отчёт
        IReportBuilder htmlBuilder = new HtmlReportBuilder();
        ReportStyle style2 = new ReportStyle("Серый", "Синий", 14);
        director.constructReport(htmlBuilder, style2);
        Report htmlReport = htmlBuilder.getReport();
        htmlReport.display();

        // 3. PDF отчёт
        IReportBuilder pdfBuilder = new PdfReportBuilder();
        ReportStyle style3 = new ReportStyle("Белый", "Чёрный", 10);
        director.constructReport(pdfBuilder, style3);
        Report pdfReport = pdfBuilder.getReport();
        pdfReport.display();

        // 4. JSON отчёт (доп. задание)
        IReportBuilder jsonBuilder = new JsonReportBuilder();
        ReportStyle style4 = new ReportStyle("Белый", "Зелёный", 11);
        director.constructReport(jsonBuilder, style4);
        Report jsonReport = jsonBuilder.getReport();
        jsonReport.display();
    }
}
