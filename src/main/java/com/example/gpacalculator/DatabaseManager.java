package com.example.gpacalculator;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private static final String DB_URL = "jdbc:sqlite:gpacalculator.db";
    private static Connection connection = null;

    public static void initialize() {
        try {
            connection = DriverManager.getConnection(DB_URL);
            createTables();
        } catch (SQLException e) {
            System.err.println("Database initialization error: " + e.getMessage());
        }
    }

    private static void createTables() throws SQLException {
        String createUsersTable = "CREATE TABLE IF NOT EXISTS users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT UNIQUE NOT NULL, " +
                "password TEXT NOT NULL, " +
                "created_at TEXT NOT NULL" +
                ")";

        String createHistoryTable = "CREATE TABLE IF NOT EXISTS history (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "user_id INTEGER NOT NULL, " +
                "calculation_date TEXT NOT NULL, " +
                "total_credits REAL NOT NULL, " +
                "gpa REAL NOT NULL, " +
                "courses_data TEXT NOT NULL, " +
                "FOREIGN KEY (user_id) REFERENCES users(id)" +
                ")";

        Statement stmt = connection.createStatement();
        stmt.execute(createUsersTable);
        stmt.execute(createHistoryTable);
        stmt.close();
    }

    public static boolean registerUser(String username, String password) {
        String sql = "INSERT INTO users (username, password, created_at) VALUES (?, ?, ?)";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            pstmt.setString(3, LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            pstmt.executeUpdate();
            pstmt.close();
            return true;
        } catch (SQLException e) {
            System.err.println("Registration error: " + e.getMessage());
            return false;
        }
    }

    public static User loginUser(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                User user = new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("created_at")
                );
                rs.close();
                pstmt.close();
                return user;
            }
            rs.close();
            pstmt.close();
        } catch (SQLException e) {
            System.err.println("Login error: " + e.getMessage());
        }
        return null;
    }

    public static void saveHistory(int userId, double totalCredits, double gpa, String coursesData) {
        String sql = "INSERT INTO history (user_id, calculation_date, total_credits, gpa, courses_data) " +
                "VALUES (?, ?, ?, ?, ?)";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, userId);
            pstmt.setString(2, LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            pstmt.setDouble(3, totalCredits);
            pstmt.setDouble(4, gpa);
            pstmt.setString(5, coursesData);
            pstmt.executeUpdate();
            pstmt.close();
        } catch (SQLException e) {
            System.err.println("Save history error: " + e.getMessage());
        }
    }

    public static List<HistoryRecord> getUserHistory(int userId) {
        List<HistoryRecord> history = new ArrayList<>();
        String sql = "SELECT * FROM history WHERE user_id = ? ORDER BY calculation_date DESC";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                HistoryRecord record = new HistoryRecord(
                        rs.getInt("id"),
                        rs.getInt("user_id"),
                        rs.getString("calculation_date"),
                        rs.getDouble("total_credits"),
                        rs.getDouble("gpa"),
                        rs.getString("courses_data")
                );
                history.add(record);
            }
            rs.close();
            pstmt.close();
        } catch (SQLException e) {
            System.err.println("Get history error: " + e.getMessage());
        }
        return history;
    }

    public static void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            System.err.println("Error closing database: " + e.getMessage());
        }
    }
}
