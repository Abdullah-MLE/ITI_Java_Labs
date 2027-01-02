package service;

import model.Customer;
import model.User;

import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

import dao.UserDAO;
import model.Admin;
import model.Librarian;

public class UserService {
  private final UserDAO userDAO;

  public UserService() {
    this.userDAO = new UserDAO();
  }

  public boolean registerCustomer(Customer customer, String password) throws SQLException {
    if (customer == null) {
      throw new IllegalArgumentException("customer cannot be null");
    }
    if (customer.getUsername() == null || customer.getUsername().isBlank()) {
      throw new IllegalArgumentException("Invalid username");
    }
    if (customer.getName() == null || customer.getName().isBlank()) {
      throw new IllegalArgumentException("Invalid name");
    }
    if (customer.getPhone() == null || customer.getPhone().isBlank()) {
      throw new IllegalArgumentException("Invalid phone");
    }
    if (password == null || password.length() < 8) {
      throw new IllegalArgumentException(
          "Password must contain at least 8 characters");
    }
    String hashedPassword = PasswordUtil.hashPassword(password);
    customer.setPasswordHash(hashedPassword);

    return userDAO.addUser(customer);
  }

  public User login(String username, String password) throws SQLException {
    if (username == null || username.isBlank()
        || password == null || password.isBlank()) {
      return null;
    }

    User user = userDAO.findUserByUsername(username);

    if (user == null) {
      return null;
    }

    if (!user.isActive()) {
      return null;
    }

    if (!PasswordUtil.verifyPassword(password, user.getPasswordHash())) {
      return null;
    }

    return user;
  }

  public boolean changePassword(User user, String oldPassword, String newPassword)
      throws SQLException {

    if (user == null) {
      throw new IllegalArgumentException("User cannot be null");
    }

    if (!PasswordUtil.verifyPassword(oldPassword, user.getPasswordHash())) {
      throw new IllegalArgumentException("Old password is incorrect");
    }

    if (newPassword == null || newPassword.length() < 8) {
      throw new IllegalArgumentException(
          "Password must contain at least 8 characters");
    }

    String hashedPassword = PasswordUtil.hashPassword(newPassword);

    boolean updated = userDAO.updateUserPassword(user.getId(), hashedPassword);

    if (updated) {
      user.setPasswordHash(hashedPassword);
    }

    return updated;
  }

  public List<User> getAllUsers() throws SQLException {

    return userDAO.getAllUsers();
  }

  public boolean updateUserStatus(int userId, boolean active)
      throws SQLException {
    return userDAO.updateUserStatus(userId, active);
  }

  public boolean deleteUser(int userId) throws SQLException {
    return userDAO.deleteUser(userId);
  }

  public boolean registerLibrarian(
      String name,
      String phone,
      String username,
      String password) throws SQLException {

    validateNewUser(name, phone, username, password);

    String hashedPassword = PasswordUtil.hashPassword(password);

    Librarian librarian = new Librarian(
        0,
        name.trim(),
        phone.trim(),
        username.trim(),
        hashedPassword);

    return userDAO.addUser(librarian);
  }

  public boolean registerAdmin(
      String name,
      String phone,
      String username,
      String password) throws SQLException {

    validateNewUser(name, phone, username, password);

    String hashedPassword = PasswordUtil.hashPassword(password);

    Admin admin = new Admin(
        0,
        name.trim(),
        phone.trim(),
        username.trim(),
        hashedPassword);

    return userDAO.addUser(admin);
  }

  public List<User> searchUsersByName(String name) throws SQLException {

    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("Search name cannot be empty");
    }

    List<User> results = userDAO.getAllUsers()
        .stream()
        .filter(user -> user.getName()
            .toLowerCase()
            .contains(name))
        .collect(Collectors.toList());
    return results;
  }

  public boolean resetUserPassword(int userId, String newPassword)
      throws SQLException {

    if (userId <= 0) {
      throw new IllegalArgumentException("Invalid user ID");
    }

    if (newPassword == null || newPassword.length() < 8) {
      throw new IllegalArgumentException(
          "Password must contain at least 8 characters");
    }

    String hashedPassword = PasswordUtil.hashPassword(newPassword);

    return userDAO.updateUserPassword(userId, hashedPassword);
  }

  private void validateNewUser(
      String name,
      String phone,
      String username,
      String password) {

    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("Invalid name");
    }

    if (phone == null || phone.isBlank()) {
      throw new IllegalArgumentException("Invalid phone");
    }

    if (username == null || username.isBlank()) {
      throw new IllegalArgumentException("Invalid username");
    }

    if (password == null || password.length() < 8) {
      throw new IllegalArgumentException(
          "Password must contain at least 8 characters");
    }
  }

}
