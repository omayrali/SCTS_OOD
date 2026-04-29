package database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import entities.Inventory;
import entities.InventoryItem;

public class InventoryDB {

    private Connection conn;

    public InventoryDB(DBConnection db) {
        this.conn = db.getConnection();
    }

    public void addInventory(Inventory inv) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("INSERT INTO inventory (warehouse_id) VALUES (" + inv.getWarehouse().getWarehouseId() + ")");
            System.out.println("Inventory added");
        } catch (Exception e) {
            System.err.println("DATABASE INSERTION ERROR: " + e.toString());
        }
    }

    public void deleteInventory(int inventoryId) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("DELETE FROM inventory WHERE id = " + inventoryId);
            System.out.println("Inventory deleted");
        } catch (Exception e) {
            System.err.println("DATABASE DELETION ERROR: " + e.toString());
        }
    }

    public ResultSet getInventoryById(int inventoryId) {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM inventory WHERE id = " + inventoryId);
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }

    public ResultSet getInventoryByWarehouse(int warehouseId) {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM inventory WHERE warehouse_id = " + warehouseId);
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }

    public void addInventoryItem(InventoryItem item, int inventoryId) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("INSERT INTO inventory_item (inventory_id, good_id, quantity, inventory_level) VALUES ("
                    + inventoryId + ", " + item.getGood().getGoodId() + ", "
                    + item.getQuantity() + ", '" + item.getInventoryLevel() + "')");
            System.out.println("Inventory item added");
        } catch (Exception e) {
            System.err.println("DATABASE INSERTION ERROR: " + e.toString());
        }
    }

    public void deleteInventoryItem(int itemId) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("DELETE FROM inventory_item WHERE id = " + itemId);
            System.out.println("Inventory item deleted");
        } catch (Exception e) {
            System.err.println("DATABASE DELETION ERROR: " + e.toString());
        }
    }

    public void updateInventoryItem(int itemId, int quantity, String level) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("UPDATE inventory_item SET quantity = " + quantity
                    + ", inventory_level = '" + level + "' WHERE id = " + itemId);
            System.out.println("Inventory item updated");
        } catch (Exception e) {
            System.err.println("DATABASE UPDATE ERROR: " + e.toString());
        }
    }

    public ResultSet getItemsByInventory(int inventoryId) {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM inventory_item WHERE inventory_id = " + inventoryId);
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }

    public boolean existsInventoryItem(int itemId) {
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT id FROM inventory_item WHERE id = " + itemId);
            return rs.next();
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return false;
    }

    public ResultSet getAllInventoryItems() {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM inventory_item ORDER BY id DESC");
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }

    public ResultSet getItemByGoodId(int goodId) {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM inventory_item WHERE good_id = " + goodId + " LIMIT 1");
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }
}
