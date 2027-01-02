package library.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Loan {

    private int id;
    private int itemId;
    private String itemTitle;
    private String itemType;
    private String customerName;
    private LocalDate dueDate;
    private int fine;

    public Loan(int id, int itemId, String itemTitle, String itemType,
            String customerName, LocalDate dueDate, int fine) {
        this.id = id;
        this.itemId = itemId;
        this.itemTitle = itemTitle;
        this.itemType = itemType;
        this.customerName = customerName;
        this.dueDate = dueDate;
        this.fine = fine;
    }

    public int getDaysLate() {
        int days = (int) ChronoUnit.DAYS.between(dueDate, LocalDate.now());
        if (days < 0) {
            return 0;
        }
        return days;
    }

    public boolean isLate() {
        return getDaysLate() > 0;
    }

    public int getId() {
        return id;
    }

    public int getItemId() {
        return itemId;
    }

    public String getItemTitle() {
        return itemTitle;
    }

    public String getItemType() {
        return itemType;
    }

    public String getCustomerName() {
        return customerName;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public int getFine() {
        return fine;
    }
}
