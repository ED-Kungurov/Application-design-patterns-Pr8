public interface IInternalDeliveryService {
    void deliverOrder(String orderId);
    void getDeliveryStatus(String orderId);
}
