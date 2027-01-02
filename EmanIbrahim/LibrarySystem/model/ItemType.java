package model;

import model.items.Type;

public class ItemType {
    private final Type type;
    private final int loanDays;
    private final int finePerDay;

    public ItemType(Type type, int loanDays, int finePerDay) {
        this.type = type;
        this.loanDays = loanDays;
        this.finePerDay = finePerDay;
    }

    public Type getType() { return type; }
    public int getLoanDays() { return loanDays; }
    public int getFinePerDay() { return finePerDay; }
}
