
import java.sql.SQLException;
import java.util.Scanner;

import model.Customer;
import model.User;
import service.UserService;
import menu.AdminMenu;
import menu.CustomerMenu;
import menu.LibrarianMenu;
import menu.Menu;

public class Main {

  private static boolean createFirstAdmin(
      Scanner scanner,
      UserService userService) {

    System.out.println("\n===== FIRST ADMIN SETUP =====");

    System.out.print("Enter name: ");
    String name = scanner.nextLine();

    System.out.print("Enter phone: ");
    String phone = scanner.nextLine();

    System.out.print("Enter username: ");
    String username = scanner.nextLine();

    System.out.print("Enter password: ");
    String password = scanner.nextLine();

    System.out.print("Confirm password: ");
    String confirmation = scanner.nextLine();

    if (!password.equals(confirmation)) {
      System.out.println("Passwords do not match.");
      return false;
    }

    try {
      boolean created = userService.registerAdmin(
          name,
          phone,
          username,
          password);

      if (created) {
        System.out.println("First admin created successfully.");
        return true;
      }

      System.out.println("First admin creation failed.");
      return false;

    } catch (IllegalArgumentException e) {
      System.out.println("Invalid input: " + e.getMessage());
      return false;

    } catch (SQLException e) {
      System.out.println("Database error: " + e.getMessage());
      return false;
    }
  }

  public static void main(String[] args) {

    try (Scanner scanner = new Scanner(System.in)) {

      UserService userService = new UserService();

      try {
        if (userService.getAllUsers().isEmpty()) {
          System.out.println("No users found. First admin setup required.");

          if (!createFirstAdmin(scanner, userService)) {
            return;
          }
        }
      } catch (SQLException e) {
        System.out.println("Database error: " + e.getMessage());
        return;
      }

      boolean running = true;

      while (running) {

        System.out.println("\n===== LIBRARY =====");
        System.out.println("1. Log in");
        System.out.println("2. Register");
        System.out.println("3. Exit");
        System.out.print("Choose: ");

        int choice = readInt(scanner);

        switch (choice) {

          case 1 -> {
            User user = login(scanner, userService);

            if (user == null) {
              return;
            }

            Menu menu = switch (user.userRole()) {
              case "CUSTOMER" -> new CustomerMenu(scanner);
              case "LIBRARIAN" -> new LibrarianMenu(scanner);
              case "ADMIN" -> new AdminMenu(scanner);
              default -> throw new IllegalStateException(
                  "Unknown user role: " + user.userRole());
            };

            menu.showMenu(user);
          }

          case 2 -> register(scanner, userService);

          case 3 -> {
            System.out.println("Goodbye.");
            running = false;
          }

          default -> System.out.println("Invalid option.");
        }
      }
    }
  }

  private static User login(
      Scanner scanner,
      UserService userService) {

    int attempts = 3;

    while (attempts > 0) {

      System.out.print("Username: ");
      String username = scanner.nextLine();

      System.out.print("Password: ");
      String password = scanner.nextLine();

      try {

        User user = userService.login(username, password);

        if (user != null) {
          System.out.println("\nLogin successful!");
          System.out.println("Welcome " + user.getName());
          return user;
        }

        attempts--;

        System.out.println("Invalid credentials or inactive account.");
        System.out.println("Remaining attempts: " + attempts);

      } catch (SQLException e) {
        System.out.println("Database error: " + e.getMessage());
        return null;
      }
    }

    System.out.println("Maximum login attempts reached.");
    return null;
  }

  private static void register(
      Scanner scanner,
      UserService userService) {

    System.out.println("\n===== CUSTOMER REGISTRATION =====");

    System.out.print("Enter name: ");
    String name = scanner.nextLine();

    System.out.print("Enter phone: ");
    String phone = scanner.nextLine();

    System.out.print("Enter username: ");
    String username = scanner.nextLine();

    System.out.print("Enter password: ");
    String password = scanner.nextLine();

    System.out.print("Confirm password: ");
    String confirmation = scanner.nextLine();

    if (!password.equals(confirmation)) {
      System.out.println("Passwords do not match.");
      return;
    }

    Customer customer = new Customer(
        0,
        name,
        phone,
        username,
        null);

    try {

      boolean registered = userService.registerCustomer(
          customer,
          password);

      if (registered) {
        System.out.println("Registration successful. You can now log in.");
      } else {
        System.out.println("Registration failed.");
      }

    } catch (IllegalArgumentException e) {
      System.out.println("Registration failed: " + e.getMessage());

    } catch (SQLException e) {
      System.out.println("Database error: " + e.getMessage());
    }
  }

  private static int readInt(Scanner scanner) {

    try {
      return Integer.parseInt(scanner.nextLine().trim());
    } catch (NumberFormatException e) {
      return -1;
    }
  }
}
