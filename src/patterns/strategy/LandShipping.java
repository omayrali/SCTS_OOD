package patterns.strategy;

public class LandShipping implements ShippingStrategy {

    @Override
    public void ship() {
        System.out.println("Shipping via Land ");
    }

    @Override
    public float calculateCost() {

        return 200.0f;
    }

    @Override
    public String estimateDeliveryTime() {
        return "7 days";
    }
}
