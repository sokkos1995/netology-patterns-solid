package notifiers;

public interface EmailNotifier {
    void sendOrderConfirmation(String email, String orderDetails);
    void sendShippingNotification(String email, String trackingNumber);
}