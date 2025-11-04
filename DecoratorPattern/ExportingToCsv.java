public class ExportingToCsv extends ReportDecorator{
    public ExportingToCsv(IReport report) {
        super(report);
    }
    @Override
    public String generate() {
        return report.generate() + " was export to CSV ";
    }
}

