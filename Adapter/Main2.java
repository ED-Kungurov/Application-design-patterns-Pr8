import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        InternalDeliveryServiceFactory factory = new InternalDeliveryServiceFactory();
        DeliveryServiceFactory factory2;
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        String orderId = scanner.nextLine();
        if(input.equals("1")) {
            IInternalDeliveryService service = factory.create(orderId);
            service.deliverOrder(orderId);
            service.getDeliveryStatus(orderId);
        }else if(input.equals("2")) {
            ExternalLogisticsServiceA logistics = new ExternalLogisticsServiceA();
            factory2 = new LogisticsAdapterAFactory(logistics);
            LogisticsAdapterA service = (LogisticsAdapterA) factory2.create();
            service.deliverOrder(orderId);
            service.getDeliveryStatus(orderId);
        }else if(input.equals("3")) {
            ExternalLogisticsServiceB logistics = new ExternalLogisticsServiceB();
            factory2 = new LogisticsAdapterBFactory(logistics);
            LogisticsAdapterB service = (LogisticsAdapterB) factory2.create();
            service.deliverOrder(orderId);
            service.getDeliveryStatus(orderId);
        }
    }
}
