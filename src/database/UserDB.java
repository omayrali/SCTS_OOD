package database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import entities.User;
import org.mindrot.jbcrypt.BCrypt;

public class UserDB {

    private Connection conn;

    public UserDB(DBConnection db) {
        this.conn = db.getConnection();
    }

    public void addUser(User u, String role) {
        try {
            String hashedPassword = BCrypt.hashpw(u.getPassword(), BCrypt.gensalt());
            
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("INSERT INTO user (name, email, password, role) VALUES ('"
                    + u.getName() + "', '" + u.getEmail() + "', '" + hashedPassword + "', '" + role + "')");
            System.out.println("User added");
        } catch (Exception e) {
            System.err.println("DATABASE INSERTION ERROR: " + e.toString());
        }
    }

    public void deleteUser(int userId) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("DELETE FROM user WHERE id = " + userId);
            System.out.println("User deleted");
        } catch (Exception e) {
            System.err.println("DATABASE DELETION ERROR: " + e.toString());
        }
    }

    public void updateUser(int userId, String field, String value) {
        try {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("UPDATE user SET " + field + " = '" + value + "' WHERE id = " + userId);
            System.out.println("User updated");
        } catch (Exception e) {
            System.err.println("DATABASE UPDATE ERROR: " + e.toString());
        }
    }

    public ResultSet getUserById(int userId) {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM user WHERE id = " + userId);
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }

    public ResultSet getUserByEmail(String email) {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM user WHERE email = '" + email + "'");
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }

    public ResultSet getAllUsers() {
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("SELECT * FROM user");
        } catch (Exception e) {
            System.err.println("DATABASE QUERY ERROR: " + e.toString());
        }
        return null;
    }
}
