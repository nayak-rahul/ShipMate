package machineCode.Flipkart.peer_to_peer_delivery.view;


public class OrderView {

    private final String orderId;
    private final String status;
    private final String driverId;
    private final String customerId;

    public OrderView(String orderId, String status, String driverId, String customerId) {
        this.orderId = orderId;
        this.status = status;
        this.driverId = driverId;
        this.customerId = customerId;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getStatus() {
        return status;
    }

    public String getDriverId() {
        return driverId;
    }

    public String getCustomerId() {
        return customerId;
    }

    @Override
    public String toString() {
        return "OrderId=" + orderId +
                ", Status=" + status +
                ", Driver=" + (driverId == null ? "NA" : driverId) +
                ", Customer=" + (customerId == null ? "NA" : customerId);
    }
}
