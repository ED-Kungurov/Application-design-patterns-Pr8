public class Main1 {
    public static void main(String[] args) {
        IReport report = new UserReport();
        report = new Filtration(report, "earning higher than 1000000");
        report = new ExportingToCsv(report);
        System.out.println(report.generate());
        IReport report2 = new SalesReport();
        report2 = new Sorting(report2, "size and ");
        report2 = new Sorting(report2, "price");
        report2 = new ExportingToPdf(report2);
        System.out.println(report2.generate());
    }
}
