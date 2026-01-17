package machineCode.Flipkart.peer_to_peer_delivery.service;

import machineCode.Flipkart.peer_to_peer_delivery.view.DriverView;

import java.util.List;

public interface DriverService {
    void onboardDriver(String id, String name);
    List<DriverView> getAllDrivers();
}