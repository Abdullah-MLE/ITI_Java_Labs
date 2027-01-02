package library.menu;

import java.sql.SQLException;
import library.exceptions.LibraryException;
import library.model.User;

public class CustomerMenu extends UserMenu {

    public CustomerMenu(User user) {
        super(user);
    }

    @Override
    protected void printChoices() {
        System.out.println("===== Welcome, " + user.getName() + " (Customer) =====");
        System.out.println("1. Show all items");
        System.out.println("2. Search by title");
        System.out.println("3. Borrow an item");
        System.out.println("4. My items");
        System.out.println("5. Change password");
        System.out.println("6. Log out");
    }

    @Override
    protected int getNumberOfChoices() {
        return 6;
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
                borrowItem();
                break;
            case 4:
                printLoans(loanService.getCustomerLoans(user));
                break;
            case 5:
                changePassword();
                break;
            case 6:
                return false;
        }
        return true;
    }

    private void borrowItem() throws SQLException, LibraryException {
        int itemId = Input.readNumber("Item id: ");
        String message = loanService.borrow(user, itemId);
        System.out.println(message);
    }
}
