package patterns.readOnlyInterface;

import entities.Batch;

public class ProductionEvent extends SupplyChainEvent {

    private final Batch batch;

    public ProductionEvent(int eventId, String timestamp, String description, int responsibleUserId, Batch batch) {
        super(eventId, timestamp, description, responsibleUserId, "Production");
        this.batch = batch;
    }

    public Batch getBatch() {
        return batch;
    }
}
