package library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import library.model.Book;
import library.model.Dvd;
import library.model.Item;
import library.model.Magazine;

public class ItemDao {

    private static final String SELECT
            = "SELECT items.*, copies - "
            + "(SELECT COUNT(*) FROM loans WHERE loans.item_id = items.id AND return_date IS NULL) "
            + "AS available FROM items ";

    public List<Item> findAll() throws SQLException {
        List<Item> items = new ArrayList<>();
        String sql = SELECT + "ORDER BY id";
        try (Connection con = Database.connect();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                items.add(readItem(rs));
            }
        }
        return items;
    }

    public Item findById(int id) throws SQLException {
        String sql = SELECT + "WHERE id = ?";
        try (Connection con = Database.connect();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return readItem(rs);
            }
            return null;
        }
    }

    public void add(Item item) throws SQLException {
        String sql = "INSERT INTO items (type, title, copies) VALUES (?, ?, ?)";
        try (Connection con = Database.connect();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, item.getType());
            ps.setString(2, item.getTitle());
            ps.setInt(3, item.getCopies());
            ps.executeUpdate();
        }
    }

    public int delete(int id) throws SQLException {
        String sql = "DELETE FROM items WHERE id = ?";
        try (Connection con = Database.connect();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }

    private Item readItem(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String type = rs.getString("type");
        String title = rs.getString("title");
        int copies = rs.getInt("copies");
        int available = rs.getInt("available");

        if (type.equals("BOOK")) {
            return new Book(id, title, copies, available);
        } else if (type.equals("MAGAZINE")) {
            return new Magazine(id, title, copies, available);
        } else {
            return new Dvd(id, title, copies, available);
        }
    }
}
