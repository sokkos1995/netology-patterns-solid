package service;

import processors.PaymentProcessor;
import notifiers.EmailNotifier;

public class OnlineStoreService implements PaymentProcessor, EmailNotifier {
    @Override
    public boolean processPayment(double amount) {
        // Process payment logic
        System.out.println("Processing payment of $" + amount);
        return true;
    }
    
    @Override
    public String getPaymentMethod() {
        return "Credit Card";
    }
    
    @Override
    public void sendOrderConfirmation(String email, String orderDetails) {
        System.out.println("Sending confirmation to: " + email);
    }
    
    @Override
    public void sendShippingNotification(String email, String trackingNumber) {
        System.out.println("Shipping notification to: " + email);
    }
}