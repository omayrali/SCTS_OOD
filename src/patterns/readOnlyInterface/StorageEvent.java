package patterns.readOnlyInterface;

import entities.Warehouse;

public class StorageEvent extends SupplyChainEvent {

    private final Warehouse warehouse;

    public StorageEvent(int eventId, String timestamp, String description, int responsibleUserId, Warehouse warehouse) {
        super(eventId, timestamp, description, responsibleUserId, "Storage");
        this.warehouse = warehouse;
    }

    public Warehouse getWarehouse() {
        return warehouse;
    }
}
