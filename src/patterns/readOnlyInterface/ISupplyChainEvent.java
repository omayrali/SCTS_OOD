package patterns.readOnlyInterface;

public interface ISupplyChainEvent {

    int getEventId();

    String getTimestamp();

    String getDescription();

    int getResponsibleUserId();

    String getEventType();
}
