package machineCode.Flipkart.peer_to_peer_delivery.model;

import machineCode.Flipkart.peer_to_peer_delivery.constants.DriverStatus;

import java.util.concurrent.locks.ReentrantLock;

public class Driver {

    private final String id;
    private final String name;

    private DriverStatus status = DriverStatus.IDLE;
    private String activeOrderId;

    private final ReentrantLock lock = new ReentrantLock();

    public Driver(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public void lock() { lock.lock(); }
    public void unlock() { lock.unlock(); }

    public DriverStatus getStatus() {
        return status;
    }

    public String getActiveOrderId() {
        return activeOrderId;
    }

    public void assignOrder(String orderId) {
        this.status = DriverStatus.ASSIGNED;
        this.activeOrderId = orderId;
    }

    public void pickUp() {
        this.status = DriverStatus.BUSY;
    }

    public void free() {
        this.status = DriverStatus.IDLE;
        this.activeOrderId = null;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
