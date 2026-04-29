package patterns.readOnlyInterface;

import entities.Shipment;

public class GoodsReceiptEvent extends SupplyChainEvent {

    private final Shipment shipment;

    public GoodsReceiptEvent(int eventId, String timestamp, String description, int responsibleUserId, Shipment shipment) {
        super(eventId, timestamp, description, responsibleUserId, "GoodsReceipt");
        this.shipment = shipment;
    }

    public Shipment getShipment() {
        return shipment;
    }
}
