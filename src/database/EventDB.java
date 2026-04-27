package database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import patterns.readOnlyInterface.SupplyChainEvent;

public class EventDB {

    private Connection conn;

    public EventDB(DBConnection db) {
        this.conn = db.getConnection();
    }

    public void addEvent(SupplyChainEvent e, int responsibleUserId,
            Integer goodId, Integer shipmentId, Integer batchId,
            Integer orderId, Integer warehouseId, Integer materialId) {
        try {
            Statement stmt = conn.createStatement();
            String gid = goodId != null ? goodId.toString() : "NULL";
            String sid = shipmentId != null ? shipmentId.toString() : "NULL";
            String bid = batchId != null ? batchId.toString() : "NULL";
            String oid = orderId != null ? orderId.toString() : "NULL";
            String wid = warehouseId != null ? warehouseId.toString() : "NULL";
            String mid = materialId != null ? materialId.toString() : "NULL";
            stmt.executeUpdate("INSERT INTO supply_chain_event (event_type, timestamp, description, responsible_user_id, good_id, shipment_id, batch_id, order_id, warehouse_id, material_id) VALUES ('"
                    + e.getEventType() + "', '" + e.getTimestamp() + "', '" + e.getDescription() + "', "
                    + responsibleUserId + ", " + gid + ", " + sid + ", " + bid + ", " + oid + ", " + wid + ", " + mid + ")");
            System.out.println("Event added");
        } catch (Exception ex) {
            System.err.println("DATABASE INSERTION ERROR: " + ex.toString());
        }
    }

    public ResultSet getEventsByGood(int goodId) {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM supply_chain_event WHERE good_id = " + goodId + " ORDER BY id ASC");
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }

    public ResultSet getAllEvents() {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM supply_chain_event ORDER BY id DESC");
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }

    public ResultSet getEventsByShipment(int shipmentId) {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM supply_chain_event WHERE shipment_id = " + shipmentId);
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }

    public ResultSet getEventsByUser(int userId) {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM supply_chain_event WHERE responsible_user_id = " + userId);
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }
}
