package repository;



import model.Customer;
import model.Driver;
import model.Order;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Registry {

    public final Map<String, Customer> customers = new ConcurrentHashMap<>();
    public final Map<String, Driver> drivers = new ConcurrentHashMap<>();
    public final Map<String, Order> orders = new ConcurrentHashMap<>();
}
