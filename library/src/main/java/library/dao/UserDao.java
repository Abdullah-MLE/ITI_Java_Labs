package library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import library.model.Admin;
import library.model.Customer;
import library.model.Librarian;
import library.model.User;

public class UserDao {

    public List<User> findAll() throws SQLException {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users ORDER BY id";
        try (Connection con = Database.connect();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                users.add(readUser(rs));
            }
        }
        return users;
    }

    public User findById(int id) throws SQLException {
        String sql = "SELECT * FROM users WHERE id = ?";
        try (Connection con = Database.connect();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return readUser(rs);
            }
            return null;
        }
    }

    public User findByUsername(String username) throws SQLException {
        String sql = "SELECT * FROM users WHERE username = ?";
        try (Connection con = Database.connect();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return readUser(rs);
            }
            return null;
        }
    }

    public User findByPhone(String phone) throws SQLException {
        String sql = "SELECT * FROM users WHERE phone = ?";
        try (Connection con = Database.connect();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, phone);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return readUser(rs);
            }
            return null;
        }
    }

    public void add(User user) throws SQLException {
        String sql = "INSERT INTO users (username, password, name, phone, role, active) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = Database.connect();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getName());
            ps.setString(4, user.getPhone());
            ps.setString(5, user.getRole());
            ps.setBoolean(6, user.isActive());
            ps.executeUpdate();
        }
    }

    public void updatePassword(int userId, String password) throws SQLException {
        String sql = "UPDATE users SET password = ? WHERE id = ?";
        try (Connection con = Database.connect();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, password);
            ps.setInt(2, userId);
            ps.executeUpdate();
        }
    }

    public void updateActive(int userId, boolean active) throws SQLException {
        String sql = "UPDATE users SET active = ? WHERE id = ?";
        try (Connection con = Database.connect();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setBoolean(1, active);
            ps.setInt(2, userId);
            ps.executeUpdate();
        }
    }

    private User readUser(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String username = rs.getString("username");
        String password = rs.getString("password");
        String name = rs.getString("name");
        String phone = rs.getString("phone");
        String role = rs.getString("role");
        boolean active = rs.getBoolean("active");

        if (role.equals("ADMIN")) {
            return new Admin(id, username, password, name, phone, active);
        } else if (role.equals("LIBRARIAN")) {
            return new Librarian(id, username, password, name, phone, active);
        } else {
            return new Customer(id, username, password, name, phone, active);
        }
    }
}
