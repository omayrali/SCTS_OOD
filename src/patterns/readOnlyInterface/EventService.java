package patterns.readOnlyInterface;

import database.EventDB;
import main.Session;
import entities.*;

public class EventService {
    private EventDB eventDB;

    public EventService() {
        this.eventDB = new EventDB(Session.db);
    }

    public ISupplyChainEvent createProductionEvent(String timestamp, String description, Batch batch) {
        SupplyChainEvent e = new ProductionEvent(0, timestamp, description, Session.userId, batch);
        eventDB.addEvent(e, Session.userId, null, null, batch != null ? batch.getBatchId() : null, null, null, null);
        return e;
    }

    public ISupplyChainEvent createDispatchEvent(String timestamp, String description, Shipment shipment) {
        SupplyChainEvent e = new DispatchEvent(0, timestamp, description, Session.userId, shipment);
        eventDB.addEvent(e, Session.userId, null, shipment != null ? shipment.getShipmentId() : null, null, null, null, null);
        return e;
    }

    public ISupplyChainEvent createGoodsReceiptEvent(String timestamp, String description, Shipment shipment) {
        SupplyChainEvent e = new GoodsReceiptEvent(0, timestamp, description, Session.userId, shipment);
        eventDB.addEvent(e, Session.userId, null, shipment != null ? shipment.getShipmentId() : null, null, null, null, null);
        return e;
    }

    public ISupplyChainEvent createStorageEvent(String timestamp, String description, Warehouse warehouse) {
        SupplyChainEvent e = new StorageEvent(0, timestamp, description, Session.userId, warehouse);
        eventDB.addEvent(e, Session.userId, null, null, null, warehouse != null ? warehouse.getWarehouseId() : null, null, null);
        return e;
    }

    public ISupplyChainEvent createRawMaterialRequestEvent(String timestamp, String description, RawMaterial material) {
        SupplyChainEvent e = new RawMaterialRequestEvent(0, timestamp, description, Session.userId, material);
        eventDB.addEvent(e, Session.userId, null, null, null, null, null, material != null ? material.getMaterialId() : null);
        return e;
    }

    public ISupplyChainEvent createRequestOrderEvent(String timestamp, String description, Integer orderId, boolean fulfilled) {
        SupplyChainEvent e = new RequestOrderEvent(0, timestamp, description, Session.userId, orderId, fulfilled);
        eventDB.addEvent(e, Session.userId, null, null, null, null, orderId, null);
        return e;
    }

    public ISupplyChainEvent createInspectionEvent(String timestamp, String description, Good good) {
        SupplyChainEvent e = new InspectionEvent(0, timestamp, description, Session.userId, good);
        eventDB.addEvent(e, Session.userId, good != null ? good.getGoodId() : null, null, null, null, null, null);
        return e;
    }

    public ISupplyChainEvent createDeliveryEvent(String timestamp, String description, Shipment shipment) {
        SupplyChainEvent e = new DeliveryEvent(0, timestamp, description, Session.userId, shipment);
        eventDB.addEvent(e, Session.userId, null, shipment != null ? shipment.getShipmentId() : null, null, null, null, null);
        return e;
    }
}
