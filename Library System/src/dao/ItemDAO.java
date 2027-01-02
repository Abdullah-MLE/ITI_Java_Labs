package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.LinkedHashMap;

import model.Book;
import model.DVD;
import model.Item;
import model.Magazine;

public class ItemDAO {
  public boolean addItem(Item item) throws SQLException {

    String sql = """
        INSERT INTO items (title, type_id, total_copies)
        SELECT ?, type_id, ?
        FROM item_types
        WHERE type_name = ?
        """;

    try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {

      statement.setString(1, item.getTitle());
      statement.setInt(2, item.getTotalCopies());
      statement.setString(3, item.getItemType());

      return statement.executeUpdate() == 1;
    }
  }

  public List<Item> getAllItems() throws SQLException {

    List<Item> allItems = new ArrayList<>();
    String sql = """
        SELECT i.item_id, i.title, i.total_copies,
          i.total_copies - (
            SELECT COUNT(*)
            FROM loans l
            WHERE l.item_id = i.item_id
            AND l.return_date IS NULL
          ) AS available_copies,
          t.type_name
        FROM items i
        INNER JOIN item_types t
        ON i.type_id = t.type_id
        """;

    try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery()) {

      while (resultSet.next()) {
        int id = resultSet.getInt("item_id");
        String title = resultSet.getString("title");
        int totalCopies = resultSet.getInt("total_copies");
        int availableCopies = resultSet.getInt("available_copies");
        String typeName = resultSet.getString("type_name");
        Item item;
        switch (typeName) {
          case "BOOK":
            item = new Book(id, title, totalCopies, availableCopies);
            break;
          case "MAGAZINE":
            item = new Magazine(id, title, totalCopies, availableCopies);
            break;
          case "DVD":
            item = new DVD(id, title, totalCopies, availableCopies);
            break;
          default:
            throw new IllegalStateException("Unknown item type: " + typeName);
        }
        allItems.add(item);
      }
    }
    return allItems;
  }

  public List<Item> searchItemsByTitle(String searchTitle) throws SQLException {
    List<Item> allItems = new ArrayList<>();

    String sql = """
        SELECT i.item_id, i.title, i.total_copies,
          i.total_copies - (
            SELECT COUNT(*)
            FROM loans l
            WHERE l.item_id = i.item_id
            AND l.return_date IS NULL
          ) AS available_copies,
          t.type_name
        FROM items i
        INNER JOIN item_types t
        ON i.type_id = t.type_id
        WHERE i.title LIKE ?
        """;
    try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setString(1, "%" + searchTitle + "%");
      try (ResultSet resultSet = statement.executeQuery()) {

        while (resultSet.next()) {

          int id = resultSet.getInt("item_id");
          String title = resultSet.getString("title");
          int totalCopies = resultSet.getInt("total_copies");
          int availableCopies = resultSet.getInt("available_copies");
          String typeName = resultSet.getString("type_name");
          Item item;
          switch (typeName) {
            case "BOOK":
              item = new Book(id, title, totalCopies, availableCopies);
              break;
            case "MAGAZINE":
              item = new Magazine(id, title, totalCopies, availableCopies);
              break;
            case "DVD":
              item = new DVD(id, title, totalCopies, availableCopies);
              break;
            default:
              throw new IllegalStateException("Unknown item type: " + typeName);
          }
          allItems.add(item);
        }
      }
      return allItems;
    }
  }

  public boolean removeItem(int itemId) throws SQLException {
    String sql = """
        DELETE FROM items
        WHERE item_id = ?
        AND NOT EXISTS (
          SELECT 1
          FROM loans
          WHERE loans.item_id = items.item_id
        );
        """;

    try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setInt(1, itemId);

      return statement.executeUpdate() == 1;
    }

  }

  public Map<String, int[]> getItemStatisticsByType() throws SQLException {

    Map<String, int[]> statistics = new LinkedHashMap<>();

    String sql = """
        SELECT
            it.type_name,
            COUNT(i.item_id) AS item_count,
            COALESCE(SUM(i.total_copies), 0) AS total_copies
        FROM item_types it
        LEFT JOIN items i ON it.type_id = i.type_id
        GROUP BY it.type_id, it.type_name
        ORDER BY it.type_name
        """;

    try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery()) {

      while (resultSet.next()) {

        String typeName = resultSet.getString("type_name");
        int itemCount = resultSet.getInt("item_count");
        int totalCopies = resultSet.getInt("total_copies");

        statistics.put(
            typeName,
            new int[] { itemCount, totalCopies });
      }
    }

    return statistics;
  }
}
