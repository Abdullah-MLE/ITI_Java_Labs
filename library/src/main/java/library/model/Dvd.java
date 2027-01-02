package library.model;

public class Dvd extends Item {

    public Dvd(int id, String title, int copies, int availableCopies) {
        super(id, title, copies, availableCopies);
    }

    @Override
    public String getType() {
        return "DVD";
    }
}
