package Dao;

import java.sql.*;
import java.util.*;
import dataBase.DataBaseConnection;
import Models.User;

public class UserDAO {
    public  ArrayList <User> getUsers(){
        ArrayList<User> res = new ArrayList<>();
        try (Connection conn = DataBaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet resultSet = st.executeQuery("SELECT * FROM users")) {
            while (resultSet.next()) {
                User user = new User(
                    resultSet.getString("username"),
                    resultSet.getString("password"),
                    resultSet.getString("name"),
                    resultSet.getString("phone"),
                    resultSet.getString("role"),
                    resultSet.getBoolean("is_active")
                );
                res.add(user);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return res;
    }
    public void removeUser(String username){
        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM users WHERE username = ?")) {
            ps.setString(1, username);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void addNewUser(String username,
         String password,
         String name,
         String phone,
         String role,
         boolean is_active){
        String sql = "INSERT INTO users (username, password, name, phone, role, is_active) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, name);
            ps.setString(4, phone);
            ps.setString(5, role);
            ps.setBoolean(6, is_active);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
public User getUserByUserName(String username) {
    String sql = "SELECT * FROM users WHERE username = ?";

    try (Connection conn = DataBaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, username);

        try (ResultSet resultSet = ps.executeQuery()) {
            if (resultSet.next()) {
                return new User(
                    resultSet.getString("username"),
                    resultSet.getString("password"),
                    resultSet.getString("name"),
                    resultSet.getString("phone"),
                    resultSet.getString("role"),
                    resultSet.getBoolean("is_active")
                );
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }

    return null;
}

public void changePassword(String username, String newPassword) {
    String sql = "UPDATE users SET password = ? WHERE username = ?";

    try (Connection conn = DataBaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, newPassword);
        ps.setString(2, username);
        ps.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
}

    public void changeActivation(String username, boolean isActive) {
        String sql = "UPDATE users SET is_active = ? WHERE username = ?";

        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBoolean(1, isActive);
            ps.setString(2, username);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
