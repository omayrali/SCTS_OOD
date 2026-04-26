package patterns.readOnlyInterface;

import entities.Good;

public class InspectionEvent extends SupplyChainEvent {

    private Good good;

    public InspectionEvent(int eventId, String timestamp, String description, int responsibleUserId, Good good) {
        super(eventId, timestamp, description, responsibleUserId);
        this.good = good;
    }

    public Good getGood() {
        return good;
    }
}
