package machineCode.Flipkart.peer_to_peer_delivery.repository;



import machineCode.Flipkart.peer_to_peer_delivery.model.Customer;
import machineCode.Flipkart.peer_to_peer_delivery.model.Driver;
import machineCode.Flipkart.peer_to_peer_delivery.model.Order;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Registry {

    public final Map<String, Customer> customers = new ConcurrentHashMap<>();
    public final Map<String, Driver> drivers = new ConcurrentHashMap<>();
    public final Map<String, Order> orders = new ConcurrentHashMap<>();
}
