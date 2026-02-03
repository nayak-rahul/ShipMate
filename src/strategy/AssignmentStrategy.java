package strategy;



import model.Driver;
import model.Order;

import java.util.Collection;
import java.util.Optional;

public interface AssignmentStrategy {

    Optional<AssignmentDecision> decide(
            Collection<Order> pendingOrders,
            Collection<Driver> availableDrivers
    );
}
