package dao;

import exception.DatabaseException;
import model.Loan;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class LoanDao {
    private Connection connection;

    public LoanDao(Connection connection) {
        this.connection = connection;
    }

    public LocalDate borrowItem(int itemId, int customerId) throws SQLException {
        if (activeLoanCount(customerId) >= 3) {
            throw new DatabaseException("A customer can borrow at most 3 items", null);
        }
        if (hasLateItem(customerId)) {
            throw new DatabaseException("A customer with a late item cannot borrow", null);
        }
        if (duplicateActiveLoan(customerId, itemId)) {
            throw new DatabaseException("A customer cannot borrow the same item twice", null);
        }
        if (!itemExists(itemId)) {
            throw new DatabaseException("There is no item with ID " + itemId, null);
        }
        if (!itemAvailable(itemId)) {
            throw new DatabaseException("No copy of this item is available", null);
        }

        String typeSql = "SELECT it.loan_days FROM items i JOIN item_types it ON it.type = i.type WHERE i.id = ?";
        int loanDays = 0;
        try (PreparedStatement statement = connection.prepareStatement(typeSql)) {
            statement.setInt(1, itemId);
            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    throw new DatabaseException("Item was not found", null);
                }
                loanDays = result.getInt("loan_days");
            }
        } catch (SQLException e) {
            throw new DatabaseException("Could not borrow item", e);
        }

        LocalDate today = LocalDate.now();
        LocalDate dueDate = today.plusDays(loanDays);

        String insertSql = "INSERT INTO loans (item_id, customer_id, borrow_date, due_date, return_date, fine) VALUES (?, ?, ?, ?, NULL, 0)";
        try (PreparedStatement statement = connection.prepareStatement(insertSql)) {
            statement.setInt(1, itemId);
            statement.setInt(2, customerId);
            statement.setDate(3, Date.valueOf(today));
            statement.setDate(4, Date.valueOf(dueDate));
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Could not borrow item", e);
        }

        return dueDate;
    }

    private int activeLoanCount(int customerId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM loans WHERE customer_id = ? AND return_date IS NULL";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, customerId);
            try (ResultSet result = statement.executeQuery()) {
                result.next();
                return result.getInt(1);
            }
        }
    }

    private boolean hasLateItem(int customerId) throws SQLException {
        String sql = "SELECT 1 FROM loans WHERE customer_id = ? AND return_date IS NULL AND due_date < CURDATE() LIMIT 1";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, customerId);
            try (ResultSet result = statement.executeQuery()) {
                return result.next();
            }
        }
    }

    private boolean duplicateActiveLoan(int customerId, int itemId) throws SQLException {
        String sql = "SELECT 1 FROM loans WHERE customer_id = ? AND item_id = ? AND return_date IS NULL LIMIT 1";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, customerId);
            statement.setInt(2, itemId);
            try (ResultSet result = statement.executeQuery()) {
                return result.next();
            }
        }
    }

    private boolean itemAvailable(int itemId) throws SQLException {
        String sql = "SELECT i.total_copies - COUNT(l.id) > 0 FROM items i LEFT JOIN loans l ON l.item_id = i.id AND l.return_date IS NULL WHERE i.id = ? GROUP BY i.id, i.total_copies";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, itemId);
            try (ResultSet result = statement.executeQuery()) {
                return result.next() && result.getBoolean(1);
            }
        }
    }

    private boolean itemExists(int itemId) throws SQLException {
        String sql = "SELECT 1 FROM items WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, itemId);
            try (ResultSet result = statement.executeQuery()) {
                return result.next();
            }
        }
    }

    public int returnItem(int itemId, int customerId) {
        String select = "SELECT l.id, l.due_date, i.type FROM loans l JOIN items i ON i.id = l.item_id WHERE l.item_id = ? AND l.customer_id = ? AND l.return_date IS NULL";
        try {
            int fine = 0;
            try (PreparedStatement statement = connection.prepareStatement(select)) {
                statement.setInt(1, itemId);
                statement.setInt(2, customerId);
                try (ResultSet result = statement.executeQuery()) {
                    if (!result.next()) {
                        throw new DatabaseException("No active loan was found for that item", null);
                    }
                    fine = calculateFine(result.getInt("id"), result.getDate("due_date").toLocalDate(),
                            result.getString("type"));
                }
            }
            updateReturn(itemId, customerId, fine);
            return fine;
        } catch (SQLException e) {
            throw new DatabaseException("Could not return item", e);
        }
    }

    public int returnAllItems(int customerId) {
        int totalFine = 0;
        String select = "SELECT l.id, l.item_id, l.due_date, i.type FROM loans l JOIN items i ON i.id = l.item_id WHERE l.customer_id = ? AND l.return_date IS NULL";
        try {
            List<Integer> loanIds = new ArrayList<>();
            List<Integer> fines = new ArrayList<>();
            try (PreparedStatement statement = connection.prepareStatement(select)) {
                statement.setInt(1, customerId);
                try (ResultSet result = statement.executeQuery()) {
                    while (result.next()) {
                        int loanId = result.getInt("id");
                        int fine = calculateFine(loanId, result.getDate("due_date").toLocalDate(),
                                result.getString("type"));
                        totalFine += fine;
                        loanIds.add(loanId);
                        fines.add(fine);
                    }
                }
            }
            if (loanIds.isEmpty()) {
                throw new DatabaseException("The customer has no active items", null);
            }
            String updateSql = "UPDATE loans SET return_date = ?, fine = ? WHERE id = ?";
            for (int i = 0; i < loanIds.size(); i++) {
                try (PreparedStatement statement = connection.prepareStatement(updateSql)) {
                    statement.setDate(1, Date.valueOf(LocalDate.now()));
                    statement.setInt(2, fines.get(i));
                    statement.setInt(3, loanIds.get(i));
                    statement.executeUpdate();
                }
            }
            return totalFine;
        } catch (SQLException e) {
            throw new DatabaseException("Could not return all items", e);
        }
    }

    private int calculateFine(int loanId, LocalDate dueDate, String itemType) throws SQLException {
        long lateDays = Math.max(0, ChronoUnit.DAYS.between(dueDate, LocalDate.now()));
        int finePerDay;
        String sql = "SELECT fine_per_day FROM item_types WHERE type = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, itemType);
            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    throw new SQLException("Missing item type");
                }
                finePerDay = result.getInt("fine_per_day");
            }
        }
        return (int) lateDays * finePerDay;
    }

    private void updateReturn(int itemId, int customerId, int fine) throws SQLException {
        String sql = "UPDATE loans SET return_date = ?, fine = ? WHERE item_id = ? AND customer_id = ? AND return_date IS NULL";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDate(1, Date.valueOf(LocalDate.now()));
            statement.setInt(2, fine);
            statement.setInt(3, itemId);
            statement.setInt(4, customerId);
            statement.executeUpdate();
        }
    }

    public List<Loan> getCustomerItems(int customerId) {
        String sql = "SELECT l.id, l.item_id, l.customer_id, i.title, u.name, "
                + "l.borrow_date, l.due_date, l.return_date, l.fine "
                + "FROM loans l JOIN items i ON i.id = l.item_id "
                + "JOIN users u ON u.id = l.customer_id "
                + "WHERE l.customer_id = ? AND l.return_date IS NULL ORDER BY l.due_date";
        List<Loan> loans = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, customerId);
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    Date returnDate = result.getDate("return_date");
                    LocalDate parsedReturnDate = returnDate == null ? null : returnDate.toLocalDate();
                    loans.add(new Loan(
                            result.getInt("id"), result.getInt("item_id"),
                            result.getInt("customer_id"), result.getString("title"),
                            result.getString("name"),
                            result.getDate("borrow_date").toLocalDate(),
                            result.getDate("due_date").toLocalDate(),
                            parsedReturnDate,
                            result.getInt("fine")));
                }
            }
            return loans;
        } catch (SQLException e) {
            throw new DatabaseException("Could not fetch loans", e);
        }
    }

    public List<Loan> getLateItems() {
        String sql = "SELECT l.id, l.item_id, l.customer_id, i.title, u.name, "
                + "l.borrow_date, l.due_date, l.return_date, l.fine "
                + "FROM loans l JOIN items i ON i.id = l.item_id "
                + "JOIN users u ON u.id = l.customer_id "
                + "WHERE l.return_date IS NULL AND l.due_date < CURDATE() "
                + "ORDER BY l.due_date";
        List<Loan> loans = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                Date returnDate = result.getDate("return_date");
                LocalDate parsedReturnDate = returnDate == null ? null : returnDate.toLocalDate();
                loans.add(new Loan(
                        result.getInt("id"), result.getInt("item_id"),
                        result.getInt("customer_id"), result.getString("title"),
                        result.getString("name"),
                        result.getDate("borrow_date").toLocalDate(),
                        result.getDate("due_date").toLocalDate(),
                        parsedReturnDate,
                        result.getInt("fine")));
            }
            return loans;
        } catch (SQLException e) {
            throw new DatabaseException("Could not fetch loans", e);
        }
    }

    public Map<String, Integer> getItemTypeCounts() {
        Map<String, Integer> counts = new LinkedHashMap<>();
        String sql = "SELECT type, SUM(total_copies) AS count FROM items GROUP BY type";
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            counts.put("BOOK", 0);
            counts.put("MAGAZINE", 0);
            counts.put("DVD", 0);
            while (result.next()) {
                counts.put(result.getString("type"), result.getInt("count"));
            }
            return counts;
        } catch (SQLException e) {
            throw new DatabaseException("Could not create item report", e);
        }
    }

    public int getTotalFines() {
        String sql = "SELECT COALESCE(SUM(fine), 0) FROM loans";
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            result.next();
            return result.getInt(1);
        } catch (SQLException e) {
            throw new DatabaseException("Could not calculate total fines", e);
        }
    }
}