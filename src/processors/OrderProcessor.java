package processors;

import cart.ShoppingCart;
import notifiers.EmailNotifier;
import service.ShippingService;

public class OrderProcessor {
    private final PaymentProcessor paymentProcessor;
    private final EmailNotifier emailNotifier;
    private final ShippingService shippingService;
    
    public OrderProcessor(PaymentProcessor paymentProcessor, 
                         EmailNotifier emailNotifier,
                         ShippingService shippingService) {
        this.paymentProcessor = paymentProcessor;
        this.emailNotifier = emailNotifier;
        this.shippingService = shippingService;
    }
    
    public boolean processOrder(ShoppingCart cart, String customerEmail) {
        double total = cart.calculateTotal();
        
        if (paymentProcessor.processPayment(total)) {
            emailNotifier.sendOrderConfirmation(customerEmail, 
                "Order total: $" + total);
            return true;
        }
        return false;
    }
}