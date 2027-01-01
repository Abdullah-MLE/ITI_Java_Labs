package Menu;

import java.util.Scanner;

import Models.User;
import Dao.*;
public class AdminMenu {

    private final Scanner scanner;
    private String choice;

    public AdminMenu(User user) {
        this.scanner = new Scanner(System.in);
        showMenu(user);
    }

    public void showMenu(User user) {
        while (true) {
            System.out.println("===== Welcome, " + user.getName() + " (Admin) =====");
            System.out.println("Users");
            System.out.println("1. Show all users");
            System.out.println("2. Search user by name");
            System.out.println("3. Add a librarian");
            System.out.println("4. Add an admin");
            System.out.println("5. Deactivate a user");
            System.out.println("6. Activate a user");
            System.out.println("7. Reset a user's password");
            System.out.println("Items");
            System.out.println("8. Show all items");
            System.out.println("9. Search by title");
            System.out.println("10. Change loan period and fine");
            System.out.println("Account");
            System.out.println("11. Change password");
            System.out.println("12. Log out");
            System.out.print("Choose: ");

            choice = scanner.nextLine().trim();

            switch (choice) {
            case "1":
                new ShowAllUsers();
                break;
            case "2":
                new SearchUserByName();
                break;
            case "3":
                new AddNewUser("Librarian");
                break;
            case "4":
                new AddNewUser("Admin");
                break;
            case "5":
                System.out.print("Enter the username to deactivate: ");
                changeUserStatus(scanner.nextLine().trim(), false);
                break;
            case "6":
                System.out.print("Enter the username to activate: ");
                changeUserStatus(scanner.nextLine().trim(), true);
                break;
            case "7":
                resetUserPassword();
                break;
            case "8":
                new ItemsMenu();
                break;
            case "9":
                new SearchMenu();
                break;
            case "10":
                System.out.println("10. Change loan period and fine");
                break;
            case "11":
                new ChangePasswordMenu(user);
                break;
            case "12":
                System.out.println("Logging out...");
                System.out.print("\033[H\033[2J");
                System.out.flush();
                break;
            default:
                System.out.println("Invalid choice. Please enter a number from 1 to 12.");
                break;
        }
    }
    }

    private void changeUserStatus(String username, boolean activate) {
        if (username.isEmpty()) {
            System.out.println("Username cannot be empty.");
            return;
        }

        System.out.println("User " + username + " has been " +
                (activate ? "activated" : "deactivated") + ".");
        new UserDAO().changeActivation(username,activate);
    }

    private void resetUserPassword() {
        System.out.print("Enter the username: ");
        String username = scanner.nextLine().trim();

        if (username.isEmpty()) {
            System.out.println("Username cannot be empty.");
            return;
        }

        System.out.print("Enter the new password: ");
        String newPassword = scanner.nextLine().trim();
       
        if (newPassword.isEmpty()) {
            System.out.println("Password cannot be empty.");
            return;
        }
      new UserDAO().changePassword(username,newPassword);
        System.out.println("Password reset successfully for user " + username + ".");
    }

    public String getChoice() {
        return choice;
    }

}
