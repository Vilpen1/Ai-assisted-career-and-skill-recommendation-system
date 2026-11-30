package database;

import java.sql.*;
/// I made this to test the connection on my laptop which is failing
/// try yours and see if it works

public class Database {
    private static String dbURL = "jdbc:postgresql://localhost:5432/postgres";
    private static String username ;
    private static String password ;
    private static Connection db;


    public Database() {

    }



    public void Connect() {

        try {
            db = DriverManager.getConnection(dbURL, username, password);
            System.out.println("Connected to database successfully");
        } catch (SQLException e) {
            System.out.println("Connection Failed! Check output console");
        }
    }

    public void Disconnect() throws SQLException {
        try {
            db.close(); //this mf is null and caused the crash
            System.out.println("database.Database successfully closed");
        } catch (NullPointerException e) {
            System.out.println("Connection datatype 'db' is NULL");
        }
    }

}



