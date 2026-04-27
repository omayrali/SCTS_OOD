package database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import entities.RawMaterial;

public class RawMaterialDB {

    private Connection conn;

    public RawMaterialDB(DBConnection db) {
        this.conn = db.getConnection();
    }

    public void addRawMaterial(RawMaterial r) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("INSERT INTO raw_material (name, price, quantity) VALUES ('"
                    + r.getName() + "', " + r.getPrice() + ", " + r.getQuantity() + ")");
            System.out.println("Raw material added");
        } catch (Exception e) {
            System.err.println("DATABASE INSERTION ERROR: " + e.toString());
        }
    }

    public void deleteRawMaterial(int materialId) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("DELETE FROM raw_material WHERE id = " + materialId);
            System.out.println("Raw material deleted");
        } catch (Exception e) {
            System.err.println("DATABASE DELETION ERROR: " + e.toString());
        }
    }

    public void updateQuantity(int materialId, int quantity) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("UPDATE raw_material SET quantity = " + quantity + " WHERE id = " + materialId);
            System.out.println("Raw material updated");
        } catch (Exception e) {
            System.err.println("DATABASE UPDATE ERROR: " + e.toString());
        }
    }

    public ResultSet getRawMaterialById(int materialId) {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM raw_material WHERE id = " + materialId);
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }

    public ResultSet getAllRawMaterials() {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM raw_material");
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }
}
