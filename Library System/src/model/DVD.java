package model;

public class DVD extends Item {
    public DVD(String title, int totalCopies) {
        super(0, title, totalCopies, totalCopies);
    }

    public DVD(int id, String title, int totalCopies, int availableCopies) {
        super(id, title, totalCopies, availableCopies);
    }

    @Override
    public String getItemType() {
        return "DVD";
    }
}
