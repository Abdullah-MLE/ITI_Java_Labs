package Models;

public class Loan {
	private int loan_id;
	private String borrow_date;
	private String due_date;
	private String return_date;
	private int item_id;
	private String customer_username;

	public Loan(int loan_id, String borrow_date, String due_date, String return_date,
				int item_id, String customer_username) {
		this.loan_id = loan_id;
		this.borrow_date = borrow_date;
		this.due_date = due_date;
		this.return_date = return_date;
		this.item_id = item_id;
		this.customer_username = customer_username;
	}

	public int getLoanId() {
		return loan_id;
	}

	public void setLoanId(int loan_id) {
		this.loan_id = loan_id;
	}

	public String getBorrowDate() {
		return borrow_date;
	}

	public void setBorrowDate(String borrow_date) {
		this.borrow_date = borrow_date;
	}

	public String getDueDate() {
		return due_date;
	}

	public void setDueDate(String due_date) {
		this.due_date = due_date;
	}

	public String getReturnDate() {
		return return_date;
	}

	public void setReturnDate(String return_date) {
		this.return_date = return_date;
	}

	public int getItemId() {
		return item_id;
	}

	public void setItemId(int item_id) {
		this.item_id = item_id;
	}

	public String getCustomerUsername() {
		return customer_username;
	}

	public void setCustomerUsername(String customer_username) {
		this.customer_username = customer_username;
	}
}
