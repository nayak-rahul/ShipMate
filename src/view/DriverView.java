package machineCode.Flipkart.peer_to_peer_delivery.view;


public class DriverView {

    private final String driverId;
    private final String name;
    private final String status;
    private final String activeOrderId;

    public DriverView(String driverId,
                      String name,
                      String status,
                      String activeOrderId) {
        this.driverId = driverId;
        this.name = name;
        this.status = status;
        this.activeOrderId = activeOrderId;
    }

    @Override
    public String toString() {
        return "DriverId=" + driverId +
                ", Name=" + name +
                ", Status=" + status +
                ", ActiveOrder=" +
                (activeOrderId == null ? "NA" : activeOrderId);
    }
}
