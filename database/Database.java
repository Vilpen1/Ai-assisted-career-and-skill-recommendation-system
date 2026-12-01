package database;

import java.sql.*;
/// I made this to test the connection on my laptop which is failing
/// try yours and see if it works

public class Database {
    private static String dbURL = "jdbc:postgresql://localhost:5432/postgres";
    private static String username ;
    private static String password ;
    private static Connection db;


    public Database(String username, String password) {
        this.username = username;
        this.password = password;
    }

/*
* Run Requirements
*
* PostgreSQL is not a file-based Search Engine
* It creates a connection to your localhost using the information below
*
* I request that we all create a user called "kafka", password "kafka123"
* This will allow you to connect to the database
*
* Download and setup PostgreSQL to your laptop and try again*/

    public void Connect() {

        try {
            db = DriverManager.getConnection(dbURL, username, password);
            System.out.println("Connected to database successfully");
        } catch (SQLException e) {
            System.err.println("Connection to database failed! line 27"+e.getMessage());;
        }
    }

    public void Disconnect() throws SQLException {
        try {
            db.close(); //this mf is null and caused the crash
            System.out.println("Disconnection from Database successfully closed");
        } catch (NullPointerException e) {
            System.out.println("Connection datatype 'db' is NULL");
        }
    }

}



