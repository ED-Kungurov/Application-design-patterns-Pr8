public class InternalDeliveryServiceFactory{
    public IInternalDeliveryService create(String orderId) {
        return new InternalDeliveryService();
    }
}
