package patterns.observer;

public class InventoryAuditObserver implements Observer {

    private final String observerName;

    public InventoryAuditObserver(String observerName) {
        this.observerName = observerName;
    }

    @Override
    public void update(String eventMessage) {
        System.out.println("[" + observerName + "] Inventory Notification: " + eventMessage);
    }
}
