package machineCode.Flipkart.peer_to_peer_delivery.strategy;



import machineCode.Flipkart.peer_to_peer_delivery.model.Driver;
import machineCode.Flipkart.peer_to_peer_delivery.model.Order;

import java.util.Collection;
import java.util.Optional;

public interface AssignmentStrategy {

    Optional<AssignmentDecision> decide(
            Collection<Order> pendingOrders,
            Collection<Driver> availableDrivers
    );
}
