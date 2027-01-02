package menu;

import dao.UserDao;
import model.users.User;
import services.AuthService;

import java.sql.Connection;
import java.util.Scanner;

public class LoginMenu {
    private final Scanner scanner;
    private final Connection connection;

    public LoginMenu(Scanner scanner, Connection connection) {
        this.scanner = scanner;
        this.connection = connection;
    }

    public void show() {
        AuthService authService = new AuthService(new UserDao(connection));
        for (int attempt = 0; attempt < 3; attempt++) {
            System.out.print("Username: ");
            String username = scanner.nextLine().trim();
            System.out.print("Password: ");
            String password = scanner.nextLine();
            User user = authService.authenticateUser(username, password);
            if (user != null) {
                if (!user.isActive()) {
                    System.out.println("Sorry: this account is inactive.");
                    return;
                }
                switch (user.getRole()) {
                    case CUSTOMER:
                        new CustomerMenu(scanner, connection, user).show();
                        break;
                    case LIBRARIAN:
                        new LibrarianMenu(scanner, connection, user).show();
                        break;
                    case ADMIN:
                        new AdminMenu(scanner, connection, user).show();
                        break;
                }
                return;
            }
            System.out.println("Sorry: invalid username or password.");
            if (attempt == 2) {
                System.out.println("Three wrong login attempts. The program will close.");
                System.exit(0);
            }
        }
    }
}
