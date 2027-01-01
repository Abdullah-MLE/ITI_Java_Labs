package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import Models.Item;
import dataBase.DataBaseConnection;

public class ItemDAO {
    public ArrayList<Item> getItems() {
        ArrayList<Item> res = new ArrayList<>();
        try (Connection conn = DataBaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet resultSet = st.executeQuery("SELECT * FROM item")) {
            while (resultSet.next()) {
                Item item = new Item(
                    resultSet.getInt("item_id"),
                    resultSet.getString("title"),
                    resultSet.getInt("number_of_copies"),
                    resultSet.getString("item_type"),
                    resultSet.getString("added_by")
                );
                res.add(item);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return res;
    }

    public boolean addItem(Item item) {
        String nextIdSql = "SELECT COALESCE(MAX(item_id), 0) + 1 AS next_id FROM item";
        String insertSql = "INSERT INTO item "
                + "(item_id, title, number_of_copies, item_type, added_by) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DataBaseConnection.getConnection()) {
            conn.setAutoCommit(false);

            try {
                int nextId;
                try (Statement st = conn.createStatement();
                     ResultSet rs = st.executeQuery(nextIdSql)) {
                    rs.next();
                    nextId = rs.getInt("next_id");
                }

                try (PreparedStatement ps = conn.prepareStatement(insertSql)) {
                    ps.setInt(1, nextId);
                    ps.setString(2, item.getTitle());
                    ps.setInt(3, item.getNumberOfCopies());
                    ps.setString(4, item.getItemType());
                    ps.setString(5, item.getAddedBy());
                    ps.executeUpdate();
                }

                conn.commit();
                return true;
            } catch (Exception e) {
                conn.rollback();
                throw e;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
// ...existing code...

    public boolean removeItem(int itemId) {
        String sql = "DELETE FROM item WHERE item_id = ?";
        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, itemId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
   public Item getItemByTitle(String title){
    String sql = "SELECT * FROM item WHERE title = ?";
    try (Connection conn = DataBaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, title);
        try (ResultSet resultSet = ps.executeQuery()) {
            if (resultSet.next()) {
                return new Item(
                    resultSet.getInt("item_id"),
                    resultSet.getString("title"),
                    resultSet.getInt("number_of_copies"),
                    resultSet.getString("item_type"),
                    resultSet.getString("added_by")
                );
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return null;
   }

   public Item getItemById(int itemId) {
    String sql = "SELECT * FROM item WHERE item_id = ?";
    try (Connection conn = DataBaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, itemId);
        try (ResultSet resultSet = ps.executeQuery()) {
            if (resultSet.next()) {
                return new Item(
                    resultSet.getInt("item_id"),
                    resultSet.getString("title"),
                    resultSet.getInt("number_of_copies"),
                    resultSet.getString("item_type"),
                    resultSet.getString("added_by")
                );
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return null;
   }

}
