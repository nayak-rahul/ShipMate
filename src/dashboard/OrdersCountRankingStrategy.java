package machineCode.Flipkart.peer_to_peer_delivery.dashboard;


import machineCode.Flipkart.peer_to_peer_delivery.model.Driver;

import java.util.*;

public class OrdersCountRankingStrategy implements DriverRankingStrategy {

    private final Map<String, Integer> completedOrders;

    public OrdersCountRankingStrategy(Map<String, Integer> completedOrders) {
        this.completedOrders = completedOrders;
    }

    @Override
    public List<Driver> rank(List<Driver> drivers) {

        return drivers.stream()
                .filter(Objects::nonNull)
                .sorted(Comparator.comparingInt((Driver d)-> completedOrders.getOrDefault(d.getId(), 0)
                ).reversed())
                .toList();
    }
}

