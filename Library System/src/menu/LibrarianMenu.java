
package menu;

import model.Book;
import model.DVD;
import model.Item;
import model.Loan;
import model.Magazine;
import model.User;
import model.ItemBorrowStats;

import service.ItemService;
import service.LoanService;
import service.UserService;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import exception.InvalidSearchException;

public class LibrarianMenu extends Menu {

  private final Scanner scanner;
  private final ItemService itemService;
  private final LoanService loanService;
  private final UserService userService;

  public LibrarianMenu(Scanner scanner) {
    this.scanner = scanner;
    this.itemService = new ItemService();
    this.loanService = new LoanService();
    this.userService = new UserService();
  }

  @Override
  public void showMenu(User user) {

    int choice;

    do {
      System.out.println("\n===== Welcome, " + user.getName() + " (Librarian) =====");

      System.out.println("\n-{Items}-");
      System.out.println("1. Show all items");
      System.out.println("2. Search by title");
      System.out.println("3. Add an item");
      System.out.println("4. Remove an item");

      System.out.println("\n-{Loans}-");
      System.out.println("5. Return an item");
      System.out.println("6. Return all items of a customer");
      System.out.println("7. Show a customer's items");
      System.out.println("8. Late items");
      System.out.println("9. Report");

      System.out.println("\n-{Account}-");
      System.out.println("10. Change password");
      System.out.println("11. Log out");

      System.out.print("Choose: ");

      choice = readInt();

      if (choice == -1) {
        continue;
      }

      try {
        switch (choice) {
          case 1 -> viewAllItems();
          case 2 -> searchItems();
          case 3 -> addItem();
          case 4 -> removeItem();
          case 5 -> returnItem();
          case 6 -> returnAllItems();
          case 7 -> viewCustomerItems();
          case 8 -> viewOverdueLoans();
          case 9 -> viewReport();
          case 10 -> changePassword(user);
          case 11 -> System.out.println("Logging out...");
          default -> System.out.println("Invalid option.");
        }

      } catch (InvalidSearchException e) {
        System.out.println("Search error: " + e.getMessage());

      } catch (SQLException e) {
        System.out.println("Database error: " + e.getMessage());

      } catch (IllegalArgumentException | IllegalStateException e) {
        System.out.println("Operation failed: " + e.getMessage());
      }

    } while (choice != 11);
  }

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

  private void addItem() throws SQLException {

    System.out.print("Enter item title: ");
    String title = scanner.nextLine();

    System.out.println("Select item type:");
    System.out.println("1. Book");
    System.out.println("2. Magazine");
    System.out.println("3. DVD");
    System.out.print("Choose type: ");

    int typeChoice = readInt();

    if (typeChoice == -1) {
      return;
    }

    System.out.print("Enter total copies: ");
    int totalCopies = readInt();

    if (totalCopies == -1) {
      return;
    }

    Item item;

    switch (typeChoice) {
      case 1 -> item = new Book(title, totalCopies);
      case 2 -> item = new Magazine(title, totalCopies);
      case 3 -> item = new DVD(title, totalCopies);
      default -> {
        System.out.println("Invalid item type.");
        return;
      }
    }

    boolean added = itemService.addItem(item);

    if (added) {
      System.out.println("Item added successfully.");
    } else {
      System.out.println("Failed to add item.");
    }
  }

  private void removeItem() throws SQLException {

    System.out.print("Enter item ID: ");
    int itemId = readInt();

    if (itemId == -1) {
      return;
    }

    boolean removed = itemService.removeItem(itemId);

    if (removed) {
      System.out.println("Item removed successfully.");
    } else {
      System.out.println("Item could not be removed.");
    }
  }

  private void returnItem() throws SQLException {

    System.out.print("Enter loan ID: ");
    int loanId = readInt();

    if (loanId == -1) {
      return;
    }

    boolean returned = loanService.returnItem(loanId);

    if (returned) {
      System.out.println("Item returned successfully.");
    } else {
      System.out.println("Item could not be returned.");
    }
  }

  private void returnAllItems() throws SQLException {

    System.out.print("Enter customer ID: ");
    int userId = readInt();

    if (userId == -1) {
      return;
    }

    int returnedCount = loanService.returnAllItems(userId);

    if (returnedCount == 0) {
      System.out.println("No active loans found for this customer.");
    } else {
      System.out.println(returnedCount + " item(s) returned successfully.");
    }
  }

  private void viewCustomerItems() throws SQLException {

    System.out.print("Enter customer ID: ");
    int userId = readInt();

    if (userId == -1) {
      return;
    }

    List<Loan> loans = loanService.getActiveLoansByUser(userId);

    if (loans.isEmpty()) {
      System.out.println("This customer has no active loans.");
      return;
    }

    System.out.println("\n========== CUSTOMER'S ITEMS ==========");

    for (Loan loan : loans) {
      System.out.println("Loan ID: " + loan.getId());
      System.out.println("Item ID: " + loan.getItemId());
      System.out.println("Borrow Date: " + loan.getBorrowDate());
      System.out.println("Due Date: " + loan.getDueDate());
      System.out.println("-----------------------------");
    }
  }

  private void viewOverdueLoans() throws SQLException {

    List<Loan> loans = loanService.getOverdueLoans();

    if (loans.isEmpty()) {
      System.out.println("No overdue loans found.");
      return;
    }

    System.out.println("\n========== OVERDUE LOANS ==========");

    for (Loan loan : loans) {

      long daysLate = ChronoUnit.DAYS.between(
          loan.getDueDate(),
          LocalDate.now());

      System.out.println("Loan ID: " + loan.getId());
      System.out.println("Customer: " + loan.getCustomerName());
      System.out.println("Item ID: " + loan.getItemId());
      System.out.println("Borrow Date: " + loan.getBorrowDate());
      System.out.println("Due Date: " + loan.getDueDate());
      System.out.println("Days Late: " + daysLate);
      System.out.println("-----------------------------");
    }
  }

  private void viewReport() throws SQLException {

    Map<String, Integer> loanStats = loanService.getLoanStatistics();
    Map<String, Long> fineStats = loanService.getFineStatistics();

    Map<String, int[]> itemStats = itemService.getItemStatisticsByType();

    List<ItemBorrowStats> mostBorrowedItems = loanService.getMostBorrowedItems();

    System.out.println("\n========== LIBRARY REPORT ==========");

    System.out.println("\n========== ITEMS BY TYPE ==========");

    for (Map.Entry<String, int[]> entry : itemStats.entrySet()) {

      String type = entry.getKey();
      int itemCount = entry.getValue()[0];
      int totalCopies = entry.getValue()[1];

      System.out.println(type + ":");
      System.out.println("  Number of Items: " + itemCount);
      System.out.println("  Total Copies: " + totalCopies);
    }

    System.out.println("\n========== TOP 3 MOST BORROWED ITEMS ==========");

    if (mostBorrowedItems.isEmpty()) {
      System.out.println("No borrowing records found.");
    } else {
      int rank = 1;

      for (ItemBorrowStats item : mostBorrowedItems) {

        System.out.println(rank + ". " + item.title());
        System.out.println("   Item ID: " + item.itemId());
        System.out.println("   Borrowed: " + item.borrowCount() + " times");

        rank++;
      }
    }

    System.out.println("\n========== LOAN REPORT ==========");

    System.out.println("Total Loans: " + loanStats.get("TOTAL"));
    System.out.println("Active Loans: " + loanStats.get("ACTIVE"));
    System.out.println("Returned Loans: " + loanStats.get("RETURNED"));
    System.out.println("Overdue Loans: " + loanStats.get("OVERDUE"));

    System.out.println("\n========== FINE REPORT ==========");

    System.out.println("Total Fines: " + fineStats.get("TOTAL_FINES") + " EGP");
    System.out.println("Loans With Fines: " + fineStats.get("FINED_LOANS"));
    System.out.println("Highest Fine: " + fineStats.get("HIGHEST_FINE") + " EGP");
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
