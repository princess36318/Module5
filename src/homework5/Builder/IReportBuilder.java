package homework5.Builder;

public interface IReportBuilder {
    void setHeader(String header);
    void setContent(String content);
    void setFooter(String footer);
    void setStyle(ReportStyle style); // Доп. задание: стилизация
    Report getReport();
}
