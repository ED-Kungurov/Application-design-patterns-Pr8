public class Filtration extends ReportDecorator{
    String filter;
    public Filtration(IReport report, String filter) {
        super(report);
        this.filter = filter;
    }
    @Override
    public String generate() {
        return report.generate() + " was filtered " + filter;
    }
}
