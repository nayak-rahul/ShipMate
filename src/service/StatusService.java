package service;

public interface StatusService {
    String getOrderStatus(String orderId);
    String getDriverStatus(String driverId);
}
