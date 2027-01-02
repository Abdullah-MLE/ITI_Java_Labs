package model.items;

public class Book extends Item {
    public Book(int id, String title, int totalCopies, int availableCopies) {
        super(id, Type.BOOK, title, totalCopies, availableCopies);
    }
}