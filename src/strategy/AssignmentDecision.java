package strategy;


import model.Driver;
import model.Order;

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
