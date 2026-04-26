package main;

import database.*;
import entities.*;
import enums.*;
import patterns.readOnlyInterface.*;
import patterns.strategy.*;
import java.sql.ResultSet;

public class main {

    public static void main(String[] args) throws Exception {

        DBConnection db = new DBConnection();
        System.out.println("=== DB CONNECTION TEST ===");
        if (db.getConnection() != null) {
            System.out.println("Connected successfully!");
        } else {
            System.out.println("Connection FAILED.");
            return;
        }

        // ===== USER =====
        System.out.println("\n=== USER CRUD ===");
        UserDB userDB = new UserDB(db);
        Manufacturer mfr = new Manufacturer("Ali", "ali@test.com", "pass123", "FactoryA");
        userDB.addUser(mfr, "Manufacturer");

        ResultSet rs = userDB.getUserByEmail("ali@test.com");
        if (rs != null && rs.next()) {
            int userId = rs.getInt("user_id");
            System.out.println("User found: " + rs.getString("name") + " ID=" + userId);
            userDB.updateUser(userId, "name", "AliUpdated");
            System.out.println("User updated");
            userDB.deleteUser(userId);
            System.out.println("User deleted");
        }

        // ===== WAREHOUSE =====
        System.out.println("\n=== WAREHOUSE CRUD ===");
        WarehouseDB warehouseDB = new WarehouseDB(db);
        Warehouse w = new Warehouse();
        w.setLocation("Cairo");
        warehouseDB.addWarehouse(w);

        ResultSet wrs = warehouseDB.getAllWarehouses();
        int warehouseId = -1;
        if (wrs != null && wrs.next()) {
            warehouseId = wrs.getInt("warehouse_id");
            System.out.println("Warehouse found: " + wrs.getString("location") + " ID=" + warehouseId);
        }

        // ===== GOOD =====
        System.out.println("\n=== GOOD CRUD ===");
        GoodDB goodDB = new GoodDB(db);
        Good g = new Good("Steel Beam", 150.0f);
        goodDB.addGood(g);

        ResultSet grs = goodDB.getAllGoods();
        int goodId = -1;
        if (grs != null && grs.next()) {
            goodId = grs.getInt("good_id");
            System.out.println("Good found: " + grs.getString("name") + " ID=" + goodId);
        }
        goodDB.updateGood(goodId, "Steel Beam Updated", 175.0f);
        System.out.println("Good updated");

        // ===== RAW MATERIAL =====
        System.out.println("\n=== RAW MATERIAL CRUD ===");
        RawMaterialDB rmDB = new RawMaterialDB(db);
        RawMaterial rm = new RawMaterial("Iron Ore", 50.0f, 200);
        rmDB.addRawMaterial(rm);

        ResultSet rmrs = rmDB.getAllRawMaterials();
        int materialId = -1;
        if (rmrs != null && rmrs.next()) {
            materialId = rmrs.getInt("material_id");
            System.out.println("RawMaterial found: " + rmrs.getString("name") + " ID=" + materialId);
        }
        rmDB.updateQuantity(materialId, 150);
        System.out.println("RawMaterial quantity updated");

        // ===== USER (re-add for FK use) =====
        Manufacturer mfr2 = new Manufacturer("TestMfr", "mfr@test.com", "pass", "Factory1");
        userDB.addUser(mfr2, "Manufacturer");
        ResultSet mfrs = userDB.getUserByEmail("mfr@test.com");
        int manufacturerId = -1;
        if (mfrs != null && mfrs.next()) {
            manufacturerId = mfrs.getInt("user_id");
        }

        Shipper sh = new Shipper("TestShipper", "shipper@test.com", "pass", new java.util.ArrayList<>());
        userDB.addUser(sh, "Shipper");
        ResultSet shrs = userDB.getUserByEmail("shipper@test.com");
        int shipperId = -1;
        if (shrs != null && shrs.next()) {
            shipperId = shrs.getInt("user_id");
        }

        Retailer ret = new Retailer("TestRetailer", "retailer@test.com", "pass");
        userDB.addUser(ret, "Retailer");
        ResultSet retrs = userDB.getUserByEmail("retailer@test.com");
        int retailerId = -1;
        if (retrs != null && retrs.next()) {
            retailerId = retrs.getInt("user_id");
        }

        // ===== BATCH =====
        System.out.println("\n=== BATCH CRUD ===");
        BatchDB batchDB = new BatchDB(db);
        Manufacturer mfrObj = new Manufacturer("TestMfr", "mfr@test.com", "pass", "Factory1");
        Batch b = new Batch(0, 100, "2025-04-27", mfrObj, BatchStatus.PENDING);
        batchDB.addBatch(b);

        ResultSet brs = batchDB.getAllBatches();
        int batchId = -1;
        if (brs != null && brs.next()) {
            batchId = brs.getInt("batch_id");
            System.out.println("Batch found ID=" + batchId);
        }
        batchDB.addGoodToBatch(batchId, goodId);
        System.out.println("Good added to batch");
        batchDB.updateBatchStatus(batchId, "IN_PRODUCTION");
        System.out.println("Batch status updated");

        // ===== SHIPMENT =====
        System.out.println("\n=== SHIPMENT CRUD ===");
        ShipmentDB shipmentDB = new ShipmentDB(db);
        Shipment s = new Shipment("2025-04-27", "2025-05-01", ShipmentState.IN_TRANSIT, new LandShipping());
        shipmentDB.addShipment(s, shipperId);

        ResultSet srs = shipmentDB.getAllShipments();
        int shipmentId = -1;
        if (srs != null && srs.next()) {
            shipmentId = srs.getInt("shipment_id");
            System.out.println("Shipment found ID=" + shipmentId);
        }
        shipmentDB.addGoodToShipment(shipmentId, goodId);
        System.out.println("Good added to shipment");
        shipmentDB.updateShipmentState(shipmentId, "DELIVERED");
        System.out.println("Shipment state updated");

        // ===== ORDER =====
        System.out.println("\n=== ORDER CRUD ===");
        OrderDB orderDB = new OrderDB(db);
        Order o = new Order("2025-04-27", new java.util.ArrayList<>());
        orderDB.addOrder(o, retailerId);

        ResultSet ors = orderDB.getAllOrders();
        int orderId = -1;
        if (ors != null && ors.next()) {
            orderId = ors.getInt("order_id");
            System.out.println("Order found ID=" + orderId);
        }
        orderDB.addGoodToOrder(orderId, goodId);
        System.out.println("Good added to order");
        orderDB.updateOrderStatus(orderId, "DELIVERED");
        System.out.println("Order status updated");

        // ===== INVENTORY =====
        System.out.println("\n=== INVENTORY CRUD ===");
        InventoryDB inventoryDB = new InventoryDB(db);
        Warehouse wObj = new Warehouse();
        wObj.setWarehouseId(warehouseId);
        Inventory inv = new Inventory(0, new java.util.ArrayList<>(), wObj, new java.util.ArrayList<>());
        inventoryDB.addInventory(inv);

        ResultSet invrs = inventoryDB.getInventoryByWarehouse(warehouseId);
        int inventoryId = -1;
        if (invrs != null && invrs.next()) {
            inventoryId = invrs.getInt("inventory_id");
            System.out.println("Inventory found ID=" + inventoryId);
        }

        Good gObj = new Good(goodId);
        InventoryItem item = new InventoryItem(0, 50, gObj, InventoryLevel.HIGH);
        inventoryDB.addInventoryItem(item, inventoryId);
        System.out.println("InventoryItem added");
        inventoryDB.updateInventoryItem(1, 30, "INTERMEDIATE");
        System.out.println("InventoryItem updated");

        // ===== EVENT =====
        System.out.println("\n=== EVENT CRUD ===");
        EventDB eventDB = new EventDB(db);
        SupplyChainEvent event = new DispatchEvent(0, "2025-04-27", "Test dispatch event", manufacturerId, new Shipment(shipmentId));
        eventDB.addEvent(event, manufacturerId, goodId, shipmentId, null, null, null, null);

        ResultSet ers = eventDB.getAllEvents();
        if (ers != null && ers.next()) {
            System.out.println("Event found: type=" + ers.getString("event_type"));
        }

        // ===== AUDIT LOG =====
        System.out.println("\n=== AUDIT LOG CRUD ===");
        AuditLogDB auditDB = new AuditLogDB(db);
        AuditLog log = new AuditLog(0, manufacturerId, "TEST_ACTION");
        log.setDetails("DB test run");
        auditDB.addLog(log);

        ResultSet lrs = auditDB.getAllLogs();
        if (lrs != null && lrs.next()) {
            System.out.println("Log found: action=" + lrs.getString("action"));
        }
        auditDB.deleteLog(lrs != null ? 1 : 1);
        System.out.println("Log deleted");

        System.out.println("\n=== ALL TESTS COMPLETE ===");
    }
}
