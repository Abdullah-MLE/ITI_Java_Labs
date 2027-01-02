package dao;

import exception.DatabaseException;
import model.items.Book;
import model.items.Dvd;
import model.items.Item;
import model.items.Magazine;
import model.items.Type;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ItemDao {
    private Connection connection;

    public ItemDao(Connection connection) {
        this.connection = connection;
    }

    public void addItem(Type type, String title, int copies) {
        String sql = "INSERT INTO items (type, title, total_copies) VALUES (?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, type.name());
            statement.setString(2, title);
            statement.setInt(3, copies);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Could not add item", e);
        }
    }

    public boolean removeItemIfNeverBorrowed(int itemId) {
        String checkSql = "SELECT 1 FROM loans WHERE item_id = ? LIMIT 1";
        try (PreparedStatement statement = connection.prepareStatement(checkSql)) {
            statement.setInt(1, itemId);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return false;
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Could not check item loans", e);
        }

        String deleteSql = "DELETE FROM items WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(deleteSql)) {
            statement.setInt(1, itemId);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DatabaseException("Could not remove item", e);
        }
    }

    public List<Item> getAllItems() {
        String sql = "SELECT i.id, i.type, i.title, i.total_copies, "
                + "(i.total_copies - COUNT(l.id)) AS available "
                + "FROM items i LEFT JOIN loans l ON l.item_id = i.id AND l.return_date IS NULL "
                + "GROUP BY i.id, i.type, i.title, i.total_copies ORDER BY i.title";
        List<Item> items = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                items.add(mapItem(result));
            }
            return items;
        } catch (SQLException e) {
            throw new DatabaseException("Could not fetch items", e);
        }
    }

    public Item getItemById(int id) {
        String sql = "SELECT i.id, i.type, i.title, i.total_copies, "
                + "(i.total_copies - COUNT(l.id)) AS available "
                + "FROM items i LEFT JOIN loans l ON l.item_id = i.id AND l.return_date IS NULL "
                + "WHERE i.id = ? GROUP BY i.id, i.type, i.title, i.total_copies";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return mapItem(result);
                }
                return null;
            }
        } catch (SQLException e) {
            throw new DatabaseException("Could not fetch items", e);
        }
    }

    public List<Item> searchByTitle(String titlePart) {
        String sql = "SELECT i.id, i.type, i.title, i.total_copies, "
                + "(i.total_copies - COUNT(l.id)) AS available "
                + "FROM items i LEFT JOIN loans l ON l.item_id = i.id AND l.return_date IS NULL "
                + "WHERE LOWER(i.title) LIKE ? "
                + "GROUP BY i.id, i.type, i.title, i.total_copies ORDER BY i.title";
        List<Item> items = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, "%" + titlePart.toLowerCase() + "%");
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    items.add(mapItem(result));
                }
            }
            return items;
        } catch (SQLException e) {
            throw new DatabaseException("Could not fetch items", e);
        }
    }

    public boolean isAvailable(int itemId) {
        Item item = getItemById(itemId);
        return item != null && item.getAvailableCopies() > 0;
    }

    private Item mapItem(ResultSet result) throws SQLException {
        int id = result.getInt("id");
        Type type = Type.valueOf(result.getString("type").toUpperCase());
        String title = result.getString("title");
        int copies = result.getInt("total_copies");
        int available = result.getInt("available");

        if (type == Type.BOOK) {
            return new Book(id, title, copies, available);
        } else if (type == Type.MAGAZINE) {
            return new Magazine(id, title, copies, available);
        } else {
            return new Dvd(id, title, copies, available);
        }
    }
}