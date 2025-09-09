package service;

class ConcreteShippingService implements ShippingService {
    @Override
    public double calculateShippingCost(double weight, String address) {
        return weight * 3.0;
    }
    
    @Override
    public String generateTrackingNumber() {
        return "SHIP" + (int)(Math.random() * 10000);
    }
}