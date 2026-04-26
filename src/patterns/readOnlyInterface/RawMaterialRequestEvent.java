package patterns.readOnlyInterface;

import entities.RawMaterial;

public class RawMaterialRequestEvent extends SupplyChainEvent {

    private RawMaterial materialRequested;
    private int quantityRequested;

    public RawMaterialRequestEvent() {
        super();
        setEventType("RawMaterialRequestEvent");
    }

    public RawMaterialRequestEvent(int eventId, String timestamp, String description, int responsibleUserId,
            RawMaterial materialRequested, int quantityRequested) {
        super(eventId, timestamp, description, responsibleUserId);
        this.materialRequested = materialRequested;
        this.quantityRequested = quantityRequested;
        setEventType("RawMaterialRequestEvent");
    }

    public RawMaterial getMaterialRequested() {
        return materialRequested;
    }

    public void setMaterialRequested(RawMaterial materialRequested) {
        this.materialRequested = materialRequested;
    }

    public int getQuantityRequested() {
        return quantityRequested;
    }

    public void setQuantityRequested(int quantityRequested) {
        this.quantityRequested = quantityRequested;
    }
}
