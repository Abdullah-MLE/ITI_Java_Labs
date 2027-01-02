
package menu;

import model.Item;
import model.Loan;
import model.User;
import service.ItemService;
import service.LoanService;
import service.UserService;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class CustomerMenu extends Menu {

  private final Scanner scanner;
  private final ItemService itemService;
  private final LoanService loanService;
  private final UserService userService;

  public CustomerMenu(Scanner scanner) {
    this.scanner = scanner;
    this.itemService = new ItemService();
    this.loanService = new LoanService();
    this.userService = new UserService();
  }

  @Override
  public void showMenu(User user) {

    int choice;

    do {
      System.out.println("\n===== Welcome, " + user.getName() + " (Customer) =====");
      System.out.println("1. Show all items");
      System.out.println("2. Search by title");
      System.out.println("3. Borrow an item");
      System.out.println("4. My items");
      System.out.println("5. Change password");
      System.out.println("6. Log out");
      System.out.print("Choose: ");

      choice = readInt();

      if (choice == -1) {
        continue;
      }

      try {
        switch (choice) {
          case 1 -> viewAllItems();
          case 2 -> searchItems();
          case 3 -> borrowItem(user);
          case 4 -> viewMyActiveLoans(user);
          case 5 -> changePassword(user);
          case 6 -> System.out.println("Logging out...");
          default -> System.out.println("Invalid option.");
        }

      } catch (SQLException e) {
        System.out.println("Database error: " + e.getMessage());

      } catch (IllegalArgumentException | IllegalStateException e) {
        System.out.println("Operation failed: " + e.getMessage());
      }

    } while (choice != 6);
  }

  private void viewAllItems() throws SQLException {

    List<Item> items = itemService.getAllItems();

    if (items.isEmpty()) {
      System.out.println("No items available.");
      return;
    }

    System.out.println("\n========== ALL ITEMS ==========");

    for (Item item : items) {
      displayItem(item);
    }
  }

  private void searchItems() throws SQLException {

    System.out.print("Enter item title: ");
    String title = scanner.nextLine().trim();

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

  private void borrowItem(User user) throws SQLException {

    System.out.print("Item id: ");
    int itemId = readInt();

    if (itemId == -1) {
      return;
    }

    boolean borrowed = loanService.borrowItem(user.getId(), itemId);

    if (borrowed) {
      System.out.println("Item borrowed successfully.");
    } else {
      System.out.println("Unable to borrow this item.");
    }
  }

  private void viewMyActiveLoans(User user) throws SQLException {

    List<Loan> loans = loanService.getActiveLoansByUser(user.getId());

    if (loans.isEmpty()) {
      System.out.println("You have no active loans.");
      return;
    }

    System.out.println("\n========== MY ITEMS ==========");

    for (Loan loan : loans) {
      System.out.println("Loan ID: " + loan.getId());
      System.out.println("Item ID: " + loan.getItemId());
      System.out.println("Borrow Date: " + loan.getBorrowDate());
      System.out.println("Due Date: " + loan.getDueDate());
      System.out.println("-----------------------------");
    }
  }

  private void changePassword(User user) throws SQLException {

    System.out.print("Enter current password: ");
    String oldPassword = scanner.nextLine();

    System.out.print("Enter new password: ");
    String newPassword = scanner.nextLine();

    System.out.print("Confirm new password: ");
    String confirmPassword = scanner.nextLine();

    if (!newPassword.equals(confirmPassword)) {
      System.out.println("Passwords do not match.");
      return;
    }

    boolean updated = userService.changePassword(
        user,
        oldPassword,
        newPassword);

    if (updated) {
      System.out.println("Password changed successfully.");
    } else {
      System.out.println("Password could not be changed.");
    }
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
      System.out.println("Please type a number from the menu.");
      return -1;
    }
  }
}
