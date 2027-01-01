package Menu;

import java.sql.SQLException;
import java.util.Scanner;

import Models.User;

public class CustomerMenu {
    private String choice;

    public CustomerMenu(User user) {
        System.out.println("===== Welcome, " + user.getName() + " (Customer) =====");
        System.out.println("1. Show all items");
        System.out.println("2. Search by title");
        System.out.println("3. Borrow an item");
        System.out.println("4. My items");
        System.out.println("5. Change password");
        System.out.println("6. Log out");
        Scanner sc = new Scanner(System.in);
        System.out.print("Choose: ");
        String name = sc.nextLine().trim();

        if (name.equals("1") || name.equalsIgnoreCase("Show all items") || name.equalsIgnoreCase("1. Show all items")) {
            new ItemsMenu();
        } else if (name.equals("2") || name.equalsIgnoreCase("Search by title") || name.equalsIgnoreCase("2. Search by title")) {
            new SearchMenu();
        } else if (name.equals("3") || name.equalsIgnoreCase("Borrow an item") || name.equalsIgnoreCase("3. Borrow an item")) {
            try{
       new BorrowMenu(user);
            }catch(Exception e){
                e.getStackTrace();
            }
           
        } else if (name.equals("4") || name.equalsIgnoreCase("My items") || name.equalsIgnoreCase("4. My items")) {
            try{
        new CustomerItems(user);
            }catch(Exception e){
                e.getMessage();
            }
            
        } else if (name.equals("6") || name.equalsIgnoreCase("Log out") || name.equalsIgnoreCase("6. Log out")) {
     System.out.print("\033[H\033[2J");
    System.out.flush();
        }else if (name.equals("5") || name.equalsIgnoreCase("Change password") || name.equalsIgnoreCase("5. Change password")){
     new ChangePasswordMenu(user);
        } else {
            System.out.println("Invalid Choice");
               System.out.print("\033[H\033[2J");
    System.out.flush();
    new MainMenu();
        }
    }

    public String getChoice() {
        return choice;
    }
}
