package database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class NotificationDB {

    private Connection conn;

    public NotificationDB(DBConnection db) {
        this.conn = db.getConnection();
    }

    public void addNotification(int userId, String message) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("INSERT INTO notification (user_id, message, seen) VALUES ("
                    + userId + ", '" + message + "', 0)");
            System.out.println("Notification added");
        } catch (Exception e) {
            System.err.println("DATABASE INSERTION ERROR: " + e.toString());
        }
    }

    public ResultSet getUnseenByUser(int userId) {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM notification WHERE user_id = " + userId + " AND seen = 0");
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }

    public void deleteByUser(int userId) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("DELETE FROM notification WHERE user_id = " + userId);
        } catch (Exception e) {
            System.err.println("DATABASE DELETION ERROR: " + e.toString());
        }
    }

    public void markAllSeenForUser(int userId) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("UPDATE notification SET seen = 1 WHERE user_id = " + userId);
        } catch (Exception e) {
            System.err.println("DATABASE UPDATE ERROR: " + e.toString());
        }
    }
}
