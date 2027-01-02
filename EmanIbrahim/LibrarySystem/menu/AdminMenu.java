package menu;

import dao.ItemTypeDao;
import dao.UserDao;
import exception.DatabaseException;
import exception.ValidationException;
import model.items.Type;
import model.users.Role;
import model.users.User;
import services.DataValidation;

import java.sql.Connection;
import java.util.Scanner;

public class AdminMenu {
    private final Scanner scanner;
    private final Connection connection;
    private final User user;

    public AdminMenu(Scanner scanner, Connection connection, User user) {
        this.scanner = scanner;
        this.connection = connection;
        this.user = user;
    }

    public void show() {
        UserDao userDao = new UserDao(connection);
        while (true) {
            System.out.println("\n===== Welcome, " + user.getName() + " (Admin) =====");
            System.out.println("Users");
            System.out.println("1. Show all users");
            System.out.println("2. Search user by name");
            System.out.println("3. Add a librarian");
            System.out.println("4. Add an admin");
            System.out.println("5. Deactivate a user");
            System.out.println("6. Activate a user");
            System.out.println("7. Reset a user's password");
            System.out.println("Items");
            System.out.println("8. Show all items");
            System.out.println("9. Search by title");
            System.out.println("10. Change loan period and fine");
            System.out.println("Account");
            System.out.println("11. Change password");
            System.out.println("12. Log out");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        userDao.getAllUsers().forEach(System.out::println);
                        break;
                    case "2":
                        System.out.print("Name part: ");
                        String name = scanner.nextLine().trim();
                        userDao.searchByName(name).forEach(System.out::println);
                        break;
                    case "3":
                        new RegisterMenu(scanner, connection, Role.LIBRARIAN).show();
                        break;
                    case "4":
                        new RegisterMenu(scanner, connection, Role.ADMIN).show();
                        break;
                    case "5":
                        deactivateUser(userDao);
                        break;
                    case "6":
                        activateUser(userDao);
                        break;
                    case "7":
                        resetPassword(userDao);
                        break;
                    case "8":
                        new SearchMenu(scanner, connection).showAll();
                        break;
                    case "9":
                        new SearchMenu(scanner, connection).showAll();
                        break;
                    case "10":
                        changeItemType();
                        break;
                    case "11":
                        changePassword(userDao);
                        break;
                    case "12":
                        System.out.println("Logging out...");
                        return;
                    default:
                        System.out.println("Please type a number from the menu.");
                }
            } catch (DatabaseException | ValidationException e) {
                System.out.println("Sorry: " + e.getMessage());
            }
        }
    }

    private void deactivateUser(UserDao userDao) {
        System.out.print("Username: ");
        String username = scanner.nextLine().trim();
        if (username.equalsIgnoreCase(user.getUsername())) {
            throw new ValidationException("You cannot deactivate yourself.");
        }
        User target = userDao.getUserByUsername(username);
        if (target == null) {
            throw new ValidationException("User was not found.");
        }
        if (target.getRole() == Role.CUSTOMER
                && userDao.HasActiveLoans(target.getId())) {
            throw new ValidationException("A customer with active items cannot be deactivated.");
        }
        if (!userDao.setActive(username, false)) {
            throw new ValidationException("User was not found.");
        }
        System.out.println("User deactivated.");
    }

    private void activateUser(UserDao userDao) {
        System.out.print("Username: ");
        String username = scanner.nextLine().trim();
        if (!userDao.setActive(username, true)) {
            throw new ValidationException("User was not found.");
        }
        System.out.println("User activated.");
    }

    private void resetPassword(UserDao userDao) {
        System.out.print("Username: ");
        String username = scanner.nextLine().trim();
        if (userDao.getUserByUsername(username) == null) {
            throw new ValidationException("User was not found.");
        }
        System.out.print("New password: ");
        String password = scanner.nextLine();
        DataValidation.validatePassword(password);
        if (!userDao.setPasswordByUsername(username,
                DataValidation.hashPassword(password))) {
            throw new ValidationException("User was not found.");
        }
        System.out.println("Password reset successfully.");
    }

    private void changeItemType() {
        System.out.print("Type (1=BOOK, 2=MAGAZINE, 3=DVD): ");
        Type type;
        switch (scanner.nextLine().trim()) {
            case "1": type = Type.BOOK; break;
            case "2": type = Type.MAGAZINE; break;
            case "3": type = Type.DVD; break;
            default: throw new ValidationException("Invalid item type.");
        }
        System.out.print("New loan period in days: ");
        int loanDays = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("New fine per late day: ");
        int fine = Integer.parseInt(scanner.nextLine().trim());
        new ItemTypeDao(connection).updateItemDays(type, loanDays, fine);
        System.out.println("Loan period and fine updated.");
    }

    private void changePassword(UserDao userDao) {
        System.out.print("Old password: ");
        String oldPassword = scanner.nextLine();
        if (!DataValidation.isMatchingPassword(oldPassword, user.getPasswordHash())) {
            throw new ValidationException("Old password is incorrect.");
        }
        System.out.print("New password: ");
        String newPassword = scanner.nextLine();
        DataValidation.validatePassword(newPassword);
        String passwordHash = DataValidation.hashPassword(newPassword);
        if (!userDao.setPassword(user.getId(), passwordHash)) {
            throw new ValidationException("Password could not be changed.");
        }
        user.setPasswordHash(passwordHash);
        System.out.println("Password changed successfully.");
    }
}
