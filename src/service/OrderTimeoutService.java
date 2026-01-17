package machineCode.Flipkart.peer_to_peer_delivery.service;

public interface OrderTimeoutService {
    void scheduleTimeout(String orderId);
}