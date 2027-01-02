package library;

import java.sql.SQLException;
import library.menu.FirstMenu;

public class Main {

    public static void main(String[] args) {
        try {
            new FirstMenu().run();
        } catch (SQLException e) {
            System.out.println("Could not use the database: " + e.getMessage());
            
        }
    }
}
