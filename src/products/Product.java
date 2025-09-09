package products;

public class Product {
    private static final int DEFAULT_QUANTITY = 10;
    private String name;
    private double price;
    private int quantity;
    
    public Product(String name, double price) {
        this.name = name;
        this.price = price;
        this.quantity = DEFAULT_QUANTITY;
    }
    
    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    
    // Getters and setters
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    
    public void decreaseQuantity(int amount) {
        if (amount <= quantity) {
            quantity -= amount;
        }
    }
}

