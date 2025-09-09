package discount;

public class FixedDiscount implements Discount {
    private double fixedAmount;
    
    public FixedDiscount(double fixedAmount) {
        this.fixedAmount = fixedAmount;
    }
    
    @Override
    public double applyDiscount(double originalPrice) {
        return Math.max(0, originalPrice - fixedAmount);
    }
}