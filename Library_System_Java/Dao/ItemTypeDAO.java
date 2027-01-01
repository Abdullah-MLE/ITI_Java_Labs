package Dao;

import Models.ItemType;
import dataBase.DataBaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ItemTypeDAO {

	private final Connection conn;
	private final Statement st;

	public ItemTypeDAO() throws SQLException {
		conn = DataBaseConnection.getConnection();
		st = conn.createStatement();
	}
    public ResultSet getAllData() throws SQLException {
        if (conn == null) {
            throw new SQLException("Database connection is not available.");
        }

        String query = "SELECT * FROM item_type";
        return conn.createStatement().executeQuery(query);
    }

    public ItemType getItemByType(String itemType) throws SQLException {
        if (conn == null) {
            throw new SQLException("Database connection is not available.");
        }

        String query = "SELECT * FROM item_type WHERE item_type = ?";
        try (PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setString(1, itemType);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return new ItemType(
                            resultSet.getString("item_type"),
                            resultSet.getInt("loan_period"),
                            resultSet.getDouble("daily_fine")
                    );
                }
            }
        }
        return null;
    }
}

