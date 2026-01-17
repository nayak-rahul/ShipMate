package machineCode.Flipkart.peer_to_peer_delivery.service;

public interface StatusService {
    String getOrderStatus(String orderId);
    String getDriverStatus(String driverId);
}
