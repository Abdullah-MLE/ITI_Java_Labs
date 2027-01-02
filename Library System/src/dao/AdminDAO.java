package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class AdminDAO {

  public boolean updateItemTypeSettings(
      String itemType,
      int loanPeriodDays,
      int dailyFine) throws SQLException {

    String sql = """
        UPDATE item_types
        SET loan_period_days = ?, daily_fine = ?
        WHERE type_name = ?
        """;

    try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {

      statement.setInt(1, loanPeriodDays);
      statement.setInt(2, dailyFine);
      statement.setString(3, itemType);

      return statement.executeUpdate() > 0;
    }
  }

  public Map<String, Integer> getItemTypeSettings()
      throws SQLException {

    String sql = """
        SELECT type_name, loan_period_days, daily_fine
        FROM item_types
        """;

    Map<String, Integer> settings = new HashMap<>();

    try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery()) {

      while (resultSet.next()) {

        String type = resultSet.getString("type_name");

        settings.put(
            type + "_LOAN_PERIOD",
            resultSet.getInt("loan_period_days"));

        settings.put(
            type + "_DAILY_FINE",
            resultSet.getInt("daily_fine"));
      }
    }

    return settings;
  }
}