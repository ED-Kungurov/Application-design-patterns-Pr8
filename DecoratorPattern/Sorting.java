public class Sorting extends ReportDecorator{
    String filter;
    public Sorting(IReport report, String filter) {
        super(report);
        this.filter = filter;
    }
    @Override
    public String generate() {
        return report.generate() + " was sorted by " + filter;
    }
}
