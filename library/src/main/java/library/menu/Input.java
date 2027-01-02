package library.menu;

import java.util.Scanner;

public class Input {

    private static Scanner scanner = new Scanner(System.in);

    public static String readText(String label) {
        System.out.print(label);
        return scanner.nextLine().trim();
    }

    public static String readPassword(String label) {
        System.out.print(label);
        return scanner.nextLine();
    }

    public static int readNumber(String label) {
        while (true) {
            String text = readText(label);
            try {
                return Integer.parseInt(text);
            } catch (NumberFormatException e) {
                System.out.println("Please type a number.");
            }
        }
    }

    public static int readChoice(int max) {
        while (true) {
            String text = readText("Choose: ");
            int choice;
            try {
                choice = Integer.parseInt(text);
            } catch (NumberFormatException e) {
                choice = 0;
            }
            if (choice >= 1 && choice <= max) {
                return choice;
            }
            System.out.println("Please type a number from the menu.");
        }
    }

    public static String readItemType() {
        System.out.println("Type: 1. Book  2. Magazine  3. DVD");
        int choice = readChoice(3);
        if (choice == 1) {
            return "BOOK";
        } else if (choice == 2) {
            return "MAGAZINE";
        } else {
            return "DVD";
        }
    }
}
