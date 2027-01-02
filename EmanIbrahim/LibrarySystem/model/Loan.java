package model;

import java.time.LocalDate;

public class Loan {
    private final int id;
    private final int itemId;
    private final int customerId;
    private final String itemTitle;
    private final String customerName;
    private final LocalDate borrowDate;
    private final LocalDate dueDate;
    private final LocalDate returnDate;
    private final int fine;

    public Loan(int id, int itemId, int customerId, String itemTitle, String customerName, LocalDate borrowDate, LocalDate dueDate, LocalDate returnDate, int fine) {
        this.id = id;
        this.itemId = itemId;
        this.customerId = customerId;
        this.itemTitle = itemTitle;
        this.customerName = customerName;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.fine = fine;
    }

    public int getId() { return id; }
    public int getItemId() { return itemId; }
    public int getCustomerId() { return customerId; }
    public String getItemTitle() { return itemTitle; }
    public String getCustomerName() { return customerName; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public int getFine() { return fine; }

    @override

    @Override
    public String toString() {
        return "Loan{" +
                "id=" + id +
                ", itemId=" + itemId +
                ", customerId=" + customerId +
                ", itemTitle='" + itemTitle + '\'' +
                ", customerName='" + customerName + '\'' +
                ", borrowDate=" + borrowDate +
                ", dueDate=" + dueDate +
                ", returnDate=" + returnDate +
                ", fine=" + fine +
                '}';
    }
}