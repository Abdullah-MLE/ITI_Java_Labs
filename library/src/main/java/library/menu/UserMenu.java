package library.menu;

import java.sql.SQLException;
import java.util.List;
import library.exceptions.LibraryException;
import library.model.Item;
import library.model.Loan;
import library.model.User;
import library.service.ItemService;
import library.service.LoanService;
import library.service.UserService;

public abstract class UserMenu {

    protected User user;
    protected UserService userService = new UserService();
    protected ItemService itemService = new ItemService();
    protected LoanService loanService = new LoanService();

    public UserMenu(User user) {
        this.user = user;
    }

    protected abstract void printChoices();

    protected abstract int getNumberOfChoices();

    protected abstract boolean doChoice(int choice) throws SQLException, LibraryException;

    public void run() {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println();
            printChoices();
            int choice = Input.readChoice(getNumberOfChoices());
            try {
                loggedIn = doChoice(choice);
            } catch (LibraryException e) {
                System.out.println("Sorry: " + e.getMessage());
            } catch (SQLException e) {
                System.out.println("Database problem: " + e.getMessage());
            }
        }
        System.out.println("You are logged out.");
    }

    protected void showAllItems() throws SQLException {
        printItems(itemService.getAll());
    }

    protected void searchItems() throws SQLException {
        String text = Input.readText("Part of the title: ");
        printItems(itemService.searchByTitle(text));
    }

    protected void changePassword() throws SQLException, LibraryException {
        String oldPassword = Input.readPassword("Old password: ");
        String newPassword = Input.readPassword("New password: ");
        userService.changePassword(user, oldPassword, newPassword);
        System.out.println("Your password is changed.");
    }

    protected void printItems(List<Item> items) {
        if (items.isEmpty()) {
            System.out.println("No items found.");
            return;
        }
        for (Item item : items) {
            System.out.println(item.getId() + " - " + item.getType() + " - "
                    + item.getTitle() + " - " + item.getAvailableCopies()
                    + " of " + item.getCopies() + " available");
        }
    }

    protected void printLoans(List<Loan> loans) {
        if (loans.isEmpty()) {
            System.out.println("No items now.");
            return;
        }
        for (Loan loan : loans) {
            String late = "";
            if (loan.isLate()) {
                late = " - LATE, days: " + loan.getDaysLate();
            }
            System.out.println(loan.getItemId() + " - " + loan.getItemTitle()
                    + " - due " + loan.getDueDate() + late);
        }
    }
}
