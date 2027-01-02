package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.User;
import model.Admin;
import model.Librarian;
import model.Customer;

public class UserDAO {

  private User mapResultSetToUser(ResultSet resultSet) throws SQLException {
    int id = resultSet.getInt("user_id");
    String name = resultSet.getString("name");
    String phone = resultSet.getString("phone");
    String username = resultSet.getString("username");
    String passwordHash = resultSet.getString("password_hash");
    String role = resultSet.getString("role");
    boolean active = resultSet.getBoolean("is_active");

    User user;

    switch (role) {
      case "CUSTOMER":
        user = new Customer(id, name, phone, username, passwordHash);
        break;
      case "LIBRARIAN":
        user = new Librarian(id, name, phone, username, passwordHash);
        break;
      case "ADMIN":
        user = new Admin(id, name, phone, username, passwordHash);
        break;
      default:
        throw new IllegalStateException("Unknown user type: " + role);
    }

    user.setActive(active);
    return user;
  }

  public boolean addUser(User user) throws SQLException {
    String sql = """
        INSERT INTO users (name, phone, username, password_hash, role)
        VALUES (?, ?, ?, ?, ?)
        """;

    try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {

      statement.setString(1, user.getName());
      statement.setString(2, user.getPhone());
      statement.setString(3, user.getUsername());
      statement.setString(4, user.getPasswordHash());
      statement.setString(5, user.userRole());

      return statement.executeUpdate() == 1;
    }
  }

  public User findUserByUsername(String username) throws SQLException {
    String sql = """
        SELECT user_id, name, phone,
        username, password_hash, role, is_active
        FROM users
        WHERE username = ?
        """;
    try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);) {
      statement.setString(1, username);
      try (ResultSet resultSet = statement.executeQuery()) {
        if (!resultSet.next()) {
          return null;
        }

        return mapResultSetToUser(resultSet);
      }
    }
  }

  public boolean updateUserPassword(int userId, String newPasswd) throws SQLException {
    String sql = """
        UPDATE users
        SET password_hash = ?
        WHERE user_id = ?
        """;

    try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);) {
      statement.setString(1, newPasswd);
      statement.setInt(2, userId);
      return statement.executeUpdate() == 1;
    }
  }

  public List<User> getAllUsers() throws SQLException {
    List<User> users = new ArrayList<>();

    String sql = """
        SELECT user_id, name, phone, username,
        password_hash, role, is_active
        FROM users
        """;

    try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery()) {

      while (resultSet.next()) {
        users.add(mapResultSetToUser(resultSet));
      }

    }

    return users;
  }

  public boolean updateUserStatus(int userId, boolean active)
      throws SQLException {

    String sql = """
        UPDATE users
        SET is_active = ?
        WHERE user_id = ?
        """;

    try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {

      statement.setBoolean(1, active);
      statement.setInt(2, userId);

      return statement.executeUpdate() == 1;
    }
  }

  public boolean deleteUser(int userId) throws SQLException {
    String sql = """
        DELETE FROM users
        WHERE user_id = ?
        """;

    try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {

      statement.setInt(1, userId);

      return statement.executeUpdate() == 1;
    }
  }

  public List<User> searchUsersByName(String name) throws SQLException {

    List<User> users = new ArrayList<>();

    String sql = """
        SELECT user_id, name, phone, username,
        password_hash, role, is_active
        FROM users
        WHERE name LIKE ?
        """;

    try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {

      statement.setString(1, "%" + name + "%");

      try (ResultSet resultSet = statement.executeQuery()) {

        while (resultSet.next()) {
          users.add(mapResultSetToUser(resultSet));
        }
      }
    }

    return users;
  }
}
