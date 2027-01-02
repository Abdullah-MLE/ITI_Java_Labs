package model.items;

public class Magazine extends Item {
    public Magazine(int id, String title, int totalCopies, int availableCopies) {
        super(id, Type.MAGAZINE, title, totalCopies, availableCopies);
    }
}