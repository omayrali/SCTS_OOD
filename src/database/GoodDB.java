package database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import entities.Good;

public class GoodDB {

    private Connection conn;

    public GoodDB(DBConnection db) {
        this.conn = db.getConnection();
    }

    public void addGood(Good g) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("INSERT INTO good (name, price) VALUES ('" + g.getName() + "', " + g.getPrice() + ")");
            System.out.println("Good added");
        } catch (Exception e) {
            System.err.println("DATABASE INSERTION ERROR: " + e.toString());
        }
    }

    public void deleteGood(int goodId) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("DELETE FROM good WHERE id = " + goodId);
            System.out.println("Good deleted");
        } catch (Exception e) {
            System.err.println("DATABASE DELETION ERROR: " + e.toString());
        }
    }

    public void updateGood(int goodId, String name, float price) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("UPDATE good SET name = '" + name + "', price = " + price + " WHERE id = " + goodId);
            System.out.println("Good updated");
        } catch (Exception e) {
            System.err.println("DATABASE UPDATE ERROR: " + e.toString());
        }
    }

    public void updateInspection(int goodId, String inspectionDate, String inspectionResult) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("UPDATE good SET inspection_date = '" + inspectionDate
                    + "', inspection_result = '" + inspectionResult + "' WHERE id = " + goodId);
            System.out.println("Good inspection updated");
        } catch (Exception e) {
            System.err.println("DATABASE UPDATE ERROR: " + e.toString());
        }
    }

    public ResultSet getGoodById(int goodId) {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM good WHERE id = " + goodId);
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }

    public ResultSet getAllGoods() {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM good");
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }
}
