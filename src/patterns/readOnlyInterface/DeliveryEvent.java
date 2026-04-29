package patterns.readOnlyInterface;

import entities.Shipment;

public class DeliveryEvent extends SupplyChainEvent {

    private final Shipment shipment;

    public DeliveryEvent(int eventId, String timestamp, String description, int responsibleUserId, Shipment shipment) {
        super(eventId, timestamp, description, responsibleUserId, "Delivery");
        this.shipment = shipment;
    }

    public Shipment getShipment() {
        return shipment;
    }
}
