// OrderDB.java
package database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import entities.Order;

public class OrderDB {

    private Connection conn;

    public OrderDB(DBConnection db) {
        this.conn = db.getConnection();
    }

    public void addOrder(Order o, int retailerId) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("INSERT INTO orderr (order_date, retailer_id, status) VALUES ('"
                    + o.getOrderDate() + "', " + retailerId + ", 'PENDING')");
            System.out.println("Order added");
        } catch (Exception e) {
            System.err.println("DATABASE INSERTION ERROR: " + e.toString());
        }
    }

    public void deleteOrder(int orderId) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("DELETE FROM orderr WHERE id = " + orderId);
            System.out.println("Order deleted");
        } catch (Exception e) {
            System.err.println("DATABASE DELETION ERROR: " + e.toString());
        }
    }

    public void updateOrderStatus(int orderId, String status) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("UPDATE orderr SET status = '" + status + "' WHERE id = " + orderId);
            System.out.println("Order updated");
        } catch (Exception e) {
            System.err.println("DATABASE UPDATE ERROR: " + e.toString());
        }
    }

    public ResultSet getOrderById(int orderId) {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM orderr WHERE id = " + orderId);
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }

    public ResultSet getAllOrders() {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM orderr");
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }

    public void deleteOrdersByRetailer(int retailerId) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("DELETE FROM order_good WHERE order_id IN (SELECT id FROM orderr WHERE retailer_id = " + retailerId + ")");
            stmt.executeUpdate("DELETE FROM orderr WHERE retailer_id = " + retailerId);
        } catch (Exception e) {
            System.err.println("DATABASE DELETION ERROR: " + e.toString());
        }
    }

    public ResultSet getOrdersByRetailer(int retailerId) {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM orderr WHERE retailer_id = " + retailerId);
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }

    public void addGoodToOrder(int orderId, int goodId) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("INSERT INTO order_good (order_id, good_id) VALUES (" + orderId + ", " + goodId + ")");
            System.out.println("Good added to order");
        } catch (Exception e) {
            System.err.println("DATABASE INSERTION ERROR: " + e.toString());
        }
    }

    public ResultSet getGoodsInOrder(int orderId) {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT g.* FROM good g JOIN order_good og ON g.id = og.good_id WHERE og.order_id = " + orderId);
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }
}
