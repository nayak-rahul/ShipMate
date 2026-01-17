package machineCode.Flipkart.peer_to_peer_delivery.service.impl;

import machineCode.Flipkart.peer_to_peer_delivery.constants.DriverStatus;
import machineCode.Flipkart.peer_to_peer_delivery.constants.OrderStatus;
import machineCode.Flipkart.peer_to_peer_delivery.model.Driver;
import machineCode.Flipkart.peer_to_peer_delivery.model.ItemCatalog;
import machineCode.Flipkart.peer_to_peer_delivery.model.Order;
import machineCode.Flipkart.peer_to_peer_delivery.notification.NotificationService;
import machineCode.Flipkart.peer_to_peer_delivery.repository.Registry;
import machineCode.Flipkart.peer_to_peer_delivery.service.AssignmentService;
import machineCode.Flipkart.peer_to_peer_delivery.service.OrderService;
import machineCode.Flipkart.peer_to_peer_delivery.service.OrderTimeoutService;
import machineCode.Flipkart.peer_to_peer_delivery.view.OrderView;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import static machineCode.Flipkart.peer_to_peer_delivery.constants.OrderStatus.DELIVERED;

public class OrderServiceImpl implements OrderService {

    private final Registry registry;
    private final AssignmentService assignmentService;
    private final OrderTimeoutService timeoutService;
    private final NotificationService notificationService;
    private final Map<String, Integer> completedOrders = new ConcurrentHashMap<>();

    public OrderServiceImpl(Registry registry,
                            AssignmentService assignmentService, OrderTimeoutService timeoutService, NotificationService notificationService) {
        this.registry = registry;
        this.assignmentService = assignmentService;
        this.timeoutService = timeoutService;
        this.notificationService = notificationService;
    }

    @Override
    public String createOrder(String customerId, String itemId) {

        if (!registry.customers.containsKey(customerId)) {
            throw new IllegalArgumentException("Customer not found");
        }

        if (!ItemCatalog.ITEMS.contains(itemId)) {
            throw new IllegalArgumentException("Invalid item");
        }

        String orderId = UUID.randomUUID().toString();
        Order order = new Order(orderId, customerId, itemId);

        registry.orders.put(orderId, order);

        timeoutService.scheduleTimeout(orderId);

        assignmentService.onOrderCreated(orderId);

        return orderId;
    }

    @Override
    public void cancelOrder(String orderId) {

        Order order = registry.orders.get(orderId);
        if (order == null) {
            throw new IllegalArgumentException("Order not found");
        }

        order.lock();
        try {
            if (order.getStatus() == OrderStatus.PICKED_UP ||
                    order.getStatus() == DELIVERED) {
                throw new IllegalStateException("Cannot cancel after :"+ order.getStatus().name());
            }
            order.cancel();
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

    @Override
    public void pickUpOrder(String driverId, String orderId) {

        Driver driver = registry.drivers.get(driverId);
        Order order = registry.orders.get(orderId);

        driver.lock();
        order.lock();
        try {
            if (order.getStatus() != OrderStatus.ASSIGNED ||
                    driver.getStatus() != DriverStatus.ASSIGNED) {
                throw new IllegalStateException("Invalid pickup: order: "+ order.getStatus()+", driver: "+ driver.getStatus());
            }
            order.pickUp();
            driver.pickUp();
            notificationService.notifyAll(
                    order.customerId,
                    "Order " + order.id + " has been picked up by driver "+ driverId
            );
        } finally {
            order.unlock();
            driver.unlock();
        }
    }

    @Override
    public void completeOrder(String orderId) {

        Order order = registry.orders.get(orderId);
        Driver driver = registry.drivers.get(order.getDriverId());


        driver.lock();
        order.lock();
        try {
            if (order.getStatus() != OrderStatus.PICKED_UP) {
                throw new IllegalStateException("Order not picked up");
            }
            order.deliver();
            completedOrders.merge(order.getDriverId(), 1, Integer::sum);

            driver.free();

            notificationService.notifyAll(
                    order.customerId,
                    "Order " + order.id + " has been delivered by driver " + driver.getId()
            );
        } finally {
            order.unlock();
            driver.unlock();
        }

        assignmentService.onDriverAvailable(order.getDriverId());
    }

    public Map<String, Integer> getCompletedOrdersCount() {
        return completedOrders;
    }

    @Override
    public List<OrderView> getAllOrders() {
        return registry.orders.values()
                .stream()
                .map(this::toView)
                .collect(Collectors.toList());
    }

    private OrderView toView(Order order) {
        return new OrderView(
                order.id,
                order.getStatus().name(),
                order.getDriverId(),
                order.customerId
        );
    }
}

