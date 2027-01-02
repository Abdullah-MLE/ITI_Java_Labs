package model.items;

public class Dvd extends Item {
    public Dvd(int id, String title, int totalCopies, int availableCopies) {
        super(id, Type.DVD, title, totalCopies, availableCopies);
    }
}