public class InternalDeliveryService implements IInternalDeliveryService {
    @Override
    public void deliverOrder(String orderId) {
        System.out.println("deliver order " + orderId);
    }
    @Override
    public void getDeliveryStatus(String orderId) {
        System.out.println("order is delivering " + orderId);
    }
}
