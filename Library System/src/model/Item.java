package model;

public abstract class Item {
    private int id;
    private String title;
    private int totalCopies;
    private int availableCopies;

    public Item(int id, String title, int totalCopies, int availableCopies) {
        this.id = id;
        this.title = title;
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
    }

    // Getters

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    // Setters

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTotalCopies(int totalCopies) {
        this.totalCopies = totalCopies;
    }

    public abstract String getItemType();
}
