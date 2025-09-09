package service;

public interface ShippingService {
    double calculateShippingCost(double weight, String address);
    String generateTrackingNumber();
}