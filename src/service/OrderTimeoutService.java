package service;

public interface OrderTimeoutService {
    void scheduleTimeout(String orderId);
}