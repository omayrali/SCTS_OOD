package patterns.readOnlyInterface;

import entities.Shipment;

public class DispatchEvent extends SupplyChainEvent {

    private final Shipment shipment;

    public DispatchEvent(int eventId, String timestamp, String description, int responsibleUserId, Shipment shipment) {
        super(eventId, timestamp, description, responsibleUserId, "Dispatch");
        this.shipment = shipment;
    }

    public Shipment getShipment() {
        return shipment;
    }
}
