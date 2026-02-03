package dashboard;



import model.Driver;
import repository.Registry;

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

