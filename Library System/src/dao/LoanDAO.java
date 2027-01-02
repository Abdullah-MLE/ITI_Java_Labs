package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import model.Loan;
import model.ItemBorrowStats;

public class LoanDAO {
  public boolean borrowItem(Loan loan) throws SQLException {

    String lockCustomerSql = """
        SELECT user_id
        FROM users
        WHERE user_id = ?
        AND role = 'CUSTOMER'
        AND is_active = TRUE
        FOR UPDATE
        """;

    String lockItemSql = """
        SELECT total_copies
        FROM items
        WHERE item_id = ?
        FOR UPDATE
        """;

    String customerLoansSql = """
        SELECT
            COUNT(*) AS active_loans,
            COALESCE(
                SUM(CASE WHEN due_date < CURRENT_DATE THEN 1 ELSE 0 END),
                0
            ) AS overdue_loans,
            COALESCE(
                SUM(CASE WHEN item_id = ? THEN 1 ELSE 0 END),
                0
            ) AS same_item_loans
        FROM loans
        WHERE user_id = ?
        AND return_date IS NULL
        """;

    String itemLoansSql = """
        SELECT COUNT(*) AS active_loans
        FROM loans
        WHERE item_id = ?
        AND return_date IS NULL
        """;

    String insertSql = """
        INSERT INTO loans (user_id, item_id, borrow_date, due_date)
        VALUES (?, ?, ?, ?)
        """;

    try (Connection connection = DBConnection.getConnection()) {

      connection.setAutoCommit(false);

      try {

        // 1. Lock and validate the customer.
        try (PreparedStatement statement = connection.prepareStatement(lockCustomerSql)) {

          statement.setInt(1, loan.getUserId());

          try (ResultSet resultSet = statement.executeQuery()) {

            if (!resultSet.next()) {
              connection.rollback();
              return false;
            }
          }
        }

        // 2. Lock the requested item.
        int totalCopies;

        try (PreparedStatement statement = connection.prepareStatement(lockItemSql)) {

          statement.setInt(1, loan.getItemId());

          try (ResultSet resultSet = statement.executeQuery()) {

            if (!resultSet.next()) {
              connection.rollback();
              return false;
            }

            totalCopies = resultSet.getInt("total_copies");
          }
        }

        // 3. Check the customer's borrowing restrictions.
        try (PreparedStatement statement = connection.prepareStatement(customerLoansSql)) {

          statement.setInt(1, loan.getItemId());
          statement.setInt(2, loan.getUserId());

          try (ResultSet resultSet = statement.executeQuery()) {

            resultSet.next();

            int activeLoans = resultSet.getInt("active_loans");

            int overdueLoans = resultSet.getInt("overdue_loans");

            int sameItemLoans = resultSet.getInt("same_item_loans");

            if (activeLoans >= 3 ||
                overdueLoans > 0 ||
                sameItemLoans > 0) {

              connection.rollback();
              return false;
            }
          }
        }

        // 4. Check item availability.
        try (PreparedStatement statement = connection.prepareStatement(itemLoansSql)) {

          statement.setInt(1, loan.getItemId());

          try (ResultSet resultSet = statement.executeQuery()) {

            resultSet.next();

            int activeLoans = resultSet.getInt("active_loans");

            if (activeLoans >= totalCopies) {
              connection.rollback();
              return false;
            }
          }
        }

        // 5. Insert the loan.
        try (PreparedStatement statement = connection.prepareStatement(insertSql)) {

          statement.setInt(1, loan.getUserId());
          statement.setInt(2, loan.getItemId());
          statement.setDate(
              3,
              java.sql.Date.valueOf(loan.getBorrowDate()));
          statement.setDate(
              4,
              java.sql.Date.valueOf(loan.getDueDate()));

          if (statement.executeUpdate() != 1) {
            connection.rollback();
            return false;
          }
        }

        connection.commit();
        return true;

      } catch (SQLException | RuntimeException e) {
        connection.rollback();
        throw e;
      }
    }
  }

  public boolean returnItem(int loanId, LocalDate returnDate,
      int fineAmount) throws SQLException {

    String sql = """
        UPDATE loans
        SET return_date = ?, fine_amount = ?
        WHERE loan_id = ?
        AND return_date IS NULL
        """;

    try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {

      statement.setDate(1, java.sql.Date.valueOf(returnDate));
      statement.setInt(2, fineAmount);
      statement.setInt(3, loanId);

      return statement.executeUpdate() == 1;
    }
  }

  public List<Loan> getActiveLoansByUser(int userId) throws SQLException {

    List<Loan> loans = new ArrayList<>();

    String sql = """
        SELECT loan_id, user_id, item_id, borrow_date,
          due_date, return_date, fine_amount
        FROM loans
        WHERE user_id = ?
        AND return_date IS NULL
        """;

    try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {

      statement.setInt(1, userId);

      try (ResultSet resultSet = statement.executeQuery()) {

        while (resultSet.next()) {

          Loan loan = new Loan(
              resultSet.getInt("loan_id"),
              resultSet.getInt("user_id"),
              resultSet.getInt("item_id"),
              resultSet.getDate("borrow_date").toLocalDate(),
              resultSet.getDate("due_date").toLocalDate(),
              null,
              resultSet.getInt("fine_amount"));

          loans.add(loan);
        }
      }
    }

    return loans;
  }

  public List<Loan> getOverdueLoans() throws SQLException {

    List<Loan> loans = new ArrayList<>();

    String sql = """
        SELECT
            l.loan_id,
            l.user_id,
            l.item_id,
            u.name AS customer_name,
            l.borrow_date,
            l.due_date,
            l.return_date,
            l.fine_amount
        FROM loans l
        INNER JOIN users u
            ON l.user_id = u.user_id
        WHERE l.return_date IS NULL
        AND l.due_date < CURRENT_DATE
        ORDER BY l.due_date
        """;

    try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery()) {

      while (resultSet.next()) {

        Loan loan = new Loan(
            resultSet.getInt("loan_id"),
            resultSet.getInt("user_id"),
            resultSet.getInt("item_id"),
            resultSet.getString("customer_name"),
            resultSet.getDate("borrow_date").toLocalDate(),
            resultSet.getDate("due_date").toLocalDate(),
            null,
            resultSet.getInt("fine_amount"));

        loans.add(loan);
      }
    }

    return loans;
  }

  public int returnAllItems(List<Loan> loans) throws SQLException {

    if (loans.isEmpty()) {
      return 0;
    }

    String sql = """
        UPDATE loans
        SET return_date = ?, fine_amount = ?
        WHERE loan_id = ?
        AND return_date IS NULL
        """;

    try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {

      connection.setAutoCommit(false);

      try {
        for (Loan loan : loans) {
          statement.setDate(
              1,
              java.sql.Date.valueOf(loan.getReturnDate()));
          statement.setInt(2, loan.getFineAmount());
          statement.setInt(3, loan.getId());

          statement.addBatch();
        }

        int[] results = statement.executeBatch();

        // Every loan must have been processed.
        if (results.length != loans.size()) {
          throw new SQLException(
              "Not all loans were processed");
        }

        // Verify that every loan was updated successfully.
        for (int result : results) {

          if (result == 0 || result == Statement.EXECUTE_FAILED) {
            throw new SQLException(
                "One or more loans could not be returned");
          }

          if (result != 1 && result != Statement.SUCCESS_NO_INFO) {
            throw new SQLException(
                "Unexpected batch update result");
          }
        }

        connection.commit();

        return results.length;

      } catch (SQLException | RuntimeException e) {

        connection.rollback();
        throw e;
      }
    }
  }

  public List<Loan> getAllLoansByUser(int userId) throws SQLException {

    List<Loan> loans = new ArrayList<>();

    String sql = """
        SELECT loan_id, user_id, item_id, borrow_date,
          due_date, return_date, fine_amount
        FROM loans
        WHERE user_id = ?
        ORDER BY borrow_date DESC
        """;

    try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {

      statement.setInt(1, userId);

      try (ResultSet resultSet = statement.executeQuery()) {

        while (resultSet.next()) {

          java.sql.Date returnSqlDate = resultSet.getDate("return_date");

          Loan loan = new Loan(
              resultSet.getInt("loan_id"),
              resultSet.getInt("user_id"),
              resultSet.getInt("item_id"),
              resultSet.getDate("borrow_date").toLocalDate(),
              resultSet.getDate("due_date").toLocalDate(),
              returnSqlDate == null
                  ? null
                  : returnSqlDate.toLocalDate(),
              resultSet.getInt("fine_amount"));

          loans.add(loan);
        }
      }
    }

    return loans;
  }

  public int getLoanPeriodDays(int itemId) throws SQLException {

    String sql = """
        SELECT it.loan_period_days
        FROM items i
        JOIN item_types it ON i.type_id = it.type_id
        WHERE i.item_id = ?
        """;

    try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {

      statement.setInt(1, itemId);

      try (ResultSet resultSet = statement.executeQuery()) {

        if (resultSet.next()) {
          return resultSet.getInt("loan_period_days");
        }

        return -1;
      }
    }
  }

  public int getDailyFine(int itemId) throws SQLException {

    String sql = """
        SELECT it.daily_fine
        FROM items i
        JOIN item_types it ON i.type_id = it.type_id
        WHERE i.item_id = ?
        """;

    try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {

      statement.setInt(1, itemId);

      try (ResultSet resultSet = statement.executeQuery()) {

        if (resultSet.next()) {
          return resultSet.getInt("daily_fine");
        }

        return -1;
      }
    }
  }

  public Loan getActiveLoanById(int loanId) throws SQLException {

    String sql = """
        SELECT loan_id, user_id, item_id, borrow_date,
          due_date, return_date, fine_amount
        FROM loans
        WHERE loan_id = ?
        AND return_date IS NULL
        """;

    try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {

      statement.setInt(1, loanId);

      try (ResultSet resultSet = statement.executeQuery()) {

        if (resultSet.next()) {

          return new Loan(
              resultSet.getInt("loan_id"),
              resultSet.getInt("user_id"),
              resultSet.getInt("item_id"),
              resultSet.getDate("borrow_date").toLocalDate(),
              resultSet.getDate("due_date").toLocalDate(),
              null,
              resultSet.getInt("fine_amount"));
        }

        return null;
      }
    }
  }

  public Map<String, Integer> getLoanStatistics() throws SQLException {

    Map<String, Integer> statistics = new LinkedHashMap<>();

    String sql = """
        SELECT
            COUNT(*) AS total_loans,
            SUM(CASE
                WHEN return_date IS NULL THEN 1
                ELSE 0
            END) AS active_loans,
            SUM(CASE
                WHEN return_date IS NOT NULL THEN 1
                ELSE 0
            END) AS returned_loans,
            SUM(CASE
                WHEN return_date IS NULL
                AND due_date < CURRENT_DATE THEN 1
                ELSE 0
            END) AS overdue_loans
        FROM loans
        """;

    try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery()) {

      if (resultSet.next()) {
        statistics.put("TOTAL", resultSet.getInt("total_loans"));
        statistics.put("ACTIVE", resultSet.getInt("active_loans"));
        statistics.put("RETURNED", resultSet.getInt("returned_loans"));
        statistics.put("OVERDUE", resultSet.getInt("overdue_loans"));
      }
    }

    return statistics;
  }

  public Map<String, Long> getFineStatistics() throws SQLException {

    Map<String, Long> statistics = new LinkedHashMap<>();

    String sql = """
        SELECT
            COALESCE(SUM(fine_amount), 0) AS total_fines,
            COUNT(CASE WHEN fine_amount > 0 THEN 1 END) AS fined_loans,
            COALESCE(MAX(fine_amount), 0) AS highest_fine
        FROM loans
        WHERE return_date IS NOT NULL
        """;

    try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery()) {

      if (resultSet.next()) {
        statistics.put("TOTAL_FINES", resultSet.getLong("total_fines"));
        statistics.put("FINED_LOANS", resultSet.getLong("fined_loans"));
        statistics.put("HIGHEST_FINE", resultSet.getLong("highest_fine"));
      }
    }

    return statistics;
  }

  public List<ItemBorrowStats> getMostBorrowedItems() throws SQLException {

    List<ItemBorrowStats> items = new ArrayList<>();

    String sql = """
        SELECT
            i.item_id,
            i.title,
            COUNT(l.loan_id) AS borrow_count
        FROM items i
        INNER JOIN loans l
            ON i.item_id = l.item_id
        GROUP BY i.item_id, i.title
        ORDER BY borrow_count DESC, i.item_id ASC
        LIMIT 3
        """;

    try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery()) {

      while (resultSet.next()) {

        ItemBorrowStats item = new ItemBorrowStats(
            resultSet.getInt("item_id"),
            resultSet.getString("title"),
            resultSet.getLong("borrow_count"));

        items.add(item);
      }
    }

    return items;
  }
}
