package products;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductRepository {
    private Map<String, Product> products = new HashMap<>();
    
    public void addProduct(Product product) {
        products.put(product.getName(), product);
    }
    
    public Product getProduct(String name) {
        return products.get(name);
    }
    
    public List<Product> getAllProducts() {
        return new ArrayList<>(products.values());
    }
}