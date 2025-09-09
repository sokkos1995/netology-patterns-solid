package cart;

import java.util.ArrayList;
import java.util.List;

import discount.Discount;
import products.Product;


public class ShoppingCart {
    private List<Product> items = new ArrayList<>();
    private Discount discountStrategy;
    
    public ShoppingCart(Discount discountStrategy) {
        this.discountStrategy = discountStrategy;
    }
    
    public void addItem(Product product, int quantity) {
        for (int i = 0; i < quantity; i++) {
            items.add(product);
        }
    }
    
    public double calculateTotal() {
        // double total = items.stream()
        //     .mapToDouble(Product::getPrice)
        //     .sum();
        double total = 0;
        for (Product item : items) {
            total += item.getPrice();
        }        
        
        return discountStrategy.applyDiscount(total);
    }
    
    public List<Product> getItems() {
        return new ArrayList<>(items);
    }
}
