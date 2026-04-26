package patterns.readOnlyInterface;

import entities.Shipment;

public class GoodsReceiptEvent extends SupplyChainEvent {

    private Shipment shipment;

    public GoodsReceiptEvent() {
        super();
        setEventType("GoodsReceiptEvent");
    }

    public GoodsReceiptEvent(int eventId, String timestamp, String description, int responsibleUserId, Shipment shipment) {
        super(eventId, timestamp, description, responsibleUserId);
        this.shipment = shipment;
        setEventType("GoodsReceiptEvent");
    }

    public Shipment getShipment() {
        return shipment;
    }

    public void setShipment(Shipment shipment) {
        this.shipment = shipment;
    }
}
