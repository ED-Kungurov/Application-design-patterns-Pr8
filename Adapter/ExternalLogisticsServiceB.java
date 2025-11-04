public class ExternalLogisticsServiceB {
    void sendPackage(String packageInfo){
        System.out.println("sending order " + packageInfo);
    };
    void checkPackageStatus(String trackingCode){
        System.out.println("order on the way " + trackingCode);
    }
}
