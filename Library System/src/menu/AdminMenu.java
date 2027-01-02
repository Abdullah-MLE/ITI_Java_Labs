package menu;

import model.Item;
import model.User;
import service.AdminService;
import service.ItemService;
import service.UserService;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class AdminMenu extends Menu {

  private final Scanner scanner;
  private final AdminService adminService;
  private final ItemService itemService;
  private final UserService userService;

  public AdminMenu(Scanner scanner) {
    this.scanner = scanner;
    this.adminService = new AdminService();
    this.itemService = new ItemService();
    this.userService = new UserService();
  }

  @Override
  public void showMenu(User user) {

    int choice;

    do {
      System.out.println("\n===== Welcome, " + user.getName() + " (Admin) =====");
      System.out.println("-{Users}-");
      System.out.println("1. Show all users");
      System.out.println("2. Search user by name");
      System.out.println("3. Add a librarian");
      System.out.println("4. Add an admin");
      System.out.println("5. Deactivate a user");
      System.out.println("6. Activate a user");
      System.out.println("7. Reset a user's password");
      System.out.println("-{Items}-");
      System.out.println("8. Show all items");
      System.out.println("9. Search by title");
      System.out.println("10. Change loan period and fine");
      System.out.println("-{Account}-");
      System.out.println("11. Change password");
      System.out.println("12. Log out");
      System.out.print("Choose: ");

      choice = readInt();

      try {
        switch (choice) {
          case 1 -> viewAllUsers(user);
          case 2 -> searchUsersByName(user);
          case 3 -> addLibrarian(user);
          case 4 -> addAdmin(user);
          case 5 -> updateUserStatus(user, false);
          case 6 -> updateUserStatus(user, true);
          case 7 -> resetUserPassword(user);
          case 8 -> viewAllItems();
          case 9 -> searchItemsByTitle();
          case 10 -> updateItemTypeSettings(user);
          case 11 -> changePassword(user);
          case 12 -> System.out.println("Logging out...");
          default -> System.out.println("Invalid option.");
        }

      } catch (SQLException e) {
        System.out.println("Database error: " + e.getMessage());

      } catch (IllegalArgumentException
          | IllegalStateException
          | SecurityException e) {
        System.out.println("Operation failed: " + e.getMessage());
      }

    } while (choice != 12);
  }

  // ==================== User Management ====================

  private void viewAllUsers(User admin) throws SQLException {

    List<User> users = adminService.getAllUsers(admin.getId());

    if (users.isEmpty()) {
      System.out.println("No users found.");
      return;
    }

    System.out.println("\n========== ALL USERS ==========");

    for (User user : users) {
      displayUser(user);
    }
  }

  private void searchUsersByName(User admin) throws SQLException {

    System.out.print("Enter user name: ");
    String name = scanner.nextLine().trim();

    List<User> users = adminService.searchUsersByName(
        admin.getId(), name);

    if (users.isEmpty()) {
      System.out.println("No matching users found.");
      return;
    }

    System.out.println("\n========== SEARCH RESULTS ==========");

    for (User user : users) {
      displayUser(user);
    }
  }

  private void addLibrarian(User admin) throws SQLException {

    System.out.println("\n========== ADD LIBRARIAN ==========");

    System.out.print("Enter name: ");
    String name = scanner.nextLine();

    System.out.print("Enter phone: ");
    String phone = scanner.nextLine();

    System.out.print("Enter username: ");
    String username = scanner.nextLine();

    System.out.print("Enter password: ");
    String password = scanner.nextLine();

    boolean added = adminService.addLibrarian(
        admin.getId(),
        name,
        phone,
        username,
        password);

    if (added) {
      System.out.println("Librarian added successfully.");
    } else {
      System.out.println("Failed to add librarian.");
    }
  }

  private void addAdmin(User admin) throws SQLException {

    System.out.println("\n========== ADD ADMIN ==========");

    System.out.print("Enter name: ");
    String name = scanner.nextLine();

    System.out.print("Enter phone: ");
    String phone = scanner.nextLine();

    System.out.print("Enter username: ");
    String username = scanner.nextLine();

    System.out.print("Enter password: ");
    String password = scanner.nextLine();

    boolean added = adminService.addAdmin(
        admin.getId(),
        name,
        phone,
        username,
        password);

    if (added) {
      System.out.println("Admin added successfully.");
    } else {
      System.out.println("Failed to add admin.");
    }
  }

  private void updateUserStatus(User admin, boolean active)
      throws SQLException {

    System.out.print("Enter user ID: ");
    int userId = readInt();

    if (userId <= 0) {
      System.out.println("Invalid user ID.");
      return;
    }

    boolean updated = adminService.updateUserStatus(
        admin.getId(),
        userId,
        active);

    if (updated) {
      System.out.println(
          active
              ? "User activated successfully."
              : "User deactivated successfully.");
    } else {
      System.out.println("User status could not be updated.");
    }
  }

  private void resetUserPassword(User admin) throws SQLException {

    System.out.print("Enter user ID: ");
    int userId = readInt();

    if (userId <= 0) {
      System.out.println("Invalid user ID.");
      return;
    }

    System.out.print("Enter new password: ");
    String newPassword = scanner.nextLine();

    System.out.print("Confirm new password: ");
    String confirmation = scanner.nextLine();

    if (!newPassword.equals(confirmation)) {
      System.out.println("Passwords do not match.");
      return;
    }

    boolean updated = adminService.resetUserPassword(
        admin.getId(),
        userId,
        newPassword);

    if (updated) {
      System.out.println("Password reset successfully.");
    } else {
      System.out.println("Password could not be reset.");
    }
  }

  // ==================== Item Management ====================

  private void viewAllItems() throws SQLException {

    List<Item> items = itemService.getAllItems();

    if (items.isEmpty()) {
      System.out.println("No items found.");
      return;
    }

    System.out.println("\n========== ALL ITEMS ==========");

    for (Item item : items) {
      displayItem(item);
    }
  }

  private void searchItemsByTitle() throws SQLException {

    System.out.print("Enter item title: ");
    String title = scanner.nextLine().trim();

    if (title.isBlank()) {
      System.out.println("Search title cannot be empty.");
      return;
    }

    List<Item> items = itemService.searchItemsByTitle(title);

    if (items.isEmpty()) {
      System.out.println("No matching items found.");
      return;
    }

    System.out.println("\n========== SEARCH RESULTS ==========");

    for (Item item : items) {
      displayItem(item);
    }
  }

  private void updateItemTypeSettings(User admin) throws SQLException {

    System.out.println("\nSelect item type:");
    System.out.println("1. Book");
    System.out.println("2. Magazine");
    System.out.println("3. DVD");
    System.out.print("Choose: ");

    int typeChoice = readInt();

    String itemType;

    switch (typeChoice) {
      case 1 -> itemType = "BOOK";
      case 2 -> itemType = "MAGAZINE";
      case 3 -> itemType = "DVD";
      default -> {
        System.out.println("Invalid item type.");
        return;
      }
    }

    System.out.print("Enter new loan period in days: ");
    int loanPeriodDays = readInt();

    System.out.print("Enter new daily fine in EGP: ");
    int dailyFine = readInt();

    boolean updated = adminService.updateItemTypeSettings(
        admin.getId(),
        itemType,
        loanPeriodDays,
        dailyFine);

    if (updated) {
      System.out.println("Item settings updated successfully.");
    } else {
      System.out.println("Item settings could not be updated.");
    }
  }

  // ==================== Account ====================

  private void changePassword(User admin) throws SQLException {

    System.out.print("Enter current password: ");
    String oldPassword = scanner.nextLine();

    System.out.print("Enter new password: ");
    String newPassword = scanner.nextLine();

    System.out.print("Confirm new password: ");
    String confirmation = scanner.nextLine();

    if (!newPassword.equals(confirmation)) {
      System.out.println("Passwords do not match.");
      return;
    }

    boolean updated = userService.changePassword(
        admin,
        oldPassword,
        newPassword);

    if (updated) {
      System.out.println("Password changed successfully.");
    } else {
      System.out.println("Password could not be changed.");
    }
  }

  // ==================== Display Helpers ====================

  private void displayUser(User user) {

    System.out.println("\nUser ID: " + user.getId());
    System.out.println("Name: " + user.getName());
    System.out.println("Phone: " + user.getPhone());
    System.out.println("Username: " + user.getUsername());
    System.out.println("Role: " + user.userRole());
    System.out.println(
        "Status: " + (user.isActive() ? "Active" : "Inactive"));
    System.out.println("-----------------------------");
  }

  private void displayItem(Item item) {

    System.out.println("\nItem ID: " + item.getId());
    System.out.println("Title: " + item.getTitle());
    System.out.println("Type: " + item.getItemType());
    System.out.println("Total Copies: " + item.getTotalCopies());
    System.out.println("Available Copies: " + item.getAvailableCopies());
    System.out.println("-----------------------------");
  }

  private int readInt() {

    try {
      return Integer.parseInt(scanner.nextLine().trim());
    } catch (NumberFormatException e) {
      return -1;
    }
  }
}
