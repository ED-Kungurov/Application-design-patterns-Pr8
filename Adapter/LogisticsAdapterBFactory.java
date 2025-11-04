public class LogisticsAdapterBFactory extends DeliveryServiceFactory {
    ExternalLogisticsServiceB externalLogisticsServiceB;
    public LogisticsAdapterBFactory(ExternalLogisticsServiceB externalLogisticsServiceB) {
        this.externalLogisticsServiceB = externalLogisticsServiceB;
    }
    @Override
    public IInternalDeliveryService create() {
        return new LogisticsAdapterB(externalLogisticsServiceB);
    }
}
