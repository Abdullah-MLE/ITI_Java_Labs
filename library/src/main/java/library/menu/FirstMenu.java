package library.menu;

import java.sql.SQLException;
import library.exceptions.LibraryException;
import library.model.User;
import library.service.UserService;

public class FirstMenu {

    private static final int MAX_WRONG_TRIES = 3;

    private UserService userService = new UserService();
    private int wrongTries = 0;

    public void run() throws SQLException {
        if (userService.hasNoUsers()) {
            createFirstAdmin();
        }

        while (wrongTries < MAX_WRONG_TRIES) {
            System.out.println();
            System.out.println("===== LIBRARY =====");
            System.out.println("1. Log in");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            int choice = Input.readChoice(3);
            try {
                if (choice == 1) {
                    logIn();
                } else if (choice == 2) {
                    register();
                } else {
                    System.out.println("Goodbye!");
                    return;
                }
            } catch (LibraryException e) {
                System.out.println("Sorry: " + e.getMessage());
            } catch (SQLException e) {
                System.out.println("Database problem: " + e.getMessage());
            }
        }
        System.out.println("Three wrong tries. The program is closing.");
    }

    private void logIn() throws SQLException, LibraryException {
        String username = Input.readText("Username: ");
        String password = Input.readPassword("Password: ");
        User user = userService.login(username, password);
        if (user == null) {
            wrongTries++;
            System.out.println("Wrong username or password.");
            return;
        }

        wrongTries = 0;
        UserMenu menu;
        if (user.getRole().equals("ADMIN")) {
            menu = new AdminMenu(user);
        } else if (user.getRole().equals("LIBRARIAN")) {
            menu = new LibrarianMenu(user);
        } else {
            menu = new CustomerMenu(user);
        }
        menu.run();
    }

    private void register() throws SQLException, LibraryException {
        String name = Input.readText("Name: ");
        String phone = Input.readText("Phone: ");
        String username = Input.readText("Username: ");
        String password = Input.readPassword("Password (8 characters or more): ");
        userService.addCustomer(name, phone, username, password);
        System.out.println("You are registered. You can log in now.");
    }

    private void createFirstAdmin() throws SQLException {
        System.out.println("There are no users yet. Please add the first admin.");
        boolean done = false;
        while (!done) {
            String name = Input.readText("Name: ");
            String phone = Input.readText("Phone: ");
            String username = Input.readText("Username: ");
            String password = Input.readPassword("Password (8 characters or more): ");
            try {
                userService.addAdmin(name, phone, username, password);
                System.out.println("The first admin is added.");
                done = true;
            } catch (LibraryException e) {
                System.out.println("Sorry: " + e.getMessage());
            }
        }
    }
}
