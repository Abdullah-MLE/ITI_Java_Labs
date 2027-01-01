package Menu;

import java.util.Scanner;

public class MainMenu {
    private String choice;

    public MainMenu() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("===== LIBRARY =====");
            System.out.println("1. Log in");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            System.out.print("Choose: ");

            choice = sc.nextLine().trim().toLowerCase();

            if (choice.equals("1") || choice.equals("login")) {
                new LoginMenu();
                // LoginMenu returns when the user logs out; this loop then shows the main menu.
            } else if (choice.equals("2") || choice.equals("register")) {
                new RegisterMenu();
            } else if (choice.equals("3") || choice.equals("exit")) {
                break;
            } else {
                System.out.println("Enter a valid choice");
            }
        }

        sc.close();
    }

    public String getChoice() {
        return choice;
    }
}
