package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private final String userName = "root";
    private final String password = "";
    private final String dbName = "supply_chain_db";

    private Connection conn;

    public DBConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
            conn = DriverManager.getConnection(  "jdbc:mysql://localhost:3306/" + dbName + "?serverTimezone=Africa/Cairo&useSSL=false&allowPublicKeyRetrieval=true",
                userName,
                password);
        } catch (Exception e) {
            System.err.println("DATABASE CONNECTION ERROR: " + e.toString());
        }
    }

    public Connection getConnection() {
        return conn;
    }
}
