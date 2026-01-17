package machineCode.Flipkart.peer_to_peer_delivery.service.impl;


import machineCode.Flipkart.peer_to_peer_delivery.constants.OrderStatus;
import machineCode.Flipkart.peer_to_peer_delivery.model.Driver;
import machineCode.Flipkart.peer_to_peer_delivery.model.Order;
import machineCode.Flipkart.peer_to_peer_delivery.repository.Registry;
import machineCode.Flipkart.peer_to_peer_delivery.service.AssignmentService;
import machineCode.Flipkart.peer_to_peer_delivery.service.OrderTimeoutService;
import machineCode.Flipkart.peer_to_peer_delivery.util.OrderTimeoutScheduler;

import java.util.concurrent.TimeUnit;

public class OrderTimeoutServiceImpl implements OrderTimeoutService {

    private static final long TIMEOUT_MINUTES = 1;

    private final Registry registry;
    private final AssignmentService assignmentService;


    public OrderTimeoutServiceImpl(Registry registry,
                                   AssignmentService assignmentService) {
        this.registry = registry;
        this.assignmentService = assignmentService;
    }

    @Override
    public void scheduleTimeout(String orderId) {

        OrderTimeoutScheduler.getScheduler().schedule(
                () -> handleTimeout(orderId),
                TIMEOUT_MINUTES,
                TimeUnit.MINUTES
        );
    }

    private void handleTimeout(String orderId) {

        Order order = registry.orders.get(orderId);
        if (order == null) return;

        order.lock();
        try {
            if (order.getStatus() == OrderStatus.PICKED_UP ||
                    order.getStatus() == OrderStatus.DELIVERED ||
                    order.getStatus() == OrderStatus.CANCELED) {
                return;
            }

            order.cancel();
            System.out.println("Order " + orderId + " auto-canceled due to timeout");

        } finally {
            order.unlock();
        }

        if (order.getDriverId() != null) {
            Driver driver = registry.drivers.get(order.getDriverId());
            driver.lock();
            try {
                driver.free();
            } finally {
                driver.unlock();
            }

            assignmentService.onDriverAvailable(driver.getId());
        }
    }
}
