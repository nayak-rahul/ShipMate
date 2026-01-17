package machineCode.Flipkart.peer_to_peer_delivery.notification;

public class EmailVendor implements NotificationVendor  {

    @Override
    public void notify(String recipient, String message) {
        System.out.println("[EMAIL] To: " + recipient + " | " + message);
    }
}
