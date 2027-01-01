package Menu;
import Dao.*;
import Models.Item;
import Models.User;
import java.util.Scanner;

public class AddNewItemMenu {
    AddNewItemMenu(User user){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the title of this item: ");
        String title = scanner.nextLine().trim();

        System.out.print("Enter the number of copies for this item: ");
        int copies;
        try {
            copies = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number of copies.");
            return;
        }
        if (title.isEmpty() || copies < 0) {
            System.out.println("Title must not be empty and copies cannot be negative.");
            return;
        }

        System.out.print("Enter the item type (book, magazine or DVD): ");
        String itemType = scanner.nextLine().trim();
        if (!itemType.equalsIgnoreCase("book")
                && !itemType.equalsIgnoreCase("magazine")
                && !itemType.equalsIgnoreCase("DVD")) {
            System.out.println("Invalid item type.");
            return;
        }

        Item item = new Item(0, title, copies, itemType, user.getUsername());
        if (new ItemDAO().addItem(item)) {
            System.out.println("Item added successfully.");
        } else {
            System.out.println("Could not add item.");
        }
    }
}
