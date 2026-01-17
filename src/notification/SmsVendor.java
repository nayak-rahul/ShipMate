package machineCode.Flipkart.peer_to_peer_delivery.notification;

public class SmsVendor implements NotificationVendor {

    @Override
    public void notify(String recipient, String message) {
        System.out.println("[SMS] To: " + recipient + " | " + message);
    }
}
