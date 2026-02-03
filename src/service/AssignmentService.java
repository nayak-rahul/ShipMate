package service;



public interface AssignmentService {
    void onOrderCreated(String orderId);
    void onDriverAvailable(String driverId);
}
