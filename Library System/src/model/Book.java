package model;

public class Book extends Item {
    public Book(String title, int totalCopies) {
        super(0, title, totalCopies, totalCopies);
    }

    public Book(int id, String title, int totalCopies, int availableCopies) {
        super(id, title, totalCopies, availableCopies);
    }

    @Override
    public String getItemType() {
        return "BOOK";
    }

}
