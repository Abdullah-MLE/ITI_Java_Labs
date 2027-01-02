package library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import library.model.ItemType;

public class ItemTypeDao {

    public ItemType findByType(String type) throws SQLException {
        String sql = "SELECT * FROM item_types WHERE type = ?";
        try (Connection con = Database.connect();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, type);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new ItemType(rs.getString("type"), rs.getInt("loan_days"), rs.getInt("fine_per_day"));
            }
            return null;
        }
    }

    public void update(String type, int loanDays, int finePerDay) throws SQLException {
        String sql = "UPDATE item_types SET loan_days = ?, fine_per_day = ? WHERE type = ?";
        try (Connection con = Database.connect();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, loanDays);
            ps.setInt(2, finePerDay);
            ps.setString(3, type);
            ps.executeUpdate();
        }
    }
}
