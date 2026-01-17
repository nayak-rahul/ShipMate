package machineCode.Flipkart.peer_to_peer_delivery.service.impl;

import machineCode.Flipkart.peer_to_peer_delivery.constants.OrderStatus;
import machineCode.Flipkart.peer_to_peer_delivery.model.Driver;
import machineCode.Flipkart.peer_to_peer_delivery.model.Order;
import machineCode.Flipkart.peer_to_peer_delivery.repository.Registry;
import machineCode.Flipkart.peer_to_peer_delivery.service.StatusService;

import static machineCode.Flipkart.peer_to_peer_delivery.constants.OrderStatus.DELIVERED;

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
