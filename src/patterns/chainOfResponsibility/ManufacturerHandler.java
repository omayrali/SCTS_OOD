package patterns.chainOfResponsibility;

public class ManufacturerHandler extends LowStockHandler {

    @Override
    public void handleAlert(int goodId, int quantity) {
        System.out.println("Manufacturer handled low-stock alert for Good ID " + goodId
                + " with quantity " + quantity + ". Creating replenishment order.");
    }
}
