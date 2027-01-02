package model.users;

public class Librarian extends User {
    public Librarian(int id, String username, String passwordHash, String name, String phone, boolean active) {
        super(id, username, passwordHash, name, phone, Role.LIBRARIAN, active);
    }
}