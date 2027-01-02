package library.model;

public class Librarian extends User {

    public Librarian(int id, String username, String password, String name, String phone, boolean active) {
        super(id, username, password, name, phone, active);
    }

    @Override
    public String getRole() {
        return "LIBRARIAN";
    }
}
