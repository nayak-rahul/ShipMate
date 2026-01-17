package machineCode.Flipkart.peer_to_peer_delivery.dashboard;

import machineCode.Flipkart.peer_to_peer_delivery.model.Driver;

import java.util.List;

public interface DriverRankingStrategy {
    List<Driver> rank(List<Driver> drivers);
}
