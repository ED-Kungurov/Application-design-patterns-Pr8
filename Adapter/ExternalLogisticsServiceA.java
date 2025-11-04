public class ExternalLogisticsServiceA {
    void ShipItem(int itemId){
        System.out.println("shipment order " + itemId);
    };
    void TrackShipment(int shipmentId){
        System.out.println("order afloat " + shipmentId);
    }
}
