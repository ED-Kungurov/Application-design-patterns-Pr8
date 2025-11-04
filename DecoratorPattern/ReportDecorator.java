public abstract class ReportDecorator implements IReport {
    IReport report;
    public ReportDecorator(IReport report) {
        this.report = report;
    }
    @Override
    public String generate() {
        return report.generate();
    }
}
