package machineCode.Flipkart.peer_to_peer_delivery.service;



public interface AssignmentService {
    void onOrderCreated(String orderId);
    void onDriverAvailable(String driverId);
}
