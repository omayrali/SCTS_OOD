package patterns.readOnlyInterface;

import entities.Shipment;

public class DispatchEvent extends SupplyChainEvent {

    private Shipment shipment;

    public DispatchEvent() {
        super();
        setEventType("Dispatch");
    }

    public DispatchEvent(int eventId, String timestamp, String description, int responsibleUserId, Shipment shipment) {
        super(eventId, timestamp, description, responsibleUserId);
        this.shipment = shipment;
        setEventType("Dispatch");
    }

    public Shipment getShipment() {
        return shipment;
    }

    public void setShipment(Shipment shipment) {
        this.shipment = shipment;
    }
}
