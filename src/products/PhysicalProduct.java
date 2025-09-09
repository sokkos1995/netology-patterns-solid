package products;

public class PhysicalProduct extends Product {
    private double weight;
    private String dimensions;
    
    public PhysicalProduct(String name, double price, int quantity, 
                          double weight, String dimensions) {
        super(name, price, quantity);
        this.weight = weight;
        this.dimensions = dimensions;
    }
    
    public double getWeight() { return weight; }
    public String getDimensions() { return dimensions; }
}