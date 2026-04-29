package patterns.readOnlyInterface;

import entities.RawMaterial;

public class RawMaterialRequestEvent extends SupplyChainEvent {

    private final RawMaterial material;

    public RawMaterialRequestEvent(int eventId, String timestamp, String description, int responsibleUserId, RawMaterial material) {
        super(eventId, timestamp, description, responsibleUserId, "RawMaterialRequest");
        this.material = material;
    }

    public RawMaterial getMaterial() {
        return material;
    }
}
