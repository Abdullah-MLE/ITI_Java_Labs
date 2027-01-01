package Menu;

import Dao.ItemDAO;
import Dao.ItemDAO;

import java.util.Scanner;

public class RemoveItemMenu {
    public RemoveItemMenu(){
        System.out.println("Enter the item that you want to delete: ");

        Scanner scanner = new Scanner(System.in);
        int itemId = scanner.nextInt();

        ItemDAO itemDao = new ItemDAO();
        if (itemDao.removeItem(itemId)) {
            System.out.println("Item removed successfully.");
        } else {
            System.out.println("Item could not be removed.");
        }

    }
}
