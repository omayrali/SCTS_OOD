package main;

import database.DBConnection;

public class Session {
    public static int userId;
    public static String role;
    public static String name;
    public static DBConnection db = new database.DBConnection();
}
