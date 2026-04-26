package patterns.strategy;

public interface ShippingStrategy {

    void ship();

    float calculateCost();

    String estimateDeliveryTime();
}
