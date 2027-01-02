package service;

import dao.LoanDAO;
import dao.ItemDAO;
import model.Item;
import model.Loan;
import model.User;
import model.ItemBorrowStats;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;

public class LoanService {

  private final LoanDAO loanDAO;
  private final ItemDAO itemDAO;
  private final UserService userService;

  public LoanService() {
    this.loanDAO = new LoanDAO();
    this.itemDAO = new ItemDAO();
    this.userService = new UserService();
  }

  private void validateActiveCustomer(int userId) throws SQLException {

    User customer = userService.getAllUsers()
        .stream()
        .filter(user -> user.getId() == userId)
        .findFirst()
        .orElseThrow(() -> new IllegalArgumentException("Customer does not exist"));

    if (!customer.isActive()) {
      throw new IllegalStateException("Customer account is inactive");
    }

    if (!"CUSTOMER".equals(customer.userRole())) {
      throw new IllegalArgumentException("User is not a customer");
    }
  }

  public boolean borrowItem(int userId, int itemId) throws SQLException {

    if (userId <= 0 || itemId <= 0) {
      throw new IllegalArgumentException("Invalid user or item ID");
    }

    validateActiveCustomer(userId);

    LocalDate borrowDate = LocalDate.now();

    List<Loan> activeLoans = loanDAO.getActiveLoansByUser(userId);

    if (activeLoans.size() >= 3) {
      throw new IllegalStateException(
          "Customer cannot borrow more than 3 items");
    }

    boolean hasOverdueLoan = activeLoans.stream()
        .anyMatch(loan -> loan.getDueDate().isBefore(borrowDate));

    if (hasOverdueLoan) {
      throw new IllegalStateException("Customer has an overdue item");
    }

    boolean alreadyBorrowed = activeLoans.stream()
        .anyMatch(loan -> loan.getItemId() == itemId);

    if (alreadyBorrowed) {
      throw new IllegalStateException(
          "Customer already borrowed this item");
    }

    Item requestedItem = itemDAO.getAllItems()
        .stream()
        .filter(item -> item.getId() == itemId)
        .findFirst()
        .orElseThrow(() -> new IllegalArgumentException("Item does not exist"));

    if (requestedItem.getAvailableCopies() <= 0) {
      throw new IllegalStateException("No available copies");
    }

    int loanPeriodDays = loanDAO.getLoanPeriodDays(itemId);

    if (loanPeriodDays <= 0) {
      throw new IllegalStateException("Invalid loan period");
    }

    LocalDate dueDate = borrowDate.plusDays(loanPeriodDays);

    Loan loan = new Loan(
        0,
        userId,
        itemId,
        borrowDate,
        dueDate,
        null,
        0);

    return loanDAO.borrowItem(loan);
  }

  public boolean returnItem(int loanId) throws SQLException {

    if (loanId <= 0) {
      throw new IllegalArgumentException("Invalid loan ID");
    }

    Loan loan = loanDAO.getActiveLoanById(loanId);

    if (loan == null) {
      throw new IllegalArgumentException(
          "Loan does not exist or has already been returned");
    }

    LocalDate returnDate = LocalDate.now();

    int dailyFine = loanDAO.getDailyFine(loan.getItemId());

    if (dailyFine < 0) {
      throw new IllegalStateException("Invalid daily fine");
    }

    long lateDays = Math.max(
        0,
        ChronoUnit.DAYS.between(
            loan.getDueDate(),
            returnDate));

    int fineAmount = Math.toIntExact(
        Math.multiplyExact(lateDays, (long) dailyFine));

    return loanDAO.returnItem(loanId, returnDate, fineAmount);
  }

  public int returnAllItems(int userId) throws SQLException {

    if (userId <= 0) {
      throw new IllegalArgumentException("Invalid user ID");
    }

    List<Loan> activeLoans = loanDAO.getActiveLoansByUser(userId);

    if (activeLoans.isEmpty()) {
      return 0;
    }

    LocalDate returnDate = LocalDate.now();

    for (Loan loan : activeLoans) {

      int dailyFine = loanDAO.getDailyFine(loan.getItemId());

      if (dailyFine < 0) {
        throw new IllegalStateException("Invalid daily fine");
      }

      long lateDays = Math.max(
          0,
          ChronoUnit.DAYS.between(
              loan.getDueDate(),
              returnDate));

      int fineAmount = Math.toIntExact(
          Math.multiplyExact(lateDays, (long) dailyFine));

      loan.setReturnDate(returnDate);
      loan.setFineAmount(fineAmount);
    }

    return loanDAO.returnAllItems(activeLoans);
  }

  public List<Loan> getOverdueLoans() throws SQLException {

    return loanDAO.getOverdueLoans();
  }

  public Map<String, Integer> getLoanStatistics() throws SQLException {
    return loanDAO.getLoanStatistics();
  }

  public Map<String, Long> getFineStatistics() throws SQLException {
    return loanDAO.getFineStatistics();
  }

  public List<Loan> getActiveLoansByUser(int userId) throws SQLException {

    if (userId <= 0) {
      throw new IllegalArgumentException("Invalid user ID");
    }

    return loanDAO.getActiveLoansByUser(userId);
  }

  public List<ItemBorrowStats> getMostBorrowedItems() throws SQLException {
    return loanDAO.getMostBorrowedItems();
  }
}