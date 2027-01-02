package library.model;

public abstract class Item {

    private int id;
    private String title;
    private int copies;
    private int availableCopies;

    public Item(int id, String title, int copies, int availableCopies) {
        this.id = id;
        this.title = title;
        this.copies = copies;
        this.availableCopies = availableCopies;
    }

    public abstract String getType();

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getCopies() {
        return copies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }
}
