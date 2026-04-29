package database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import entities.Shipment;

public class ShipmentDB {

    private Connection conn;

    public ShipmentDB(DBConnection db) {
        this.conn = db.getConnection();
    }

    public void addShipment(Shipment s, int shipperId) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("INSERT INTO shipment (shipment_date, delivery_date, state, shipper_id, shipping_strategy) VALUES ('"
                    + s.getShipmentDate() + "', '" + s.getDeliveryDate() + "', '"
                    + s.getShipmentState() + "', " + shipperId + ", '"
                    + s.getShippingStrategy().getClass().getSimpleName().replace("Shipping", "") + "')");
            System.out.println("Shipment added");
        } catch (Exception e) {
            System.err.println("DATABASE INSERTION ERROR: " + e.toString());
        }
    }

    public void deleteShipment(int shipmentId) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("DELETE FROM shipment WHERE id = " + shipmentId);
            System.out.println("Shipment deleted");
        } catch (Exception e) {
            System.err.println("DATABASE DELETION ERROR: " + e.toString());
        }
    }

    public void updateShipmentState(int shipmentId, String state) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("UPDATE shipment SET state = '" + state + "' WHERE id = " + shipmentId);
            System.out.println("Shipment updated");
        } catch (Exception e) {
            System.err.println("DATABASE UPDATE ERROR: " + e.toString());
        }
    }

    public ResultSet getShipmentById(int shipmentId) {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM shipment WHERE id = " + shipmentId);
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }

    public ResultSet getAllShipments() {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM shipment");
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }

    public void deleteShipmentsByShipper(int shipperId) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("DELETE FROM shipment_good WHERE shipment_id IN (SELECT id FROM shipment WHERE shipper_id = " + shipperId + ")");
            stmt.executeUpdate("DELETE FROM shipment WHERE shipper_id = " + shipperId);
        } catch (Exception e) {
            System.err.println("DATABASE DELETION ERROR: " + e.toString());
        }
    }

    public ResultSet getShipmentsByShipper(int shipperId) {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM shipment WHERE shipper_id = " + shipperId);
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }

    public void addGoodToShipment(int shipmentId, int goodId) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("INSERT INTO shipment_good (shipment_id, good_id) VALUES (" + shipmentId + ", " + goodId + ")");
            System.out.println("Good added to shipment");
        } catch (Exception e) {
            System.err.println("DATABASE INSERTION ERROR: " + e.toString());
        }
    }

    public ResultSet getGoodsInShipment(int shipmentId) {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT g.* FROM good g JOIN shipment_good sg ON g.id = sg.good_id WHERE sg.shipment_id = " + shipmentId);
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }

    public boolean existsShipment(int shipmentId) {
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT id FROM shipment WHERE id = " + shipmentId);
            return rs.next();
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return false;
    }
}
