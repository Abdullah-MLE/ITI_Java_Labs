package menu;

import dao.UserDao;
import exception.ValidationException;
import model.users.Role;
import services.DataValidation;

import java.sql.Connection;
import java.util.Scanner;

public class FirstMenu {
    private final Scanner scanner;
    private final Connection connection;

    public FirstMenu(Scanner scanner, Connection connection) {
        this.scanner = scanner;
        this.connection = connection;
        this.show();
    }

    public void show() {
        UserDao userDao = new UserDao(connection);
        if (!userDao.hasAnyUser()) {
            System.out.println("No users exist. Please create the first admin.");
            new RegisterMenu(scanner, connection, Role.ADMIN).show();
        }
        while (true) {
            System.out.println("\n===== LIBRARY =====");
            System.out.println("1. Log in");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" :
                    new LoginMenu(scanner, connection).show();
                case "2" :
                    new RegisterMenu(scanner, connection, Role.CUSTOMER).show();
                case "3" :
                    System.out.println("Goodbye.");
                    return;
                default:
                    System.out.println("Please type a number from the menu.");
            }
        }
    }
}
