package patterns.readOnlyInterface;

import entities.Batch;

public class ProductionEvent extends SupplyChainEvent {

    private Batch batch;

    public ProductionEvent() {
        super();
        setEventType("Production");
    }

    public ProductionEvent(int eventId, String timestamp, String description, int responsibleUserId, Batch batch) {
        super(eventId, timestamp, description, responsibleUserId);
        this.batch = batch;
        setEventType("Production");
    }

    public Batch getBatch() {
        return batch;
    }

    public void setBatch(Batch batch) {
        this.batch = batch;
    }
}
