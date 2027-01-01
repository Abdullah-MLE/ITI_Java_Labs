package Models;

public class ItemType {
    private String itemType;
    private int loanPeriod;
    private double dailyFine;

    public ItemType() {
    }

    public ItemType(String itemType, int loanPeriod, double dailyFine) {
        this.itemType = itemType;
        this.loanPeriod = loanPeriod;
        this.dailyFine = dailyFine;
    }

    public String getItemType() {
        return itemType;
    }

    public void setItemType(String itemType) {
        this.itemType = itemType;
    }

    public int getLoanPeriod() {
        return loanPeriod;
    }

    public void setLoanPeriod(int loanPeriod) {
        this.loanPeriod = loanPeriod;
    }

    public double getDailyFine() {
        return dailyFine;
    }

    public void setDailyFine(double dailyFine) {
        this.dailyFine = dailyFine;
    }
}
