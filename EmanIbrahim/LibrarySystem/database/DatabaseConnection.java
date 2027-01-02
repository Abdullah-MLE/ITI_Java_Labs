package database;

import exception.DatabaseException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/LibrarySystem";
    private static final String USER = "eman";
    private static final String PASSWORD = "YourPassword";

    private DatabaseConnection() {
    }

    public static Connection open() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new DatabaseException("Failed to connect to the database", e);
        }
    }
}
