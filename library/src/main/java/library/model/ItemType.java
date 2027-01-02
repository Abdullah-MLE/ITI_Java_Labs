package library.model;

public class ItemType {

    private String type;
    private int loanDays;
    private int finePerDay;

    public ItemType(String type, int loanDays, int finePerDay) {
        this.type = type;
        this.loanDays = loanDays;
        this.finePerDay = finePerDay;
    }

    public String getType() {
        return type;
    }

    public int getLoanDays() {
        return loanDays;
    }

    public int getFinePerDay() {
        return finePerDay;
    }
}
