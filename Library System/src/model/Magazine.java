package model;

public class Magazine extends Item {
    public Magazine(String title, int totalCopies) {
        super(0, title, totalCopies, totalCopies);
    }

    public Magazine(int id, String title, int totalCopies, int availableCopies) {
        super(id, title, totalCopies, availableCopies);
    }

    @Override
    public String getItemType() {
        return "MAGAZINE";
    }
}
