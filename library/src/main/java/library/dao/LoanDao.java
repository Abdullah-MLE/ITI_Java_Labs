package library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import library.model.Loan;

public class LoanDao {

    private static final String SELECT
            = "SELECT loans.*, items.title, items.type, users.name FROM loans "
            + "JOIN items ON items.id = loans.item_id "
            + "JOIN users ON users.id = loans.customer_id ";

    public void add(int itemId, int customerId, LocalDate borrowDate, LocalDate dueDate) throws SQLException {
        String sql = "INSERT INTO loans (item_id, customer_id, borrow_date, due_date) VALUES (?, ?, ?, ?)";
        try (Connection con = Database.connect();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, itemId);
            ps.setInt(2, customerId);
            ps.setObject(3, borrowDate);
            ps.setObject(4, dueDate);
            ps.executeUpdate();
        }
    }

    public void markReturned(int loanId, LocalDate returnDate, int fine) throws SQLException {
        String sql = "UPDATE loans SET return_date = ?, fine = ? WHERE id = ?";
        try (Connection con = Database.connect();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setObject(1, returnDate);
            ps.setInt(2, fine);
            ps.setInt(3, loanId);
            ps.executeUpdate();
        }
    }

    public List<Loan> findAll() throws SQLException {
        List<Loan> loans = new ArrayList<>();
        String sql = SELECT + "ORDER BY loans.id";
        try (Connection con = Database.connect();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                loans.add(readLoan(rs));
            }
        }
        return loans;
    }

    public List<Loan> findOpen() throws SQLException {
        List<Loan> loans = new ArrayList<>();
        String sql = SELECT + "WHERE return_date IS NULL ORDER BY due_date";
        try (Connection con = Database.connect();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                loans.add(readLoan(rs));
            }
        }
        return loans;
    }

    public List<Loan> findOpenByCustomer(int customerId) throws SQLException {
        List<Loan> loans = new ArrayList<>();
        String sql = SELECT + "WHERE return_date IS NULL AND customer_id = ? ORDER BY due_date";
        try (Connection con = Database.connect();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, customerId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                loans.add(readLoan(rs));
            }
        }
        return loans;
    }

    public boolean wasBorrowed(int itemId) throws SQLException {
        String sql = "SELECT id FROM loans WHERE item_id = ?";
        try (Connection con = Database.connect();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, itemId);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        }
    }

    private Loan readLoan(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        int itemId = rs.getInt("item_id");
        String title = rs.getString("title");
        String type = rs.getString("type");
        String customerName = rs.getString("name");
        LocalDate dueDate = rs.getObject("due_date", LocalDate.class);
        int fine = rs.getInt("fine");
        return new Loan(id, itemId, title, type, customerName, dueDate, fine);
    }
}
