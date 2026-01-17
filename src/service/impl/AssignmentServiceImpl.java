package machineCode.Flipkart.peer_to_peer_delivery.service.impl;


import machineCode.Flipkart.peer_to_peer_delivery.constants.DriverStatus;
import machineCode.Flipkart.peer_to_peer_delivery.constants.OrderStatus;
import machineCode.Flipkart.peer_to_peer_delivery.model.Driver;
import machineCode.Flipkart.peer_to_peer_delivery.model.Order;
import machineCode.Flipkart.peer_to_peer_delivery.notification.NotificationService;
import machineCode.Flipkart.peer_to_peer_delivery.repository.Registry;
import machineCode.Flipkart.peer_to_peer_delivery.service.AssignmentService;
import machineCode.Flipkart.peer_to_peer_delivery.strategy.AssignmentDecision;
import machineCode.Flipkart.peer_to_peer_delivery.strategy.AssignmentStrategy;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public class AssignmentServiceImpl implements AssignmentService {

    private final Registry registry;
    private final AssignmentStrategy strategy;
    private final NotificationService notificationService;

    private final Queue<String> pendingOrders = new ConcurrentLinkedQueue<>();
    private final Queue<String> availableDrivers = new ConcurrentLinkedQueue<>();

    public AssignmentServiceImpl(Registry registry,
                                 AssignmentStrategy strategy, NotificationService notificationService) {
        this.registry = registry;
        this.strategy = strategy;
        this.notificationService = notificationService;
    }

    @Override
    public void onOrderCreated(String orderId) {
        pendingOrders.add(orderId);
        tryAssign();
    }

    @Override
    public void onDriverAvailable(String driverId) {
        availableDrivers.add(driverId);
        tryAssign();
    }

    private void tryAssign() {
        while (true) {
            var decisionOpt = strategy.decide(
                    pendingOrders.stream()
                            .map(registry.orders::get)
                            .filter(o -> o != null && o.getStatus() == OrderStatus.CREATED)
                            .toList(),
                    availableDrivers.stream()
                            .map(registry.drivers::get)
                            .filter(d -> d != null && d.getStatus() == DriverStatus.IDLE)
                            .toList()
            );

            if (decisionOpt.isEmpty()) return;

            AssignmentDecision decision = decisionOpt.get();
            Order order = decision.getOrder();
            Driver driver = decision.getDriver();

            order.lock();
            driver.lock();
            try {
                if (order.getStatus() != OrderStatus.CREATED ||
                        driver.getStatus() != DriverStatus.IDLE) {
                    continue;
                }

                order.assignDriver(driver.getId());
                driver.assignOrder(order.id);
                notificationService.notifyAll(
                        order.customerId,
                        "Order " + order.id + " assigned to driver " + driver.getId()
                );
                pendingOrders.remove(order.id);
                availableDrivers.remove(driver.getId());

                System.out.println(
                        "Order " + order.id + " assigned to Driver " + driver.getId()
                );

            } finally {
                driver.unlock();
                order.unlock();
            }
        }
    }
}

