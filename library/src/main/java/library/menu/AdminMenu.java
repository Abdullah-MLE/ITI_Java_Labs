package library.menu;

import java.sql.SQLException;
import java.util.List;
import library.exceptions.LibraryException;
import library.model.ItemType;
import library.model.User;

public class AdminMenu extends UserMenu {

    public AdminMenu(User user) {
        super(user);
    }

    @Override
    protected void printChoices() {
        System.out.println("===== Welcome, " + user.getName() + " (Admin) =====");
        System.out.println("Users");
        System.out.println("  1. Show all users");
        System.out.println("  2. Search user by name");
        System.out.println("  3. Add a librarian");
        System.out.println("  4. Add an admin");
        System.out.println("  5. Deactivate a user");
        System.out.println("  6. Activate a user");
        System.out.println("  7. Reset a user's password");
        System.out.println("Items");
        System.out.println("  8. Show all items");
        System.out.println("  9. Search by title");
        System.out.println("  10. Change loan period and fine");
        System.out.println("Account");
        System.out.println("  11. Change password");
        System.out.println("  12. Log out");
    }

    @Override
    protected int getNumberOfChoices() {
        return 12;
    }

    @Override
    protected boolean doChoice(int choice) throws SQLException, LibraryException {
        switch (choice) {
            case 1:
                printUsers(userService.getAll());
                break;
            case 2:
                String text = Input.readText("Part of the name: ");
                printUsers(userService.searchByName(text));
                break;
            case 3:
                addLibrarian();
                break;
            case 4:
                addAdmin();
                break;
            case 5:
                deactivateUser();
                break;
            case 6:
                activateUser();
                break;
            case 7:
                resetPassword();
                break;
            case 8:
                showAllItems();
                break;
            case 9:
                searchItems();
                break;
            case 10:
                changeItemType();
                break;
            case 11:
                changePassword();
                break;
            case 12:
                return false;
        }
        return true;
    }

    private void addLibrarian() throws SQLException, LibraryException {
        String name = Input.readText("Name: ");
        String phone = Input.readText("Phone: ");
        String username = Input.readText("Username: ");
        String password = Input.readPassword("First password: ");
        userService.addLibrarian(name, phone, username, password);
        System.out.println("The librarian is added.");
    }

    private void addAdmin() throws SQLException, LibraryException {
        String name = Input.readText("Name: ");
        String phone = Input.readText("Phone: ");
        String username = Input.readText("Username: ");
        String password = Input.readPassword("First password: ");
        userService.addAdmin(name, phone, username, password);
        System.out.println("The admin is added.");
    }

    private void deactivateUser() throws SQLException, LibraryException {
        int userId = Input.readNumber("User id: ");
        userService.deactivate(userId, user);
        System.out.println("The user is now inactive.");
    }

    private void activateUser() throws SQLException, LibraryException {
        int userId = Input.readNumber("User id: ");
        userService.activate(userId);
        System.out.println("The user is now active.");
    }

    private void resetPassword() throws SQLException, LibraryException {
        int userId = Input.readNumber("User id: ");
        String password = Input.readPassword("New password: ");
        userService.resetPassword(userId, password);
        System.out.println("The new password is saved.");
    }

    private void changeItemType() throws SQLException, LibraryException {
        String type = Input.readItemType();
        ItemType now = itemService.getItemType(type);
        System.out.println("Now: " + now.getLoanDays() + " days, " + now.getFinePerDay() + " EGP a day.");
        int loanDays = Input.readNumber("New loan period (days): ");
        int finePerDay = Input.readNumber("New daily fine (EGP): ");
        itemService.changeItemType(type, loanDays, finePerDay);
        System.out.println("The change is saved.");
    }

    private void printUsers(List<User> users) {
        if (users.isEmpty()) {
            System.out.println("No users found.");
            return;
        }
        for (User u : users) {
            String status = "active";
            if (!u.isActive()) {
                status = "inactive";
            }
            System.out.println(u.getId() + " - " + u.getName() + " - " + u.getUsername()
                    + " - " + u.getPhone() + " - " + u.getRole() + " - " + status);
        }
    }
}
