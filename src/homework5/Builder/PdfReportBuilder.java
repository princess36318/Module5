package homework5.Builder;
public class PdfReportBuilder implements IReportBuilder {
    private Report report;

    public PdfReportBuilder() {
        this.report = new Report();
    }

    @Override
    public void setHeader(String header) {
        report.setHeader("[PDF HEADER] " + header);
    }

    @Override
    public void setContent(String content) {
        report.setContent("[PDF CONTENT] " + content);
    }

    @Override
    public void setFooter(String footer) {
        report.setFooter("[PDF FOOTER] " + footer);
    }

    @Override
    public void setStyle(ReportStyle style) {
        report.setStyle(style);
    }

    @Override
    public Report getReport() {
        return report;
    }
}
