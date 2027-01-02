package menu;

import dao.ItemDao;
import model.items.Item;

import java.sql.Connection;
import java.util.List;
import java.util.Scanner;

public class SearchMenu {
    private Scanner scanner;
    private ItemDao itemDao;

    public SearchMenu(Scanner scanner, Connection connection) {
        this.scanner = scanner;
        this.itemDao = new ItemDao(connection);
    }

    public void showAll() {
        System.out.print("Enter Title: ");
        String title = scanner.nextLine().trim();

        List<Item> items;
        if (title.isEmpty()) {
            items = itemDao.getAllItems();
        } else {
            items = itemDao.searchByTitle(title);
        }

        if (items.isEmpty()) {
            System.out.println("No items found.");
            return;
        }

        for (Item item : items) {
            System.out.println(item.toString());
        }
    }

}