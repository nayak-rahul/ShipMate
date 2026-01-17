package machineCode.Flipkart.peer_to_peer_delivery.service.impl;


import machineCode.Flipkart.peer_to_peer_delivery.model.Driver;
import machineCode.Flipkart.peer_to_peer_delivery.repository.Registry;
import machineCode.Flipkart.peer_to_peer_delivery.service.AssignmentService;
import machineCode.Flipkart.peer_to_peer_delivery.service.DriverService;
import machineCode.Flipkart.peer_to_peer_delivery.view.DriverView;

import java.util.List;
import java.util.stream.Collectors;

public class DriverServiceImpl implements DriverService {

    private final Registry registry;
    private final AssignmentService assignmentService;

    public DriverServiceImpl(Registry registry,
                             AssignmentService assignmentService) {
        this.registry = registry;
        this.assignmentService = assignmentService;
    }

    @Override
    public void onboardDriver(String id, String name) {
        if (registry.drivers.containsKey(id)) {
            throw new IllegalArgumentException("Driver already exists");
        }
        registry.drivers.put(id, new Driver(id, name));
        assignmentService.onDriverAvailable(id);
    }

    @Override
    public List<DriverView> getAllDrivers() {
        return registry.drivers.values()
                .stream()
                .map(this::toView)
                .collect(Collectors.toList());
    }

    private DriverView toView(Driver driver) {
        return new DriverView(
                driver.getId(),
                driver.getName(),
                driver.getStatus().name(),
                driver.getActiveOrderId()
        );
    }


}

