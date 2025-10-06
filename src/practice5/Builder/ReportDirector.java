package practice5.Builder;

public class ReportDirector {
    public void constructReport(IReportBuilder builder, ReportStyle style) {
        builder.setHeader("Отчёт о продажах за месяц");
        builder.setContent("Основной текст отчёта...");
        builder.addSection("Доходы", "Доходы выросли на 25% по сравнению с прошлым месяцем.");
        builder.addSection("Расходы", "Основные расходы пришлись на маркетинг и рекламу.");
        builder.setFooter("Сгенерировано системой BuilderReports © 2025");
        builder.setStyle(style);
    }
}
