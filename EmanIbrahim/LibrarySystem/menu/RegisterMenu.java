package menu;

import dao.UserDao;
import exception.DatabaseException;
import exception.ValidationException;
import model.users.Role;
import model.users.User;
import services.DataValidation;

import java.sql.Connection;
import java.util.Scanner;

public class RegisterMenu {
    private final Scanner scanner;
    private final Connection connection;
    private final Role role;

    public RegisterMenu(Scanner scanner, Connection connection, Role role) {
        this.scanner = scanner;
        this.connection = connection;
        this.role = role;
    }

    public void show() {
        UserDao userDao = new UserDao(connection);
        while (true) {
            try {
                System.out.print("Name: ");
                String name = scanner.nextLine().trim();
                System.out.print("Phone: ");
                String phone = scanner.nextLine().trim();
                System.out.print("Username: ");
                String username = scanner.nextLine().trim();
                System.out.print("Password: ");
                String password = scanner.nextLine();

                DataValidation.validateName(name);
                DataValidation.validatePhone(phone);
                DataValidation.validateUsername(username);
                DataValidation.validatePassword(password);

                User user = userDao.createUser(username, DataValidation.hashPassword(password), name, phone, role);
                if (user != null) {
                    System.out.println("Registered " + name + " successfully.");
                    return;
                }
            } catch (ValidationException e) {
                System.out.println("Sorry: " + e.getMessage());
            } catch (DatabaseException e) {
                System.out.println("Sorry: " + e.getMessage());
            } catch (RuntimeException e) {
                System.out.println("Sorry: " + e.getMessage());
                return;
            }
        }
    }
}
