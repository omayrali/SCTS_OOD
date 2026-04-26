package patterns.readOnlyInterface;

import entities.Shipment;

public class DispatchEvent extends SupplyChainEvent {

    private Shipment shipment;

    public DispatchEvent() {
        super();
        setEventType("DispatchEvent");
    }

    public DispatchEvent(int eventId, String timestamp, String description, int responsibleUserId, Shipment shipment) {
        super(eventId, timestamp, description, responsibleUserId);
        this.shipment = shipment;
        setEventType("DispatchEvent");
    }

    public Shipment getShipment() {
        return shipment;
    }

    public void setShipment(Shipment shipment) {
        this.shipment = shipment;
    }
}
