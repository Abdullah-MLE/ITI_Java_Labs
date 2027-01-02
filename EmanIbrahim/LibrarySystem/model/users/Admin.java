package model.users;

public class Admin extends User {
    public Admin(int id, String username, String passwordHash, String name, String phone, boolean active) {
        super(id, username, passwordHash, name, phone, Role.ADMIN, active);
    }
}