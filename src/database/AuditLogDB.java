package database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import entities.AuditLog;

public class AuditLogDB {

    private Connection conn;

    public AuditLogDB(DBConnection db) {
        this.conn = db.getConnection();
    }

    public void addLog(AuditLog log) {
        try {
            Statement stmt = conn.createStatement();
            String details = log.getDetails() != null ? "'" + log.getDetails() + "'" : "NULL";
            stmt.executeUpdate("INSERT INTO audit_log (user_id, action, details) VALUES ("
                    + log.getUserId() + ", '" + log.getAction() + "', " + details + ")");
            System.out.println("Log added");
        } catch (Exception e) {
            System.err.println("DATABASE INSERTION ERROR: " + e.toString());
        }
    }

    public void addLog(int userId, String action, String details) {
        AuditLog log = new AuditLog(0, userId, action);
        log.setDetails(details);
        addLog(log);
    }

    public void deleteLog(int logId) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("DELETE FROM audit_log WHERE id = " + logId);
            System.out.println("Log deleted");
        } catch (Exception e) {
            System.err.println("DATABASE DELETION ERROR: " + e.toString());
        }
    }

    public void deleteLogsByUser(int userId) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("DELETE FROM audit_log WHERE user_id = " + userId);
        } catch (Exception e) {
            System.err.println("DATABASE DELETION ERROR: " + e.toString());
        }
    }

    public ResultSet getAllLogs() {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM audit_log ORDER BY id DESC");
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }

    public ResultSet getLogsByUser(int userId) {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM audit_log WHERE user_id = " + userId);
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }
}
