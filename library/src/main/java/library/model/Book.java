package library.model;

public class Book extends Item {

    public Book(int id, String title, int copies, int availableCopies) {
        super(id, title, copies, availableCopies);
    }

    @Override
    public String getType() {
        return "BOOK";
    }
}
