package Dao;

import Models.Loan;
import dataBase.DataBaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class LoanDAO {
	private final Connection conn;
	private final Statement st;

	public LoanDAO() throws SQLException {
		conn = DataBaseConnection.getConnection();
		st = conn.createStatement();
	}

public int addLoan(String borrowDate, String dueDate,
                   String returnDate, int itemId,
                   String customerUsername) throws SQLException {

    String sql = """
            INSERT INTO loan
            (borrow_date, due_date, return_date, item_id, customer_username)
            VALUES (?, ?, ?, ?, ?)
            """;

    try (Connection connection = DataBaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(
                 sql, Statement.RETURN_GENERATED_KEYS)) {

        statement.setString(1, borrowDate);
        statement.setString(2, dueDate);
        statement.setString(3, returnDate);
        statement.setInt(4, itemId);
        statement.setString(5, customerUsername);

        if (statement.executeUpdate() == 0) {
            throw new SQLException("Creating loan failed.");
        }

        try (ResultSet keys = statement.getGeneratedKeys()) {
            if (keys.next()) {
                return keys.getInt(1);
            }
        }

        throw new SQLException("Creating loan failed: no loan ID returned.");
    }
}

	public List<Loan> getLoans() throws SQLException {
		List<Loan> loans = new ArrayList<>();
		String sql = "SELECT * FROM loan";
		try (Statement statement = conn.createStatement();
			 ResultSet results = statement.executeQuery(sql)) {
			while (results.next()) {
				loans.add(new Loan(
						results.getInt("loan_id"),
						results.getString("borrow_date"),
						results.getString("due_date"),
						results.getString("return_date"),
						results.getInt("item_id"),
						results.getString("customer_username")));
			}
		}
		return loans;
	}

	public boolean removeLoan(Loan loan) throws SQLException {
		return loan != null && removeLoan(loan.getLoanId());
	}

	public boolean removeLoan(int loanId) throws SQLException {
		String sql = "DELETE FROM loan WHERE loan_id = ?";
		try (PreparedStatement statement = conn.prepareStatement(sql)) {
			statement.setInt(1, loanId);
			return statement.executeUpdate() > 0;
		}
	}

	public List<Loan> getLoanByUserName(String username) throws SQLException {
		List<Loan> loans = new ArrayList<>();
		String sql = "SELECT * FROM loan WHERE customer_username = ?";
		try (PreparedStatement statement = conn.prepareStatement(sql)) {
			statement.setString(1, username);
			try (ResultSet results = statement.executeQuery()) {
				while (results.next()) {
					loans.add(new Loan(
							results.getInt("loan_id"),
							results.getString("borrow_date"),
							results.getString("due_date"),
							results.getString("return_date"),
							results.getInt("item_id"),
							results.getString("customer_username")));
				}
			}
		}
		return loans;
	}

}
