
package service;

import dao.AdminDAO;
import model.User;

import java.sql.SQLException;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class AdminService {

  private final AdminDAO adminDAO;
  private final UserService userService;
  private final LoanService loanService;
  private final ItemService itemService;

  public AdminService() {
    this.adminDAO = new AdminDAO();
    this.userService = new UserService();
    this.loanService = new LoanService();
    this.itemService = new ItemService();
  }

  // ==================== Authorization ====================

  private void validateAdmin(int adminId) throws SQLException {

    if (adminId <= 0) {
      throw new IllegalArgumentException("Invalid admin ID");
    }

    User admin = findUserById(adminId);

    if (admin == null
        || !"ADMIN".equals(admin.userRole())
        || !admin.isActive()) {
      throw new SecurityException("Admin access denied");
    }
  }

  private User findUserById(int userId) throws SQLException {

    List<User> users = userService.getAllUsers();

    for (User user : users) {
      if (user.getId() == userId) {
        return user;
      }
    }

    return null;
  }

  // ==================== User Management ====================

  public List<User> getAllUsers(int adminId) throws SQLException {

    validateAdmin(adminId);

    return userService.getAllUsers();
  }

  public List<User> searchUsersByName(int adminId, String name)
      throws SQLException {

    validateAdmin(adminId);

    return userService.searchUsersByName(name);
  }

  public boolean addLibrarian(
      int adminId,
      String name,
      String phone,
      String username,
      String password) throws SQLException {

    validateAdmin(adminId);

    return userService.registerLibrarian(name, phone, username, password);
  }

  public boolean addAdmin(
      int adminId,
      String name,
      String phone,
      String username,
      String password) throws SQLException {

    validateAdmin(adminId);

    return userService.registerAdmin(name, phone, username, password);
  }

  public boolean updateUserStatus(
      int adminId,
      int userId,
      boolean active) throws SQLException {

    validateAdmin(adminId);

    if (userId <= 0) {
      throw new IllegalArgumentException("Invalid user ID");
    }

    if (adminId == userId && !active) {
      throw new IllegalStateException(
          "You cannot deactivate your own account");
    }

    User targetUser = findUserById(userId);

    if (targetUser == null) {
      throw new IllegalArgumentException("User does not exist");
    }

    if (!active && "CUSTOMER".equals(targetUser.userRole())) {

      if (!loanService.getActiveLoansByUser(userId).isEmpty()) {
        throw new IllegalStateException(
            "Cannot deactivate a customer with active loans");
      }
    }

    return userService.updateUserStatus(userId, active);
  }

  public boolean resetUserPassword(
      int adminId,
      int userId,
      String newPassword) throws SQLException {

    validateAdmin(adminId);

    if (userId <= 0) {
      throw new IllegalArgumentException("Invalid user ID");
    }

    User targetUser = findUserById(userId);

    if (targetUser == null) {
      throw new IllegalArgumentException("User does not exist");
    }

    if (newPassword == null || newPassword.length() < 8) {
      throw new IllegalArgumentException(
          "Password must contain at least 8 characters");
    }

    return userService.resetUserPassword(userId, newPassword);
  }

  public boolean deleteUser(int adminId, int userId)
      throws SQLException {

    validateAdmin(adminId);

    if (userId <= 0) {
      throw new IllegalArgumentException("Invalid user ID");
    }

    if (adminId == userId) {
      throw new IllegalStateException(
          "You cannot delete your own account");
    }

    User targetUser = findUserById(userId);

    if (targetUser == null) {
      throw new IllegalArgumentException("User does not exist");
    }

    if ("CUSTOMER".equals(targetUser.userRole())
        && !loanService.getActiveLoansByUser(userId).isEmpty()) {
      throw new IllegalStateException(
          "Cannot delete a customer with active loans");
    }

    return userService.deleteUser(userId);
  }

  // ==================== Item Settings ====================

  public boolean updateItemTypeSettings(
      int adminId,
      String itemType,
      int loanPeriodDays,
      int dailyFine) throws SQLException {

    validateAdmin(adminId);

    if (itemType == null || itemType.isBlank()) {
      throw new IllegalArgumentException("Invalid item type");
    }

    itemType = itemType.trim().toUpperCase(Locale.ROOT);

    if (!itemType.equals("BOOK")
        && !itemType.equals("MAGAZINE")
        && !itemType.equals("DVD")) {
      throw new IllegalArgumentException("Invalid item type");
    }

    if (loanPeriodDays <= 0) {
      throw new IllegalArgumentException(
          "Loan period must be greater than zero");
    }

    if (dailyFine < 0) {
      throw new IllegalArgumentException(
          "Daily fine cannot be negative");
    }

    return adminDAO.updateItemTypeSettings(
        itemType,
        loanPeriodDays,
        dailyFine);
  }

  public Map<String, Integer> getItemTypeSettings(int adminId)
      throws SQLException {

    validateAdmin(adminId);

    return adminDAO.getItemTypeSettings();
  }

  // ==================== Statistics ====================

  public Map<String, int[]> getItemStatisticsByType(int adminId)
      throws SQLException {

    validateAdmin(adminId);

    return itemService.getItemStatisticsByType();
  }

  public Map<String, Integer> getLoanStatistics(int adminId)
      throws SQLException {

    validateAdmin(adminId);

    return loanService.getLoanStatistics();
  }

  public Map<String, Long> getFineStatistics(int adminId)
      throws SQLException {

    validateAdmin(adminId);

    return loanService.getFineStatistics();
  }
}
