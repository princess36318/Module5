package homework5.Builder;

public class ReportDirector {
    public Report constructReport(IReportBuilder builder, ReportStyle style,
                                  String header, String content, String footer) {
        builder.setHeader(header);
        builder.setContent(content);
        builder.setFooter(footer);
        builder.setStyle(style);
        return builder.getReport();
    }
}
