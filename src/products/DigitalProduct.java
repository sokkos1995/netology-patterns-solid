package products;

public class DigitalProduct extends Product {
    private String downloadLink;

    public DigitalProduct(String name, double price, String downloadLink) {
        super(name, price);
        this.downloadLink = downloadLink;
    }    
    
    public DigitalProduct(String name, double price, int quantity, String downloadLink) {
        super(name, price, quantity);
        this.downloadLink = downloadLink;
    }
    
    public String getDownloadLink() { return downloadLink; }
    
    // Override methods if needed, but maintain same behavior
    @Override
    public void decreaseQuantity(int amount) {
        // Digital products have unlimited "quantity" in terms of copies
        // But we still track license counts
        super.decreaseQuantity(amount);
    }
}