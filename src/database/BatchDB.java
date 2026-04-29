package database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import entities.Batch;

public class BatchDB {

    private Connection conn;

    public BatchDB(DBConnection db) {
        this.conn = db.getConnection();
    }

    public void addBatch(Batch b, int manufacturerId) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("INSERT INTO batch (quantity_produced, production_date, manufacturer_id, status) VALUES ("
                    + b.getQuantityProduced() + ", '" + b.getProductionDate() + "', "
                    + manufacturerId + ", '" + b.getStatus() + "')");
            System.out.println("Batch added");
        } catch (Exception e) {
            System.err.println("DATABASE INSERTION ERROR: " + e.toString());
        }
    }

    public int addBatchReturnId(Batch b, int manufacturerId) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("INSERT INTO batch (quantity_produced, production_date, manufacturer_id, status) VALUES ("
                    + b.getQuantityProduced() + ", '" + b.getProductionDate() + "', "
                    + manufacturerId + ", '" + b.getStatus() + "')", Statement.RETURN_GENERATED_KEYS);
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            System.err.println("DATABASE INSERTION ERROR: " + e.toString());
        }
        return -1;
    }

    public void deleteBatch(int batchId) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("DELETE FROM batch WHERE id = " + batchId);
            System.out.println("Batch deleted");
        } catch (Exception e) {
            System.err.println("DATABASE DELETION ERROR: " + e.toString());
        }
    }

    public void updateBatchStatus(int batchId, String status) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("UPDATE batch SET status = '" + status + "' WHERE id = " + batchId);
            System.out.println("Batch updated");
        } catch (Exception e) {
            System.err.println("DATABASE UPDATE ERROR: " + e.toString());
        }
    }

    public ResultSet getBatchById(int batchId) {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM batch WHERE id = " + batchId);
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }

    public ResultSet getAllBatches() {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM batch");
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }

    public void deleteBatchesByManufacturer(int manufacturerId) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("DELETE FROM batch_good WHERE batch_id IN (SELECT id FROM batch WHERE manufacturer_id = " + manufacturerId + ")");
            stmt.executeUpdate("DELETE FROM batch WHERE manufacturer_id = " + manufacturerId);
        } catch (Exception e) {
            System.err.println("DATABASE DELETION ERROR: " + e.toString());
        }
    }

    public ResultSet getBatchesByManufacturer(int manufacturerId) {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM batch WHERE manufacturer_id = " + manufacturerId);
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }

    public void addGoodToBatch(int batchId, int goodId) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("INSERT INTO batch_good (batch_id, good_id) VALUES (" + batchId + ", " + goodId + ")");
            System.out.println("Good added to batch");
        } catch (Exception e) {
            System.err.println("DATABASE INSERTION ERROR: " + e.toString());
        }
    }

    public ResultSet getGoodsInBatch(int batchId) {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT g.* FROM good g JOIN batch_good bg ON g.id = bg.good_id WHERE bg.batch_id = " + batchId);
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }
}
