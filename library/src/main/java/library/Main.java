package library;

import java.sql.SQLException;
import library.menu.FirstMenu;

public class Main {

    public static void main(String[] args) {
        try {
            new FirstMenu().run();
        } catch (SQLException e) {
            System.out.println("Could not use the database: " + e.getMessage());
            System.out.println("Check that:");
            System.out.println("  1. MySQL is running.");
            System.out.println("  2. You ran schema.sql once.");
            System.out.println("  3. USER and PASSWORD in Database.java are correct.");
        }
    }
}
