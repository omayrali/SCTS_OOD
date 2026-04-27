package patterns.readOnlyInterface;

import entities.Shipment;

public class GoodsReceiptEvent extends SupplyChainEvent {

    private Shipment shipment;

    public GoodsReceiptEvent() {
        super();
        setEventType("GoodsReceipt");
    }

    public GoodsReceiptEvent(int eventId, String timestamp, String description, int responsibleUserId, Shipment shipment) {
        super(eventId, timestamp, description, responsibleUserId);
        this.shipment = shipment;
        setEventType("GoodsReceipt");
    }

    public Shipment getShipment() {
        return shipment;
    }

    public void setShipment(Shipment shipment) {
        this.shipment = shipment;
    }
}
