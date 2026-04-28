package database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import entities.Warehouse;

public class WarehouseDB {

    private Connection conn;

    public WarehouseDB(DBConnection db) {
        this.conn = db.getConnection();
    }

    public void addWarehouse(Warehouse w) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("INSERT INTO warehouse (location) VALUES ('" + w.getLocation() + "')");
            System.out.println("Warehouse added");
        } catch (Exception e) {
            System.err.println("DATABASE INSERTION ERROR: " + e.toString());
        }
    }

    public void deleteWarehouse(int warehouseId) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("DELETE FROM warehouse WHERE id = " + warehouseId);
            System.out.println("Warehouse deleted");
        } catch (Exception e) {
            System.err.println("DATABASE DELETION ERROR: " + e.toString());
        }
    }

    public void updateWarehouse(int warehouseId, String location) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("UPDATE warehouse SET location = '" + location + "' WHERE id = " + warehouseId);
            System.out.println("Warehouse updated");
        } catch (Exception e) {
            System.err.println("DATABASE UPDATE ERROR: " + e.toString());
        }
    }

    public ResultSet getWarehouseById(int warehouseId) {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM warehouse WHERE id = " + warehouseId);
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }

    public ResultSet getAllWarehouses() {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM warehouse");
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }

    public int getWarehouseCount() {
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) AS total FROM warehouse");
            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return 0;
    }
}
