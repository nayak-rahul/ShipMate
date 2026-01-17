package machineCode.Flipkart.peer_to_peer_delivery.service.impl;


import machineCode.Flipkart.peer_to_peer_delivery.model.Customer;
import machineCode.Flipkart.peer_to_peer_delivery.repository.Registry;
import machineCode.Flipkart.peer_to_peer_delivery.service.CustomerService;

public class CustomerServiceImpl implements CustomerService {

    private final Registry registry;

    public CustomerServiceImpl(Registry registry) {
        this.registry = registry;
    }

    @Override
    public void onboardCustomer(String id, String name) {
        if (registry.customers.containsKey(id)) {
            throw new IllegalArgumentException("Customer already exists");
        }
        registry.customers.put(id, new Customer(id, name));
    }
}
