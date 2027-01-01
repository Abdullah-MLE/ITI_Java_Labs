package Menu;

import java.util.Scanner;

import Dao.ItemDAO;
import Models.Item;

public class SearchMenu {
    public SearchMenu() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the item title: ");
        String title = sc.nextLine().trim();

        if (title.isEmpty()) {
            System.out.println("Title cannot be empty.");
            return;
        }

        Item item = new ItemDAO().getItemByTitle(title);

        if (item == null) {
            System.out.println("No item found with that title.");
            return;
        }
        System.out.println("Item found:");
        System.out.println("ID: " + item.getItemId());
        System.out.println("Title: " + item.getTitle());
        System.out.println("Copies: " + item.getNumberOfCopies());
        System.out.println("Type: " + item.getItemType());
        System.out.println("Added by: " + item.getAddedBy());
    }
}
