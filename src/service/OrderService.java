package machineCode.Flipkart.peer_to_peer_delivery.service;


import machineCode.Flipkart.peer_to_peer_delivery.view.OrderView;

import java.util.List;
import java.util.Map;

public interface OrderService {

    String createOrder(String customerId, String itemId);

    void cancelOrder(String orderId);

    void pickUpOrder(String driverId, String orderId);

    void completeOrder( String orderId);

    Map<String, Integer> getCompletedOrdersCount();

    List<OrderView> getAllOrders();


}
