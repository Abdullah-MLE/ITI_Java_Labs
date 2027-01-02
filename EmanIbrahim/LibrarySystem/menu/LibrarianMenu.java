package menu;

import dao.ItemDao;
import dao.LoanDao;
import dao.UserDao;
import exception.DatabaseException;
import exception.ValidationException;
import model.Loan;
import model.items.Type;
import model.users.User;
import services.DataValidation;

import java.sql.Connection;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Scanner;

public class LibrarianMenu {
    private final Scanner scanner;
    private final Connection connection;
    private final User user;

    public LibrarianMenu(Scanner scanner, Connection connection, User user) {
        this.scanner = scanner;
        this.connection = connection;
        this.user = user;
    }

    public void show() {
        ItemDao itemDao = new ItemDao(connection);
        LoanDao loanDao = new LoanDao(connection);
        while (true) {
            System.out.println("\n===== Welcome, " + user.getName() + " (Librarian) =====");
            System.out.println("Items");
            System.out.println("1. Show all items");
            System.out.println("2. Search by title");
            System.out.println("3. Add an item");
            System.out.println("4. Remove an item");
            System.out.println("Loans");
            System.out.println("5. Return an item");
            System.out.println("6. Return all items of a customer");
            System.out.println("7. Show a customer's items");
            System.out.println("8. Late items");
            System.out.println("9. Report");
            System.out.println("Account");
            System.out.println("10. Change password");
            System.out.println("11. Log out");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1": try {
                        itemDao.getAllItems().forEach(System.out::println);
                    } catch (DatabaseException e) {
                        System.out.println(e.getMessage());
                    } break;
                    case "2": new SearchMenu(scanner, connection).showAll(); break;
                    case "3": addItem(itemDao); break;
                    case "4":
                        System.out.print("Item id: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        System.out.println(itemDao.removeItemIfNeverBorrowed(id)
                                ? "Item removed." : "Sorry: item was borrowed before or was not found.");
                        break;
                    case "5": returnItem(loanDao); break;
                    case "6": returnAll(loanDao); break;
                    case "7": showCustomerItems(loanDao); break;
                    case "8": showLateItems(loanDao); break;
                    case "9": break;
                    case "10": changePassword(); break;
                    case "11":
                        System.out.println("Logging out...");
                        return;
                    default: System.out.println("Please type a number from the menu.");
                }
            } catch (DatabaseException | ValidationException e) {
                System.out.println("Sorry: " + e.getMessage());
            }
        }
    }

    private void addItem(ItemDao itemDao) {
        System.out.print("Type (1=BOOK, 2=MAGAZINE, 3=DVD): ");
        String input = scanner.nextLine().trim();
        Type type;
        switch (input) {
            case "1": type = Type.BOOK; break;
            case "2": type = Type.MAGAZINE; break;
            case "3": type = Type.DVD; break;
            default: throw new ValidationException("Invalid item type.");
        }
        System.out.print("Title: ");
        String title = scanner.nextLine().trim();
        if (title.isEmpty()) {
            throw new ValidationException("Title cannot be empty.");
        }
        System.out.print("Number of copies: ");

        int copies = Integer.parseInt(scanner.nextLine().trim());
        DataValidation.validateCopies(copies);
        itemDao.addItem(type, title, copies);
        System.out.println("Item added.");
    }

    private void returnItem(LoanDao loanDao) {
        User customer = readCustomer();
        System.out.print("Item id: ");
        int itemId = Integer.parseInt(scanner.nextLine().trim());
        int fine = loanDao.returnItem(itemId, customer.getId());
        System.out.println("Returned. Fine: " + fine + " EGP.");
    }

    private void returnAll(LoanDao loanDao) {
        User customer = readCustomer();
        int fine = loanDao.returnAllItems(customer.getId());
        System.out.println("Returned all active items. Total fine: " + fine + " EGP.");
    }

    private void showCustomerItems(LoanDao loanDao) {
        User customer = readCustomer();
        List<Loan> loans = loanDao.getCustomerItems(customer.getId());
        if (loans.isEmpty()) {
            System.out.println(customer.getName() + " has no active items.");
        } else {
            loans.stream().forEach(loan -> System.out.println(
                    "Item ID=" + loan.getItemId() + ", " + loan.getItemTitle()
                            + ", due=" + loan.getDueDate()));
        }
    }

    private void showLateItems(LoanDao loanDao) {
        LocalDate today = LocalDate.now();
        List<Loan> lateItems = loanDao.getLateItems();
        if (lateItems.isEmpty()) {
            System.out.println("There are no late items.");
            return;
        }
        lateItems.stream().forEach(loan -> {
            long daysLate = ChronoUnit.DAYS.between(loan.getDueDate(), today);
            System.out.println(loan.getCustomerName() + " - " + loan.getItemTitle()
                    + " - " + daysLate + " day(s) late");
        });
    }

    private User readCustomer() {
        System.out.print("Customer username: ");
        String username = scanner.nextLine().trim();
        User customer = new UserDao(connection).getUserByUsername(username);
        if (customer == null || !"CUSTOMER".equals(customer.getRole().name())) {
            throw new ValidationException("Customer was not found.");
        }
        return customer;
    }

    private void changePassword() {
        System.out.print("Old password: ");
        String oldPassword = scanner.nextLine();
        if (!DataValidation.isMatchingPassword(oldPassword, user.getPasswordHash())) {
            throw new ValidationException("Old password is incorrect.");
        }
        System.out.print("New password: ");
        String newPassword = scanner.nextLine();
        DataValidation.validatePassword(newPassword);
        String passwordHash = DataValidation.hashPassword(newPassword);
        new UserDao(connection).setPassword(user.getId(), passwordHash);
        user.setPasswordHash(passwordHash);
        System.out.println("Password changed successfully.");
    }
}
