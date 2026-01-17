package machineCode.Flipkart.peer_to_peer_delivery.strategy;


import machineCode.Flipkart.peer_to_peer_delivery.model.Driver;
import machineCode.Flipkart.peer_to_peer_delivery.model.Order;

public class AssignmentDecision {

    private final Order order;
    private final Driver driver;

    public AssignmentDecision(Order order, Driver driver) {
        this.order = order;
        this.driver = driver;
    }

    public Order getOrder() {
        return order;
    }

    public Driver getDriver() {
        return driver;
    }
}
