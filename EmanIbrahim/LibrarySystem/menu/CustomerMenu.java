package menu;

import dao.ItemDao;
import dao.LoanDao;
import dao.UserDao;
import exception.DatabaseException;
import exception.ValidationException;
import model.Loan;
import model.users.User;
import services.DataValidation;

import java.sql.Connection;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class CustomerMenu {
    private final Scanner scanner;
    private final Connection connection;
    private final User user;

    public CustomerMenu(Scanner scanner, Connection connection, User user) {
        this.scanner = scanner;
        this.connection = connection;
        this.user = user;
    }

    public void show() {
        ItemDao itemDao = new ItemDao(connection);
        LoanDao loanDao = new LoanDao(connection);
        while (true) {
            System.out.println("\n===== Welcome, " + user.getName() + " (Customer) =====");
            System.out.println("1. Show all items");
            System.out.println("2. Search by title");
            System.out.println("3. Borrow an item");
            System.out.println("4. My items");
            System.out.println("5. Change password");
            System.out.println("6. Log out");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1":
                        itemDao.getAllItems().forEach(System.out::println);
                        break;
                    case "2":
                        new SearchMenu(scanner, connection).showAll();
                        break;
                    case "3":
                        System.out.print("Item id: ");
                        int itemId = Integer.parseInt(scanner.nextLine().trim());
                        model.items.Item item = itemDao.getItemById(itemId);
                        if (item == null) {
                            throw new ValidationException("There is no item " + itemId + ".");
                        }
                        LocalDate dueDate = loanDao.borrowItem(itemId, user.getId());
                        System.out.println("Borrowed \"" + item.getTitle() + "\" on "
                                + LocalDate.now() + ". Return it by " + dueDate + ".");
                        break;
                    case "4":
                        List<Loan> loans = loanDao.getCustomerItems(user.getId());
                        if (loans.isEmpty()) {
                            System.out.println("You have no items now.");
                        } else {
                            loans.forEach(loan -> System.out.println(
                                    "ID=" + loan.getItemId() + ", " + loan.getItemTitle()
                                            + ", due=" + loan.getDueDate()));
                        }
                        break;
                    case "5":
                        changePassword();
                        break;
                    case "6":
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
        System.out.println("Password changed successfully.");
    }
}
