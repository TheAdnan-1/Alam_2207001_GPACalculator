package com.example.gpacalculator;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Database {

    private static Connection conn;

    public static void connect() {
        try {
            conn = DriverManager.getConnection("jdbc:sqlite:gpa.db");
            System.out.println("Connected to database!");
            String sql = "CREATE TABLE IF NOT EXISTS courses (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "cName TEXT," +
                    "cCode TEXT," +
                    "credit REAL," +
                    "t1Name TEXT," +
                    "t2Name TEXT," +
                    "grade TEXT," +
                    "point REAL)";
            Statement stmt = conn.createStatement();
            stmt.execute(sql);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() {
        return conn;
    }
}
