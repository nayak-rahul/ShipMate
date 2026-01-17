package machineCode.Flipkart.peer_to_peer_delivery.dashboard;



import machineCode.Flipkart.peer_to_peer_delivery.model.Driver;
import machineCode.Flipkart.peer_to_peer_delivery.repository.Registry;

import java.util.List;

public class DashboardService {

    private final Registry registry;

    public DashboardService(Registry registry) {
        this.registry = registry;
    }

    public List<Driver> topDrivers(DriverRankingStrategy strategy) {
        return strategy.rank(
                registry.drivers.values().stream().toList()
        );
    }
}

