package patterns.readOnlyInterface;

import entities.Warehouse;

public class StorageEvent extends SupplyChainEvent {

    private Warehouse warehouse;

    public StorageEvent() {
        super();
        setEventType("Storage");
    }

    public StorageEvent(int eventId, String timestamp, String description, int responsibleUserId, Warehouse warehouse) {
        super(eventId, timestamp, description, responsibleUserId);
        this.warehouse = warehouse;
        setEventType("Storage");
    }

    public Warehouse getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(Warehouse warehouse) {
        this.warehouse = warehouse;
    }
}
