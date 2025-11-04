public class LogisticsAdapterA implements IInternalDeliveryService{
    ExternalLogisticsServiceA externalLogisticsServiceA;
    public LogisticsAdapterA(ExternalLogisticsServiceA externalLogisticsServiceA){
        this.externalLogisticsServiceA = externalLogisticsServiceA;
    }
    @Override
    public void deliverOrder(String orderId) {
        int id = Integer.parseInt(orderId);
        externalLogisticsServiceA.ShipItem(id);
    }
    @Override
    public void getDeliveryStatus(String orderId) {
        int id = Integer.parseInt(orderId);
        externalLogisticsServiceA.TrackShipment(id);
    }
}
