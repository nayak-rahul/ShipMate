package strategy;




import model.Driver;
import model.Order;

import java.util.Collection;
import java.util.Optional;

public class FifoAssignmentStrategy implements AssignmentStrategy {

    @Override
    public Optional<AssignmentDecision> decide(
            Collection<Order> orders,
            Collection<Driver> drivers
    ) {
        if (orders.isEmpty() || drivers.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(
                new AssignmentDecision(
                        orders.iterator().next(),
                        drivers.iterator().next()
                )
        );
    }
}

