package patterns.readOnlyInterface;

public class SupplyChainEvent implements ISupplyChainEvent {
    private final int eventId;
    private final String timestamp;
    private final String description;
    private final int responsibleUserId;
    private final String eventType;

    public SupplyChainEvent(int eventId, String timestamp, String description,
                             int responsibleUserId, String eventType) {
        this.eventId = eventId;
        this.timestamp = timestamp;
        this.description = description;
        this.responsibleUserId = responsibleUserId;
        this.eventType = eventType;
    }

    public int getEventId() { return eventId; }
    public String getTimestamp() { return timestamp; }
    public String getDescription() { return description; }
    public int getResponsibleUserId() { return responsibleUserId; }
    public String getEventType() { return eventType; }
}
