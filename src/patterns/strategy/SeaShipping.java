package patterns.strategy;

public class SeaShipping implements ShippingStrategy {

    @Override
    public void ship() {
        System.out.println("Shipping via Sea ");
    }

    @Override
    public float calculateCost() {
        return 100.0f;
    }

    @Override
    public String estimateDeliveryTime() {
        return "21 days";
    }
}
