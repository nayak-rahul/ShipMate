package notification;

public class SmsVendor implements NotificationVendor {

    @Override
    public void notify(String recipient, String message) {
        System.out.println("[SMS] To: " + recipient + " | " + message);
    }
}
