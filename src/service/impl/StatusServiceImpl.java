package service.impl;

import constants.OrderStatus;
import model.Driver;
import model.Order;
import repository.Registry;
import service.StatusService;

import static constants.OrderStatus.DELIVERED;

public class StatusServiceImpl implements StatusService {

    private final Registry registry;

    public StatusServiceImpl(Registry registry) {
        this.registry = registry;
    }

    @Override
    public String getOrderStatus(String orderId) {
        Order order = registry.orders.get(orderId);
        if (order == null) {
            throw new IllegalArgumentException("Order not found");
        }
        String status=order.getStatus().name();
        if(order.getStatus()!= OrderStatus.CREATED || order.getStatus()!=DELIVERED){
            status+= " to "+ order.getDriverId();
        }
        return status;
    }
    @Override
    public String getDriverStatus(String driverId) {
        Driver driver = registry.drivers.get(driverId);
        if (driver == null) {
            throw new IllegalArgumentException("Driver not found");
        }
        return driver.getStatus().name();
    }
}
