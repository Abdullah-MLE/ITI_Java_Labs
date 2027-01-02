
package service;

import dao.ItemDAO;
import exception.InvalidSearchException;
import model.Item;
import java.util.stream.Collectors;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public class ItemService {

  private final ItemDAO itemDAO;

  public ItemService() {
    this.itemDAO = new ItemDAO();
  }

  public boolean addItem(Item item) throws SQLException {

    if (item == null) {
      throw new IllegalArgumentException("Item cannot be null");
    }

    if (item.getTitle() == null || item.getTitle().isBlank()) {
      throw new IllegalArgumentException("Invalid item title");
    }

    if (item.getTotalCopies() <= 0) {
      throw new IllegalArgumentException(
          "Total copies must be greater than zero");
    }

    String itemType = item.getItemType();

    if (itemType == null ||
        !(itemType.equals("BOOK") ||
            itemType.equals("MAGAZINE") ||
            itemType.equals("DVD"))) {
      throw new IllegalArgumentException("Invalid item type");
    }

    item.setTitle(item.getTitle().trim());

    return itemDAO.addItem(item);
  }

  public List<Item> getAllItems() throws SQLException {

    return itemDAO.getAllItems();
  }

  public List<Item> searchItemsByTitle(String searchTitle) throws SQLException {

    if (searchTitle == null || searchTitle.isBlank()) {
      throw new InvalidSearchException(
          "Search title cannot be empty.");
    }

    String keyword = searchTitle.trim().toLowerCase();

    return itemDAO.getAllItems()
        .stream()
        .filter(item -> item.getTitle()
            .toLowerCase()
            .contains(keyword))
        .collect(Collectors.toList());
  }

  public boolean removeItem(int itemId) throws SQLException {

    if (itemId <= 0) {
      throw new IllegalArgumentException("Invalid item ID");
    }

    return itemDAO.removeItem(itemId);
  }

  public Map<String, int[]> getItemStatisticsByType() throws SQLException {
    return itemDAO.getItemStatisticsByType();
  }
}
