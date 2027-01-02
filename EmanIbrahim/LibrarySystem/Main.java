import database.DatabaseConnection;
import menu.FirstMenu;

import java.sql.Connection;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in);
             Connection connection = DatabaseConnection.open()) {
            new FirstMenu(scanner, connection);
        } catch (Exception e) {
            System.out.println("The application could not start: " + e.getMessage());
        }
    }
}
