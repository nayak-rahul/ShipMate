package machineCode.Flipkart.peer_to_peer_delivery.notification;


import java.util.List;

public class NotificationService {

    private final List<NotificationVendor> vendors;

    public NotificationService(List<NotificationVendor> vendors) {
        this.vendors = vendors;
    }

    public void notifyAll(String recipient, String message) {
        for (NotificationVendor vendor : vendors) {
            vendor.notify(recipient, message);
        }
    }
}
