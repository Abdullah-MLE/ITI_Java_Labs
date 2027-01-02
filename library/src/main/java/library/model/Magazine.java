package library.model;

public class Magazine extends Item {

    public Magazine(int id, String title, int copies, int availableCopies) {
        super(id, title, copies, availableCopies);
    }

    @Override
    public String getType() {
        return "MAGAZINE";
    }
}
