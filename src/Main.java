import cart.ShoppingCart;
import discount.Discount;
import discount.FixedDiscount;
import discount.NoDiscount;
import discount.PercentageDiscount;
import notifiers.EmailNotifier;
import processors.OrderProcessor;
import processors.PaymentProcessor;
import products.DigitalProduct;
import products.PhysicalProduct;
import products.ProductRepository;
import service.OnlineStoreService;
import service.ShippingService;

public class Main {
    public static void main(String[] args) {
        // Добавляем товары
        ProductRepository repository = new ProductRepository();
        repository.addProduct(new PhysicalProduct("Laptop", 999.99, 10, 2.5, "15x10x2"));
        repository.addProduct(new PhysicalProduct("Mouse", 25.99, 50, 0.2, "5x3x2"));
        repository.addProduct(new DigitalProduct("E-book", 9.99, 1000, "https://download.com/ebook"));
        repository.addProduct(new DigitalProduct("Pycharm IDE", 19.99, "https://pycharm.com/"));
        
        // Создаем корзину и применяем скидку
        Discount discount = new PercentageDiscount(10); // 10% скидка
        ShoppingCart cart = new ShoppingCart(discount);
        
        // Добавляем товары в корзину
        cart.addItem(repository.getProduct("Laptop"), 1);
        cart.addItem(repository.getProduct("Mouse"), 2);
        cart.addItem(repository.getProduct("E-book"), 1);
        cart.addItem(repository.getProduct("Pycharm IDE"), 3);
        
        System.out.println("Cart total with 10% discount: $" + cart.calculateTotal());
        
        // Обрабатываем заказы
        PaymentProcessor paymentProcessor = new OnlineStoreService();
        EmailNotifier emailNotifier = new OnlineStoreService();
        ShippingService shippingService = new ShippingService() {
            @Override
            public double calculateShippingCost(double weight, String address) {
                return weight * 2.5; // $2.5 per kg
            }
            
            @Override
            public String generateTrackingNumber() {
                return "TRK" + System.currentTimeMillis();
            }
        };
        
        OrderProcessor orderProcessor = new OrderProcessor(
            paymentProcessor, emailNotifier, shippingService);
        
        boolean orderSuccess = orderProcessor.processOrder(cart, "customer@example.com");
        System.out.println("Order processed successfully: " + orderSuccess);
        
        // Демонстрация разных скидок
        System.out.println("\n--- Different Discount Strategies ---");
        
        Discount[] discounts = {
            new NoDiscount(),
            new PercentageDiscount(15),
            new FixedDiscount(50)
        };
        
        for (Discount d : discounts) {
            ShoppingCart testCart = new ShoppingCart(d);
            testCart.addItem(repository.getProduct("Laptop"), 1);
            System.out.println("Discount type: " + d.getClass().getSimpleName() + 
                             ", Total: $" + testCart.calculateTotal());
        }
    }
}
