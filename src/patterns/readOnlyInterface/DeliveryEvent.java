package patterns.readOnlyInterface;

import entities.Good;

public class DeliveryEvent extends SupplyChainEvent {

    private Good good;
    
    public DeliveryEvent() {
        super();
        setEventType("Delivery");
    }

    public DeliveryEvent(int eventId, String timestamp, String description, int responsibleUserId, Good good) {
        super(eventId, timestamp, description, responsibleUserId);
        this.good = good;
        setEventType("Delivery");
    }

    public Good getGood() {
        return good;
    }
}
