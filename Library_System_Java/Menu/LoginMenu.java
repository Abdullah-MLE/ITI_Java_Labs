package Menu;

import java.util.Scanner;
import Dao.UserDAO;
import Models.User;

public class LoginMenu {
    String username;
    String pass;

    public LoginMenu() {
        Scanner sc = new Scanner(System.in);

        for (int attempt = 1; attempt <= 3; attempt++) {
            System.out.print("\033[H\033[2J");
            System.out.flush();

            System.out.println("Enter your username: ");
            username = sc.nextLine();

            System.out.println("Enter your Password: ");
            pass = sc.nextLine();

            UserDAO userdao = new UserDAO();
            User user = userdao.getUserByUserName(username);

            if (user == null) {
                System.out.println("Enter correct username");
            } else if (!pass.equals(user.getPassword())) {
                System.out.println("Enter correct password");
            } else if (!user.isActive()) {
                System.out.println("This account is inactive");
            } else {
                String role = user.getRole();
                if ("admin".equalsIgnoreCase(role)) {
                    new AdminMenu(user);
                } else if ("librarian".equalsIgnoreCase(role)) {
                    new LibrarianMenu(user);
                } else {
                    new CustomerMenu(user);
                }
                return;
            }

            if (attempt < 3) {
                System.out.println("Attempt " + attempt + " of 3 failed.");
            } else {
                System.out.println("Three failed login attempts. Closing the program.");
                System.exit(0);
            }
        }
    }
}