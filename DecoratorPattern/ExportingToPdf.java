public class ExportingToPdf extends ReportDecorator{
    public ExportingToPdf(IReport report) {
        super(report);
    }
    @Override
    public String generate() {
        return report.generate() + " was export to PDF ";
    }
}
