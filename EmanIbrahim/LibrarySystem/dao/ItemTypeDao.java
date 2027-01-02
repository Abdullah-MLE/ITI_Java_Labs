package dao;

import exception.DatabaseException;
import model.ItemType;
import model.items.Type;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ItemTypeDao {
    private final Connection connection;

    public ItemTypeDao(Connection connection) {
        this.connection = connection;
    }

    public ItemType getType(Type type) {
        String sql = "SELECT type, loan_days, fine_per_day FROM item_types WHERE type = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, type.name());
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return new ItemType(Type.valueOf(result.getString("type")),
                            result.getInt("loan_days"), result.getInt("fine_per_day"));
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Could not fetch item type", e);
        }
        throw new DatabaseException("Item type was not found", null);
    }

    public void updateItemDays(Type type, int loanDays, int finePerDay) {
        if (loanDays < 1 || finePerDay < 0) {
            throw new DatabaseException("Loan days and fine must be valid", null);
        }
        String sql = "UPDATE item_types SET loan_days = ?, fine_per_day = ? WHERE type = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, loanDays);
            statement.setInt(2, finePerDay);
            statement.setString(3, type.name());
            if (statement.executeUpdate() == 0) {
                throw new DatabaseException("Item type was not found", null);
            }
        } catch (SQLException e) {
            throw new DatabaseException("Could not update item type", e);
        }
    }
}
