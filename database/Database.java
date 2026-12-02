package database;

import java.sql.*;
/// I made this to test the connection on my laptop which is failing
/// try yours and see if it works

public class Database {
    private static String dbURL = "jdbc:postgresql://localhost:5432/postgres";
    private static String username;
    private static String password;
    private static Connection db;


    public Database(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public void Connect() {

        try {
            db = DriverManager.getConnection(dbURL, username, password);
            System.out.println("Connected to database successfully");
        } catch (SQLException e) {
            System.out.println("Connection Failed! Check output console");
        }
    }

    public void Disconnect() throws NullPointerException {
        try {
            db.close();
            System.out.println("database.Database successfully closed");
        } catch (SQLException e) {
            System.out.println("Failed to close database connection");
        }
    }

}



