package model;

import java.time.LocalDate;

public class Loan {

    private int id;
    private int userId;
    private int itemId;
    private String customerName;

    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    private int fineAmount;

    public Loan(int id, int userId, int itemId,
            LocalDate borrowDate, LocalDate dueDate,
            LocalDate returnDate, int fineAmount) {

        this(id, userId, itemId, null,
                borrowDate, dueDate, returnDate, fineAmount);
    }

    public Loan(int id, int userId, int itemId,
            String customerName,
            LocalDate borrowDate, LocalDate dueDate,
            LocalDate returnDate, int fineAmount) {

        this.id = id;
        this.userId = userId;
        this.itemId = itemId;
        this.customerName = customerName;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.fineAmount = fineAmount;
    }

    // Getters

    public int getId() {
        return id;
    }

    public int getUserId() {
        return userId;
    }

    public int getItemId() {
        return itemId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public int getFineAmount() {
        return fineAmount;
    }

    // Setters

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public void setFineAmount(int fineAmount) {
        this.fineAmount = fineAmount;
    }
}
