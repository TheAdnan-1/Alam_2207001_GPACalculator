package com.example.gpacalculator;

import java.sql.*;

public class Database {

    private static Connection conn;

    public static void connect() {
        try {
            conn = DriverManager.getConnection("jdbc:sqlite:gpa.db");
            System.out.println("Connected to SQLite!");

            String sql = "CREATE TABLE IF NOT EXISTS courses (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "cName TEXT," +
                    "cCode TEXT," +
                    "credit REAL," +
                    "t1Name TEXT," +
                    "t2Name TEXT," +
                    "grade TEXT," +
                    "point REAL)";
            conn.createStatement().execute(sql);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Connection getConn() {
        return conn;
    }
}
