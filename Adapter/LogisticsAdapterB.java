public class LogisticsAdapterB implements IInternalDeliveryService{
    ExternalLogisticsServiceB externalLogisticsServiceB;
    public LogisticsAdapterB(ExternalLogisticsServiceB externalLogisticsServiceB){
        this.externalLogisticsServiceB = externalLogisticsServiceB;
    }
    @Override
    public void deliverOrder(String orderId){
        externalLogisticsServiceB.sendPackage(orderId);
    }
    @Override
    public void getDeliveryStatus(String orderId){
        externalLogisticsServiceB.checkPackageStatus(orderId);
    }
}
