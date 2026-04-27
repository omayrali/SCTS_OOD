package patterns.strategy;

public class AirShipping implements ShippingStrategy {

    @Override
    public void ship() {
        System.out.println("Shipping via Air ");
    }

    @Override
    public float calculateCost() {
        return 500.0f;
    }

    @Override
    public String estimateDeliveryTime() {
        return "2 days";
    }
}
