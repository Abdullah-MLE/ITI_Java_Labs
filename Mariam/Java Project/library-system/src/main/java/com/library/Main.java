package com.library;

import com.library.services.*;
import com.library.model.*;
import com.library.exception.*;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    private static final AuthService authService = new AuthService();
    private static final LibraryService libraryService = new LibraryService();
    private static final LoanService loanService = new LoanService();
    private static final AdminService adminService = new AdminService();

    private static User loggedUser;

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n========== LIBRARY MANAGEMENT SYSTEM ==========");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            int choice = readInt("Choose: ");

            try {

                switch (choice) {

                    case 1:
                        register();
                        break;

                    case 2:
                        login();
                        break;

                    case 3:
                        System.out.println("Thank you for using our system!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }



    private static void register()
            throws SQLException, InvalidInputException {

        System.out.println("\n========== CUSTOMER REGISTRATION ==========");

        String name = readText("Enter name: ");
        String phone = readText("Enter phone: ");
        String username = readText("Enter username: ");
        String password = readText("Enter password: ");

        int id = authService.registerCustomer(
                name, phone, username, password
        );

        System.out.println("Registration successful!");
        System.out.println("Your user ID is: " + id);
    }

   

    private static void login()
            throws SQLException, AuthenticationException,
            InvalidInputException {

        if (authService.isLoginLocked()) {
            System.out.println("Login is locked!");
            return;
        }

        System.out.println("\n========== LOGIN ==========");

        String username = readText("Username: ");
        String password = readText("Password: ");

        loggedUser = authService.login(username, password);

        System.out.println("Welcome, " + loggedUser.getName() + "!");

        if (loggedUser instanceof Admin) {
            adminMenu();

        } else if (loggedUser instanceof Librarian) {
            librarianMenu();

        } else if (loggedUser instanceof Customer) {
            customerMenu();
        }

        loggedUser = null;
    }

  

    private static void customerMenu() {

        while (true) {

            System.out.println("\n========== CUSTOMER MENU ==========");
            System.out.println("1. View all items");
            System.out.println("2. Search items");
            System.out.println("3. Borrow item");
            System.out.println("4. Return item");
            System.out.println("5. View my active loans");
            System.out.println("6. Change password");
            System.out.println("7. Logout");

            int choice = readInt("Choose: ");

            try {

                switch (choice) {

                    case 1:
                        displayItems(libraryService.getAllItems());
                        break;

                    case 2:
                        String title = readText("Enter item title: ");
                        displayItems(libraryService.searchItems(title));
                        break;

                    case 3:
                        int itemId = readInt("Enter item ID: ");

                        int loanId = loanService.borrowItem(
                                loggedUser.getId(), itemId
                        );

                        System.out.println("Item borrowed successfully!");
                        System.out.println("Loan ID: " + loanId);
                        break;

                    case 4:
                        int returnId = readInt("Enter loan ID: ");

                        if (loanService.returnItem(loggedUser.getId(),returnId)) {
                            System.out.println("Item returned successfully!");
                        }
                        break;

                    case 5:
                        displayLoans(
                                loanService.getActiveLoansByUser(
                                        loggedUser.getId()
                                )
                        );
                        break;

                    case 6:
                        changePassword();
                        break;

                    case 7:
                        System.out.println("Logging out...");
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

  
    private static void librarianMenu() {

        while (true) {

            System.out.println("\n========== LIBRARIAN MENU ==========");
            System.out.println("1. Add item");
            System.out.println("2. Update item");
            System.out.println("3. Delete item");
            System.out.println("4. View all items");
            System.out.println("5. Search items");
            System.out.println("6. Borrow item for customer");
            System.out.println("7. Return item");
            System.out.println("8. View all active loans");
            System.out.println("9. View overdue loans");
            System.out.println("10. Logout");

            int choice = readInt("Choose: ");

            try {

                switch (choice) {

                    case 1:
                        addItem();
                        break;

                    case 2:
                        updateItem();
                        break;

                    case 3:
                        int deleteId = readInt("Enter item ID: ");

                        if (libraryService.removeItem(deleteId)) {
                            System.out.println("Item deleted successfully!");
                        }
                        break;

                    case 4:
                        displayItems(libraryService.getAllItems());
                        break;

                    case 5:
                        String title = readText("Enter title: ");

                        displayItems(libraryService.searchItems(title));
                        break;

                    case 6:
                        int userId = readInt("Enter customer ID: ");
                        int itemId = readInt("Enter item ID: ");

                        int loanId = loanService.borrowItem(userId, itemId);

                        System.out.println("Borrow successful!");
                        System.out.println("Loan ID: " + loanId);
                        break;

                    case 7:
                        int returnId = readInt("Enter loan ID: ");

                        if (loanService.returnItem(loggedUser.getId(),returnId)) {
                            System.out.println("Return successful!");
                        }
                        break;

                    case 8:
                        displayLoans(loanService.getAllActiveLoans());
                        break;

                    case 9:
                        displayLoans(loanService.getOverDueLoans());
                        break;

                    case 10:
                        System.out.println("Logging out...");
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

   

    private static void adminMenu() {

        while (true) {

            System.out.println("\n========== ADMIN MENU ==========");
            System.out.println("1. Add librarian");
            System.out.println("2. Add another admin");
            System.out.println("3. View all users");
            System.out.println("4. Search users");
            System.out.println("5. Deactivate user");
            System.out.println("6. Activate user");
            System.out.println("7. Reset user password");
            System.out.println("8. Update loan duration");
            System.out.println("9. Update daily fine");
            System.out.println("10. View all active loans");
            System.out.println("11. View overdue loans");
            System.out.println("12. Logout");

            int choice = readInt("Choose: ");

            try {

                switch (choice) {

                    case 1:
                        addLibrarian();
                        break;

                    case 2:
                        addAdmin();
                        break;

                    case 3:
                        displayUsers(
                                adminService.getAllUsers(loggedUser)
                        );
                        break;

                    case 4:
                        String name = readText("Enter user name: ");

                        displayUsers(
                                adminService.searchUsers(loggedUser, name)
                        );
                        break;

                    case 5:
                        int deactivateId = readInt("Enter user ID: ");

                        if (adminService.deactivateUser(
                                loggedUser, deactivateId
                        )) {
                            System.out.println("User deactivated!");
                        }
                        break;

                    case 6:
                        int activateId = readInt("Enter user ID: ");

                        if (adminService.activateUser(
                                loggedUser, activateId
                        )) {
                            System.out.println("User activated!");
                        }
                        break;

                    case 7:
                        int resetId = readInt("Enter user ID: ");
                        String newPassword = readText("Enter new password: ");

                        if (adminService.resetPassword(
                                loggedUser, resetId, newPassword
                        )) {
                            System.out.println("Password reset successfully!");
                        }
                        break;

                    case 8:
                        String type = readText(
                                "Enter type (BOOK/DVD/MAGAZINE): "
                        );

                        int days = readInt("Enter new loan duration: ");

                        if (adminService.updateLoanDays(
                                loggedUser, type, days
                        )) {
                            System.out.println("Loan duration updated!");
                        }
                        break;

                    case 9:
                        String fineType = readText(
                                "Enter type (BOOK/DVD/MAGAZINE): "
                        );

                        BigDecimal fine = readDecimal(
                                "Enter new daily fine: "
                        );

                        if (adminService.updateFinePerDay(
                                loggedUser, fineType, fine
                        )) {
                            System.out.println("Daily fine updated!");
                        }
                        break;

                    case 10:
                        displayLoans(loanService.getAllActiveLoans());
                        break;

                    case 11:
                        displayLoans(loanService.getOverDueLoans());
                        break;

                    case 12:
                        System.out.println("Logging out...");
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }



    private static void addLibrarian()
            throws SQLException, InvalidInputException {

        System.out.println("\n========== ADD LIBRARIAN ==========");

        String name = readText("Name: ");
        String phone = readText("Phone: ");
        String username = readText("Username: ");
        String password = readText("Password: ");

        int id = adminService.addLibrarian(
                loggedUser, name, phone, username, password
        );

        System.out.println("Librarian added successfully!");
        System.out.println("Librarian ID: " + id);
    }



    private static void addAdmin()
            throws SQLException, InvalidInputException {

        System.out.println("\n========== ADD ADMIN ==========");

        String name = readText("Name: ");
        String phone = readText("Phone: ");
        String username = readText("Username: ");
        String password = readText("Password: ");

        int id = adminService.addAdmin(
                loggedUser, name, phone, username, password
        );

        System.out.println("Admin added successfully!");
        System.out.println("Admin ID: " + id);
    }



    private static void addItem()
            throws SQLException, InvalidInputException {

        System.out.println("\n========== ADD ITEM ==========");

        String title = readText("Enter title: ");

        System.out.println("1. Book");
        System.out.println("2. DVD");
        System.out.println("3. Magazine");

        int type = readInt("Choose item type: ");

        int copies = readInt("Enter total copies: ");

        Item item;

        switch (type) {

            case 1:
                item = new Book(0, title, copies);
                break;

            case 2:
                item = new DVD(0, title, copies);
                break;

            case 3:
                item = new Magazine(0, title, copies);
                break;

            default:
                System.out.println("Invalid item type!");
                return;
        }

        int id = libraryService.addItem(item);

        System.out.println("Item added successfully!");
        System.out.println("Item ID: " + id);
    }

  

    private static void updateItem() throws Exception {

        System.out.println("\n========== UPDATE ITEM ==========");

        int id = readInt("Enter item ID: ");

        Item oldItem = libraryService.getItemById(id);

        System.out.println("Current title: " + oldItem.getTitle());
        System.out.println("Current type: " + oldItem.getType());
        System.out.println("Current copies: " + oldItem.getTotalCopies());

        String title = readText("Enter new title: ");
        int copies = readInt("Enter new total copies: ");

        Item updatedItem;

        switch (oldItem.getType()) {

            case "BOOK":
                updatedItem = new Book(id, title, copies);
                break;

            case "DVD":
                updatedItem = new DVD(id, title, copies);
                break;

            case "MAGAZINE":
                updatedItem = new Magazine(id, title, copies);
                break;

            default:
                System.out.println("Unknown item type!");
                return;
        }

        if (libraryService.updateItem(updatedItem)) {
            System.out.println("Item updated successfully!");
        }
    }



    private static void changePassword() throws Exception {

        System.out.println("\n========== CHANGE PASSWORD ==========");

        String oldPassword = readText("Enter old password: ");
        String newPassword = readText("Enter new password: ");

        if (authService.changePassword(
                loggedUser, oldPassword, newPassword
        )) {
            System.out.println("Password changed successfully!");
        }
    }

   

    private static void displayItems(List<Item> items) {

        if (items == null || items.isEmpty()) {
            System.out.println("No items found!");
            return;
        }

        System.out.println("\n========== ITEMS ==========");

        for (Item item : items) {

            System.out.println("----------------------------");
            System.out.println("ID: " + item.getId());
            System.out.println("Title: " + item.getTitle());
            System.out.println("Type: " + item.getType());
            System.out.println("Total copies: " + item.getTotalCopies());
        }
    }

  

    private static void displayLoans(List<Loan> loans) {

        if (loans == null || loans.isEmpty()) {
            System.out.println("No loans found!");
            return;
        }

        System.out.println("\n========== LOANS ==========");

        for (Loan loan : loans) {

            System.out.println("----------------------------");
            System.out.println("Loan ID: " + loan.getId());
            System.out.println("User ID: " + loan.getUserId());
            System.out.println("Item ID: " + loan.getItemId());
            System.out.println("Borrow date: " + loan.getBorrowDate());
            System.out.println("Due date: " + loan.getDueDate());
            System.out.println("Return date: " + loan.getReturnDate());
            System.out.println("Fine: " + loan.getFine());
        }
    }



    private static void displayUsers(List<User> users) {

        if (users == null || users.isEmpty()) {
            System.out.println("No users found!");
            return;
        }

        System.out.println("\n========== USERS ==========");

        for (User user : users) {

            System.out.println("----------------------------");
            System.out.println("ID: " + user.getId());
            System.out.println("Name: " + user.getName());
            System.out.println("Phone: " + user.getPhone());
            System.out.println("Username: " + user.getUsername());
            System.out.println("Role: " + user.getRole());
            System.out.println("Active: " + user.isActive());
        }
    }



    private static String readText(String message) {

        System.out.print(message);
        return sc.nextLine().trim();
    }

    private static int readInt(String message) {

        while (true) {

            try {

                System.out.print(message);
                return Integer.parseInt(sc.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number!");
            }
        }
    }

    private static BigDecimal readDecimal(String message) {

        while (true) {

            try {

                System.out.print(message);
                return new BigDecimal(sc.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid amount!");
            }
        }
    }
}

//- Username: sara_admin
// - Password: Admin123

//Username: omar_lib
// Password: Librarian123

// ali_customer
// Customer1234