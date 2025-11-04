public class LogisticsAdapterAFactory extends DeliveryServiceFactory{
    ExternalLogisticsServiceA externalLogisticsServiceA;
    public LogisticsAdapterAFactory(ExternalLogisticsServiceA externalLogisticsServiceA) {
        this.externalLogisticsServiceA = externalLogisticsServiceA;
    }
    @Override
    public IInternalDeliveryService create() {
        return new LogisticsAdapterA(externalLogisticsServiceA);
    }
}
