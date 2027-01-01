package Menu;

import java.sql.SQLException;
import java.util.Scanner;

import Models.User;
import Dao.UserDAO;
public class LibrarianMenu {
   private String choice;
   private UserDAO userdao;
        public LibrarianMenu(User user) {
        Scanner scanner = new Scanner(System.in);
        userdao=new UserDAO();

        showMenu(scanner, user);
    }

    public void showMenu(Scanner scanner, User user) {
        while (true) {
            System.out.println("===== Welcome, " + user.getName() + " (Librarian) =====");
            System.out.println("Items");
            System.out.println("1. Show all items");
            System.out.println("2. Search by title");
            System.out.println("3. Add an item");
            System.out.println("4. Remove an item");
            System.out.println("Loans");
            System.out.println("5. Return an item");
            System.out.println("6. Return all items of a customer");
            System.out.println("7. Show a customer's items");
            System.out.println("8. Late items");
            System.out.println("9. Report");
            System.out.println("Account");
            System.out.println("10. Change password");
            System.out.println("11. Log out");
            System.out.print("Choose: ");

            choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    new ItemsMenu();
                    break;
                case "2":
                    new SearchMenu();
                    break;
                case "3":
                    new AddNewItemMenu( user);
                    break;
                case "4":
                    new RemoveItemMenu();
                    break;
                case "5":
                    System.out.println("Return an item");
                    break;
                case "6":
                    System.out.println("Return all items of a customer");
                    break;
                case "7":
                   String customer= scanner.nextLine().trim();
                   User cus=userdao.getUserByUserName(customer);
                    try {
                        new CustomerItems(cus);
                    } catch (SQLException e) {
                        
                        e.printStackTrace();
                    }
                    break;
                case "8":
                    new ShowLateItemsMenu();
                    break;
                case "9":
                    System.out.println("Report");
                    break;
                case "10":
                    new ChangePasswordMenu(user);
                    break;
                case "11":
                    System.out.println("Logging out...");
                    System.out.print("\033[H\033[2J");
                    System.out.flush();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

            System.out.println();
        }
    }
    
}
