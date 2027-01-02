package dao;

import exception.DatabaseException;
import model.users.Admin;
import model.users.Customer;
import model.users.Librarian;
import model.users.Role;
import model.users.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserDao {
    private final Connection connection;

    public UserDao(Connection connection) {
        this.connection = connection;
    }

    public boolean hasAnyUser() {
        try (PreparedStatement statement = connection.prepareStatement("SELECT 1 FROM users LIMIT 1");
             ResultSet result = statement.executeQuery()) {
            return result.next();
        } catch (SQLException e) {
            throw new DatabaseException("Could not check users", e);
        }
    }

    public boolean usernameOrPhoneExists(String username, String phone) {
        String sql = "SELECT 1 FROM users WHERE username = ? OR phone = ? LIMIT 1";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, username);
            statement.setString(2, phone);
            try (ResultSet result = statement.executeQuery()) {
                return result.next();
            }
        } catch (SQLException e) {
            throw new DatabaseException("Could not validate user", e);
        }
    }

    public User createUser(String username, String passwordHash, String name,
                           String phone, Role role) {
        if (usernameOrPhoneExists(username, phone)) {
            throw new DatabaseException("That username or phone is already in use", null);
        }
        String sql = "INSERT INTO users (username, password_hash, name, phone, role, active) VALUES (?, ?, ?, ?, ?, TRUE)";
        try (PreparedStatement statement = connection.prepareStatement(sql,
                PreparedStatement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, username);
            statement.setString(2, passwordHash);
            statement.setString(3, name);
            statement.setString(4, phone);
            statement.setString(5, role.name());
            statement.executeUpdate();
            try (ResultSet rs = statement.getGeneratedKeys()) {
                if (rs.next()) {
                    return getUserById(rs.getInt(1)).orElse(null);
                }
            }
            return null;
        } catch (SQLException e) {
            throw new DatabaseException("Could not create user", e);
        }
    }

    public User getUserByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, username);
            try (ResultSet result = statement.executeQuery()) {
                return result.next() ? mapUser(result) : null;
            }
        } catch (SQLException e) {
            throw new DatabaseException("Could not fetch user", e);
        }
    }

    public Optional<User> getUserById(int id) {
        String sql = "SELECT * FROM users WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet result = statement.executeQuery()) {
                return result.next() ? Optional.of(mapUser(result)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new DatabaseException("Could not fetch user", e);
        }
    }

    public List<User> getAllUsers() {
        String sql = "SELECT * FROM users ORDER BY name";
        List<User> users = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            ResultSet result = statement.executeQuery();
            while (result.next()) { users.add(mapUser(result)); }
            return users;
        } catch (SQLException e) {
            throw new DatabaseException("Could not fetch users", e);
        }
    }

    public List<User> searchByName(String name) {
        String sql = "SELECT * FROM users WHERE LOWER(name) LIKE ? ORDER BY name";
        List<User> users = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, "%" + name.toLowerCase() + "%");
            ResultSet result = statement.executeQuery();
            while (result.next()) { users.add(mapUser(result)); }
            return users;
        } catch (SQLException e) {
            throw new DatabaseException("Could not fetch users", e);
        }
    }

    public boolean setPassword(int userId, String passwordHash) {
        String sql = "UPDATE users SET password_hash = ? WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, passwordHash);
            statement.setInt(2, userId);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DatabaseException("Could not update user", e);
        }
    }

    public boolean setPasswordByUsername(String username, String passwordHash) {
        return executeUpdate("UPDATE users SET password_hash = ? WHERE username = ?", passwordHash, username);
    }

    public boolean setActive(String username, boolean active) {
        return executeUpdate("UPDATE users SET active = ? WHERE username = ?", active, username);
    }

    public boolean HasActiveLoans(int customerId) {
        String sql = "SELECT 1 FROM loans WHERE customer_id = ? AND return_date IS NULL LIMIT 1";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, customerId);
            try (ResultSet result = statement.executeQuery()) {
                return result.next();
            }
        } catch (SQLException e) {
            throw new DatabaseException("Could not check customer loans", e);
        }
    }

    private boolean executeUpdate(String sql, Object first, Object second) {
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            if (first instanceof Boolean) {
                statement.setBoolean(1, (Boolean) first);
            } else {
                statement.setString(1, (String) first);
            }
            if (second instanceof Integer) {
                statement.setInt(2, (Integer) second);
            } else {
                statement.setString(2, (String) second);
            }
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DatabaseException("Could not update user", e);
        }
    }

    private User mapUser(ResultSet result) throws SQLException {
        int id = result.getInt("id");
        String username = result.getString("username");
        String passwordHash = result.getString("password_hash");
        String name = result.getString("name");
        String phone = result.getString("phone");
        Role role = Role.valueOf(result.getString("role").toUpperCase());
        boolean active = result.getBoolean("active");
        switch (role) {
            case ADMIN: return new Admin(id, username, passwordHash, name, phone, active);
            case LIBRARIAN: return new Librarian(id, username, passwordHash, name, phone, active);
            default: return new Customer(id, username, passwordHash, name, phone, active);
        }
    }
}
