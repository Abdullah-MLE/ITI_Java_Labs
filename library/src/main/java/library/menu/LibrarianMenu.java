package library.menu;

import java.sql.SQLException;
import java.util.List;
import library.exceptions.LibraryException;
import library.model.Loan;
import library.model.User;

public class LibrarianMenu extends UserMenu {

    public LibrarianMenu(User user) {
        super(user);
    }

    @Override
    protected void printChoices() {
        System.out.println("===== Welcome, " + user.getName() + " (Librarian) =====");
        System.out.println("Items");
        System.out.println("  1. Show all items");
        System.out.println("  2. Search by title");
        System.out.println("  3. Add an item");
        System.out.println("  4. Remove an item");
        System.out.println("Loans");
        System.out.println("  5. Return an item");
        System.out.println("  6. Return all items of a customer");
        System.out.println("  7. Show a customer's items");
        System.out.println("  8. Late items");
        System.out.println("  9. Report");
        System.out.println("Account");
        System.out.println("  10. Change password");
        System.out.println("  11. Log out");
    }

    @Override
    protected int getNumberOfChoices() {
        return 11;
    }

    @Override
    protected boolean doChoice(int choice) throws SQLException, LibraryException {
        switch (choice) {
            case 1:
                showAllItems();
                break;
            case 2:
                searchItems();
                break;
            case 3:
                addItem();
                break;
            case 4:
                removeItem();
                break;
            case 5:
                returnItem();
                break;
            case 6:
                returnAllItems();
                break;
            case 7:
                showCustomerItems();
                break;
            case 8:
                showLateItems();
                break;
            case 9:
                showReport();
                break;
            case 10:
                changePassword();
                break;
            case 11:
                return false;
        }
        return true;
    }

    private void addItem() throws SQLException, LibraryException {
        String type = Input.readItemType();
        String title = Input.readText("Title: ");
        int copies = Input.readNumber("Number of copies: ");
        itemService.add(type, title, copies);
        System.out.println("Added \"" + title + "\".");
    }

    private void removeItem() throws SQLException, LibraryException {
        int itemId = Input.readNumber("Item id: ");
        itemService.remove(itemId);
        System.out.println("The item is removed.");
    }

    private User readCustomer() throws SQLException, LibraryException {
        String username = Input.readText("Customer's username: ");
        return userService.findCustomer(username);
    }

    private void returnItem() throws SQLException, LibraryException {
        User customer = readCustomer();
        List<Loan> loans = loanService.getCustomerLoans(customer);
        printLoans(loans);
        if (loans.isEmpty()) {
            return;
        }
        int itemId = Input.readNumber("Item id: ");
        int fine = loanService.returnItem(customer, itemId);
        System.out.println("The item is returned. Fine: " + fine + " EGP.");
    }

    private void returnAllItems() throws SQLException, LibraryException {
        User customer = readCustomer();
        int fine = loanService.returnAll(customer);
        System.out.println("All items are returned. Total fine: " + fine + " EGP.");
    }

    private void showCustomerItems() throws SQLException, LibraryException {
        User customer = readCustomer();
        printLoans(loanService.getCustomerLoans(customer));
    }

    private void showLateItems() throws SQLException {
        List<Loan> loans = loanService.getLateLoans();
        if (loans.isEmpty()) {
            System.out.println("No late items.");
            return;
        }
        for (Loan loan : loans) {
            System.out.println(loan.getItemTitle() + " - " + loan.getCustomerName()
                    + " - days late: " + loan.getDaysLate());
        }
    }

    private void showReport() throws SQLException {
        System.out.println("Books: " + itemService.countByType("BOOK"));
        System.out.println("Magazines: " + itemService.countByType("MAGAZINE"));
        System.out.println("DVDs: " + itemService.countByType("DVD"));
        System.out.println("Most borrowed items:");
        for (String line : loanService.getMostBorrowed()) {
            System.out.println("  " + line);
        }
        System.out.println("Total fines: " + loanService.getTotalFines() + " EGP");
    }
}
