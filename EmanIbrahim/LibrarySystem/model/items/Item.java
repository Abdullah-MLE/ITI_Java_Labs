package model.items;

public abstract class Item {
    private final int id;
    private final Type type;
    private final String title;
    private final int totalCopies;
    private final int availableCopies;

    protected Item(int id, Type type, String title, int totalCopies, int availableCopies) {
        this.id = id;
        this.type = type;
        this.title = title;
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
    }

    public int getId() { return id; }
    public Type getType() { return type; }
    public String getTitle() { return title; }
    public int getTotalCopies() { return totalCopies; }
    public int getAvailableCopies() { return availableCopies; }

    @Override
    public String toString() {
        return "ID=" + id + ", title=" + title + ", type=" + type
                + ", available=" + availableCopies + "/" + totalCopies;
    }
}