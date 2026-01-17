package machineCode.Flipkart.peer_to_peer_delivery.model;

import machineCode.Flipkart.peer_to_peer_delivery.constants.OrderStatus;

import java.time.Instant;
import java.util.concurrent.locks.ReentrantLock;

public class Order {

    public final String id;
    public final String customerId;
    public final String itemId;
    public final Instant createdAt;

    private OrderStatus status = OrderStatus.CREATED;
    private String driverId;

    private final ReentrantLock lock = new ReentrantLock();

    public Order(String id, String customerId, String itemId) {
        this.id = id;
        this.customerId = customerId;
        this.itemId = itemId;
        this.createdAt = Instant.now();
    }

    public void lock() { lock.lock(); }
    public void unlock() { lock.unlock(); }

    public OrderStatus getStatus() {
        return status;
    }

    public String getDriverId() {
        return driverId;
    }

    public void assignDriver(String driverId) {
        this.status = OrderStatus.ASSIGNED;
        this.driverId = driverId;
    }

    public void pickUp() {
        this.status = OrderStatus.PICKED_UP;
    }

    public void deliver() {
        this.status = OrderStatus.DELIVERED;
    }

    public void cancel() {
        this.status = OrderStatus.CANCELED;
    }
}
